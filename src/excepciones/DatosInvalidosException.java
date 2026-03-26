package excepciones;

/**
 * Excepción personalizada que se lanza cuando los datos de entrada son inválidos
 */
public class DatosInvalidosException extends Exception {
    
    public DatosInvalidosException() {
        super("ERROR: Los datos ingresados no son válidos.");
    }
    
    public DatosInvalidosException(String mensaje) {
        super("ERROR: " + mensaje);
    }
    
    public DatosInvalidosException(String mensaje, Throwable causa) {
        super("ERROR: " + mensaje, causa);
    }
}