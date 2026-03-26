package operaciones;

import modelos.Empleado;
import java.util.ArrayList;

/**
 * Interfaz IOperacionEmpleado
 * Declara los métodos abstractos para operaciones con empleados
 */
public interface IOperacionEmpleado {
    
    // 1. Agregar empleado (para crear empleados)
    void agregarEmpleado(Empleado empleado);
    
    // 2. Obtener todos los empleados (para listar)
    ArrayList<Empleado> obtenerTodosLosEmpleados();
    
    // 3. Buscar empleado por documento
    Empleado buscarEmpleadoPorDocumento(String documento);
    
    // 4. Calcular sueldo de empleado
    String calcularSueldoEmpleado(String documento);
    
    // 5. Obtener empleados por empresa (empleados de una empresa específica)
    ArrayList<Empleado> obtenerEmpleadosPorEmpresa(String nitEmpresa);
    
    // 6. Contar cantidad de empleados en una empresa
    int contarEmpleadosEnEmpresa(String nitEmpresa);
}