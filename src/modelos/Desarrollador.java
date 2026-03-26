package modelos;

/**
 * Clase Desarrollador que hereda de Empleado
 * SIN atributos ni métodos adicionales (exacto al enunciado)
 */
public class Desarrollador extends Empleado {
    
    // Constructor vacío
    public Desarrollador() {
        super();
    }
    
    // Constructor con parámetros
    public Desarrollador(String documento, String nombre, double sueldoHora, String area) {
    super(documento, nombre, sueldoHora, area); 
}
    
    
    @Override
    public String toString() {
        return "[Desarrollador] " + super.toString();
    }
}