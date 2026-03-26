package modelos;

import estrategias.EstrategiaPago; // <-- ACTUALIZADO
import memento.EmpleadoMemento;

/**
 * Clase abstracta Empleado
 * Atributos: documento, nombre, sueldoHora, area
 * Relación: un empleado trabaja en una única empresa
 */
public abstract class Empleado {
    
    private String documento;
    private String nombre;
    private double sueldoHora;
    private String area; 
    private Empresa empresa; 
    
    // Atributo para el Patrón Strategy
    private EstrategiaPago estrategiaPago; 
    public Empleado() {
    }
    
    // Constructor actualizado con el área
    public Empleado(String documento, String nombre, double sueldoHora, String area) {
        this.documento = documento;
        this.nombre = nombre;
        this.sueldoHora = sueldoHora;
        this.area = area; 
        this.empresa = null; 
    }
    
    // --- Getters y Setters normales ---
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public double getSueldoHora() { return sueldoHora; }
    public void setSueldoHora(double sueldoHora) { this.sueldoHora = sueldoHora; }

    public String getArea() { return area; } // <-- NUEVO
    public void setArea(String area) { this.area = area; } // <-- NUEVO
    
    public Empresa getEmpresa() { return empresa; }
    public void setEmpresa(Empresa empresa) { this.empresa = empresa; }

    // Setter para asignar la estrategia matemática de pago (Patrón Strategy)
    public void setEstrategiaPago(EstrategiaPago estrategia) { // <-- ACTUALIZADO
        this.estrategiaPago = estrategia;
    }
    
    /**
     * El sueldo se calcula usando el Patrón Strategy
     */
    public double calcularSueldo() {
        // Si tiene una estrategia asignada, usa esa fórmula matemática
        if (this.estrategiaPago != null) {
            return this.estrategiaPago.calcularPago(this.sueldoHora); // <-- ACTUALIZADO
        }
        // Si por alguna razón no tiene estrategia, hace el cálculo básico
        return sueldoHora * 160;
    }
    
    // --- MÉTODOS DEL PATRÓN MEMENTO (El "Botón de Pánico") ---
    
    public EmpleadoMemento crearMemento() {
        // <-- ACTUALIZADO: Ahora guardamos también el área en la foto
        return new EmpleadoMemento(this.nombre, this.sueldoHora, this.area);
    }

    public void restaurarMemento(EmpleadoMemento memento) {
        // <-- ACTUALIZADO: Restauramos también el área cuando se usa el botón de deshacer
        this.nombre = memento.getNombre();
        this.sueldoHora = memento.getSueldoHora();
        this.area = memento.getArea();
    }
    
    @Override
    public String toString() {
        String infoEmpresa = (empresa != null) ? 
            ", Empresa: " + empresa.getNombre() : ", Sin empresa asignada";
            
        return "Documento: " + documento + 
               ", Nombre: " + nombre + 
               ", Área: " + (area != null ? area : "Sin asignar") + // <-- ACTUALIZADO
               ", Sueldo/Hora: $" + sueldoHora +
               infoEmpresa;
    }
}