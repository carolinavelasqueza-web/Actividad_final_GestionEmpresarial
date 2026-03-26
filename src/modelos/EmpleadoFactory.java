package modelos;

import estrategias.*; // Importamos PagoFijo, PagoPorHora, PagoComision

public class EmpleadoFactory {
    
    public static Empleado crearEmpleado(String tipo, String documento, String nombre, double sueldoHora, String area) {
        
        Empleado nuevoEmpleado = null;
        
        // Dependiendo del texto que llega del menú, crea el objeto correcto
        switch (tipo) {
            case "Desarrollador":
                // Pasamos el área al constructor
                nuevoEmpleado = new Desarrollador(documento, nombre, sueldoHora, area);
                // Le asignamos una estrategia de las nuevas (ejemplo: Pago por Comisión)
                nuevoEmpleado.setEstrategiaPago(new PagoComision());
                break;
                
            case "GestorProyectos":
                nuevoEmpleado = new GestorProyectos(documento, nombre, sueldoHora, area);
                // Ejemplo: El gestor tiene pago fijo
                nuevoEmpleado.setEstrategiaPago(new PagoFijo());
                break;
                
           case "Admin":
                nuevoEmpleado = new Admin(documento, nombre, sueldoHora, area);
                // Ejemplo: El admin cobra por hora
                nuevoEmpleado.setEstrategiaPago(new PagoPorHora());
                break;
                
            default:
                System.out.println("Tipo de empleado no reconocido.");
                break;
        }
        
        return nuevoEmpleado;
    }
}