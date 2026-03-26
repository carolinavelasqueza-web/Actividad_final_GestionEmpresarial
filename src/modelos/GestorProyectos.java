package modelos;

/**
 * Clase GestorProyectos que hereda de Empleado
 * CON atributo: área y sus métodos get y set (exacto al enunciado)
 */
public class GestorProyectos extends Empleado {
    
    // Atributo específico
    private String area;
    
    // Constructor vacío
    public GestorProyectos() {
        super();
    }
    
    // Constructor con parámetros
    public GestorProyectos(String documento, String nombre, double sueldoHora, String area) {
    super(documento, nombre, sueldoHora, area);
   }
    
    // Getter y Setter del atributo área
    public String getArea() {
        return area;
    }
    
    public void setArea(String area) {
        this.area = area;
    }
    
    // NO sobrescribe calcularSueldo() - usa el de la clase padre
    
    @Override
    public String toString() {
        return "[GestorProyectos - Área: " + area + "] " + super.toString();
    }
}