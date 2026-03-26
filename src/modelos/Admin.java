package modelos;

/**
 * Clase Admin que hereda de Empleado
 * SIN atributos ni métodos adicionales (exacto al enunciado)
 */
public class Admin extends Empleado {
    
    // Constructor vacío
    public Admin() {
        super();
    }
    
    // Constructor con parámetros
    public Admin(String documento, String nombre, double sueldoHora, String area) {
    super(documento, nombre, sueldoHora, area); 
}
    
    
    
    @Override
    public String toString() {
        return "[Administrador] " + super.toString();
    }
}