package actividad2;

import actividad2.excepciones.*;
import org.xmldb.api.DatabaseManager;
import org.xmldb.api.base.*;
import java.net.ConnectException;

public class ConexionSegura {

    private static final String DRIVER = "org.exist.xmldb.DatabaseImpl";
    private static final String URI = "xmldb:exist://localhost:8080/exist/xmlrpc";
    private static final String USER = "admin";
    private static final String PASSWORD = "";
    private static boolean driverRegistrado = false;

    private static void registrarDriver() throws Exception {
        if (!driverRegistrado) {
            Class<?> cl = Class.forName(DRIVER);
            Database database = (Database) cl.getDeclaredConstructor().newInstance();
            DatabaseManager.registerDatabase(database);
            driverRegistrado = true;
        }
    }

    public static Collection conectar(String coleccion)
            throws XMLDBConnectionException {
        try {
            registrarDriver();

            String fullUri = URI + coleccion;
            Collection col = DatabaseManager.getCollection(fullUri, USER, PASSWORD);

            if (col == null) {
                throw new XMLDBNotFoundException(coleccion);
            }

            return col;

        } catch (XMLDBException e) {
            // ErrorCodes es una clase de eXist-db, si no la tienes, cambia la condición
            if (e.getMessage().contains("PERMISSION_DENIED") ||
                    e.getMessage().contains("Authentication")) {
                throw new XMLDBAuthException("Credenciales invalidas");
            }
            throw new XMLDBConnectionException("Error de conexion", e);

        } catch (ConnectException e) {
            throw new XMLDBConnectionException("Servidor no disponible", e);

        } catch (Exception e) {
            throw new XMLDBConnectionException("Error inesperado", e);
        }
    }
}