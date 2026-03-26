package excepciones;

/**
 * Excepción personalizada que se lanza cuando no se encuentra un empleado
 */
public class EmpleadoNoEncontradoException extends Exception {
    
    public EmpleadoNoEncontradoException() {
        super("ERROR: No se encontró el empleado especificado.");
    }
    
    public EmpleadoNoEncontradoException(String mensaje) {
        super("ERROR: " + mensaje);
    }
    
    public EmpleadoNoEncontradoException(String mensaje, Throwable causa) {
        super("ERROR: " + mensaje, causa);
    }
}