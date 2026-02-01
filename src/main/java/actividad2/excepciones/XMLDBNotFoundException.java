// XMLDBNotFoundException.java
package actividad2.excepciones;

public class XMLDBNotFoundException extends XMLDBConnectionException {
    public XMLDBNotFoundException(String path) {
        super("Colección no encontrada: " + path, null);
    }
}