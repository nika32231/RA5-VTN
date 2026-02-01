package actividad5;

import actividad2.ConexionXMLDB;
import actividad2.ExistRESTClient;
import org.xmldb.api.base.*;
import org.xmldb.api.modules.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.*;
import org.xml.sax.InputSource;

import java.io.StringReader;
import java.io.StringWriter;

public class LibroService {

    private static final String COL = "/db/biblioteca";
    private static final String DOC = "/db/biblioteca/biblioteca.xml";

    private void ejecutarUpdate(String xquery) throws Exception {
        // Loguear la consulta para depuración
        System.out.println("--- XQUERY UPDATE ---\n" + xquery + "\n---------------------");

        Collection col = ConexionXMLDB.conectar(COL);
        try {
            XQueryService service = (XQueryService) col.getService(
                    "XQueryService", "1.0");
            service.query(xquery);
        } finally {
            ConexionXMLDB.cerrar(col);
        }
    }

    // 1. Crear libro
    public void crear(String id, String titulo, String autor,
                      int anio, boolean disponible) throws Exception {

        String xquery = String.format("""
            update insert
                <libro id="%s">
                    <titulo>%s</titulo>
                    <autor>%s</autor>
                    <anio>%d</anio>
                    <disponible>%s</disponible>
                </libro>
            into doc('%s')//libros
            """, id, titulo, autor, anio, disponible, DOC);

        ejecutarUpdate(xquery);
        System.out.println("Libro creado: " + id);
    }

    // 2. Actualizar campo (ahora via REST + DOM para evitar XQuery Update remoto)
    public void actualizar(String id, String campo,
                           String valor) throws Exception {

        ExistRESTClient client = new ExistRESTClient("localhost", 8080, "admin", "");
        // Intentar varias rutas si una no existe vía REST (Error 404)
        String[] candidatos = new String[]{DOC, "/db/biblioteca/libros.xml", "/db/biblioteca/biblioteca.xml"};
        String xml = null;
        String rutaUsada = null;
        Exception lastEx = null;
        for (String ruta : candidatos) {
            try {
                xml = client.get(ruta);
                rutaUsada = ruta;
                break;
            } catch (Exception e) {
                lastEx = e;
                // si fue 404 seguir al siguiente candidato
                String msg = e.getMessage() == null ? "" : e.getMessage();
                if (!msg.contains("404")) {
                    // si no es 404, abortar con esa excepción
                    throw e;
                }
                System.out.println("Ruta no encontrada via REST: " + ruta + " (probando otra)");
            }
        }

        if (xml == null) {
            // No se pudo obtener el documento con ninguno de los candidatos
            throw new Exception("No se pudo obtener el documento biblioteca vía REST", lastEx);
        }

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(false);
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document document = db.parse(new InputSource(new StringReader(xml)));

        NodeList libros = document.getElementsByTagName("libro");
        boolean actualizado = false;
        for (int i = 0; i < libros.getLength(); i++) {
            Element libro = (Element) libros.item(i);
            if (id.equals(libro.getAttribute("id"))) {
                NodeList hijos = libro.getElementsByTagName(campo);
                if (hijos.getLength() > 0) {
                    Node nodo = hijos.item(0);
                    nodo.setTextContent(valor);
                } else {
                    // crear el elemento si no existe
                    Element nuevo = document.createElement(campo);
                    nuevo.setTextContent(valor);
                    libro.appendChild(nuevo);
                }
                actualizado = true;
                break;
            }
        }

        if (!actualizado) {
            throw new Exception("Libro con id=" + id + " no encontrado");
        }

        // Transformar el DOM a String
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        StringWriter sw = new StringWriter();
        transformer.transform(new DOMSource(document), new StreamResult(sw));
        String salida = sw.toString();

        // Subir el documento modificado vía REST
        client.put(rutaUsada != null ? rutaUsada : DOC, salida);

        System.out.println("Actualizado " + campo + " de " + id);
    }

    // 3. Eliminar libro
    public void eliminar(String id) throws Exception {
        String xquery = String.format("""
            update delete doc('%s')//libro[@id='%s']
            """, DOC, id);

        ejecutarUpdate(xquery);
        System.out.println("Eliminado: " + id);
    }

    // 4. Prestar libro
    public void prestar(String id) throws Exception {
        actualizar(id, "disponible", "false");
        System.out.println("Libro prestado: " + id);
    }

    // 5. Devolver libro
    public void devolver(String id) throws Exception {
        actualizar(id, "disponible", "true");
        System.out.println("Libro devuelto: " + id);
    }

    public static void main(String[] args) throws Exception {
        LibroService service = new LibroService();

        // Crear
        service.crear("L010", "Nuevo Libro", "Autor Test",
                2025, true);

        // Prestar
        service.prestar("L010");

        // Actualizar titulo
        service.actualizar("L010", "titulo", "Titulo Modificado");

        // Devolver
        service.devolver("L010");

        // Eliminar
        service.eliminar("L010");
    }
}