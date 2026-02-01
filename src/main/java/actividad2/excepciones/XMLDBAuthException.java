// XMLDBAuthException.java
package actividad2.excepciones;

public class XMLDBAuthException extends XMLDBConnectionException {
    public XMLDBAuthException(String message) {
        super(message, null);
    }
}