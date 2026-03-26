package memento;

public class EmpleadoMemento {
    private final String nombre;
    private final double sueldoHora;
    private final String area; 

    // Al crear el memento, tomamos la "foto" de los 3 datos
    public EmpleadoMemento(String nombre, double sueldoHora, String area) {
        this.nombre = nombre;
        this.sueldoHora = sueldoHora;
        this.area = area;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSueldoHora() {
        return sueldoHora;
    }

    public String getArea() {
        return area;
    }
}