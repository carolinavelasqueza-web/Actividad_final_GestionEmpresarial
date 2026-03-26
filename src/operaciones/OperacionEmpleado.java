package operaciones;

import modelos.Empleado;
import java.util.ArrayList;

/**
 * Clase OperacionEmpleado
 * Implementa IOperacionEmpleado con ArrayList para almacenamiento
 */
public class OperacionEmpleado implements IOperacionEmpleado {
    
    // ArrayList final - la referencia no cambia
    private final ArrayList<Empleado> listaEmpleados;
    
    public OperacionEmpleado() {
        this.listaEmpleados = new ArrayList<>();
    }
    
    @Override
    public void agregarEmpleado(Empleado empleado) {
        listaEmpleados.add(empleado);
    }
    
    @Override
    public ArrayList<Empleado> obtenerTodosLosEmpleados() {
        return listaEmpleados;
    }
    
    @Override
    public Empleado buscarEmpleadoPorDocumento(String documento) {
        for (Empleado emp : listaEmpleados) {
            if (emp.getDocumento().equals(documento)) {
                return emp;
            }
        }
        return null;
    }
    
    @Override
    public String calcularSueldoEmpleado(String documento) {
        Empleado emp = buscarEmpleadoPorDocumento(documento);
        if (emp != null) {
            // Usa el método calcularSueldo() de Empleado (sueldoHora × 160)
            return String.format("%,.0f", emp.calcularSueldo());
        }
        return null;
    }
    
    @Override
    public ArrayList<Empleado> obtenerEmpleadosPorEmpresa(String nitEmpresa) {
        ArrayList<Empleado> empleadosEmpresa = new ArrayList<>();
        for (Empleado emp : listaEmpleados) {
            // Orden invertido: nitEmpresa.equals(...) evita NullPointerException
            if (emp.getEmpresa() != null && nitEmpresa.equals(emp.getEmpresa().getNit())) {
                empleadosEmpresa.add(emp);
            }
        }
        return empleadosEmpresa;
    }
    
    @Override
    public int contarEmpleadosEnEmpresa(String nitEmpresa) {
        return obtenerEmpleadosPorEmpresa(nitEmpresa).size();
    }
}