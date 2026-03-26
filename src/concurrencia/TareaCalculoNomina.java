package concurrencia;

import modelos.Empleado;
import utilidad.AuditoriaSistema;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Tarea concurrente para calcular la nómina de todos los empleados
 * Implementa Runnable para ejecutarse en un hilo separado
 */
public class TareaCalculoNomina implements Runnable {
    
    private ArrayList<Empleado> empleados;
    private AtomicInteger empleadosProcesados;
    private AtomicInteger totalEmpleados;
    
    public TareaCalculoNomina(ArrayList<Empleado> empleados) {
        this.empleados = empleados;
        this.empleadosProcesados = new AtomicInteger(0);
        this.totalEmpleados = new AtomicInteger(empleados.size());
    }
    
    @Override
    public void run() {
        System.out.println("=== INICIANDO CÁLCULO DE NÓMINA EN SEGUNDO PLANO ===");
        System.out.println("Total de empleados a procesar: " + totalEmpleados.get());
        
        AuditoriaSistema.getInstance().registrarAccion("Inició cálculo de nómina en segundo plano (Hilo: " + 
            Thread.currentThread().getName() + ")");
        
        double nominaTotal = 0.0;
        
        for (Empleado empleado : empleados) {
            try {
                // Simular tiempo de procesamiento (como si fuera una operación pesada)
                Thread.sleep(500); // 0.5 segundos por empleado
                
                // Calcular sueldo del empleado (usa el patrón Strategy internamente)
                double sueldo = empleado.calcularSueldo();
                nominaTotal += sueldo;
                
                // Incrementar contador atómico (thread-safe)
                int procesados = empleadosProcesados.incrementAndGet();
                
                // Mostrar progreso en consola
                System.out.println("Hilo " + Thread.currentThread().getName() + 
                    ": Calculando sueldo de " + empleado.getNombre() + 
                    " - $" + String.format("%,.0f", sueldo) + 
                    " (" + procesados + "/" + totalEmpleados.get() + ")");
                
            } catch (InterruptedException e) {
                System.err.println("Hilo interrumpido: " + e.getMessage());
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        System.out.println("\n=== CÁLCULO DE NÓMINA COMPLETADO ===");
        System.out.println("Nómina Total: $" + String.format("%,.2f", nominaTotal));
        System.out.println("Empleados procesados: " + empleadosProcesados.get());
        System.out.println("=====================================\n");
        
        AuditoriaSistema.getInstance().registrarAccion("Cálculo de nómina completado. Total: $" + 
            String.format("%,.2f", nominaTotal));
    }
    
    public int getEmpleadosProcesados() {
        return empleadosProcesados.get();
    }
    
    public int getTotalEmpleados() {
        return totalEmpleados.get();
    }
}