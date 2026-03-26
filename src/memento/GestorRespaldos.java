package memento;

import modelos.Empleado;

public class GestorRespaldos {
    private static GestorRespaldos instancia;
    private EmpleadoMemento ultimoRespaldo;
    private Empleado empleadoModificado; // Guardamos a QUIÉN le tomamos la foto

    private GestorRespaldos() {}

    public static GestorRespaldos getInstance() {
        if (instancia == null) {
            instancia = new GestorRespaldos();
        }
        return instancia;
    }

    // Guarda el estado ANTES de que el usuario lo modifique
    public void guardarRespaldo(Empleado empleado) {
        this.empleadoModificado = empleado;
        this.ultimoRespaldo = empleado.crearMemento(); 
    }

    // Restaura la foto guardada al empleado
    public boolean deshacer() {
        if (ultimoRespaldo != null && empleadoModificado != null) {
            empleadoModificado.restaurarMemento(ultimoRespaldo);
            
            // Limpiamos la memoria después de usar el "Ctrl+Z"
            ultimoRespaldo = null;
            empleadoModificado = null;
            return true;
        }
        return false;
    }
}