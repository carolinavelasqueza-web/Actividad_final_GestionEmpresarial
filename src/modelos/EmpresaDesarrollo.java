package modelos;

/**
 * Clase EmpresaDesarrollo que hereda de Empresa
 * SIN atributos ni métodos adicionales (exacto al enunciado)
 */
public class EmpresaDesarrollo extends Empresa {
    
    // Constructor vacío
    public EmpresaDesarrollo() {
        super();
    }
    
    // Constructor con parámetros
    public EmpresaDesarrollo(String nit, String nombre, String direccion, String ciudad) {
        super(nit, nombre, direccion, ciudad);
    }
    
    // SIN atributos ni métodos adicionales
    
    @Override
    public String toString() {
        return "[Empresa de Desarrollo] " + super.toString();
    }
}