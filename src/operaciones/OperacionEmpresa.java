package operaciones;

import modelos.Empresa;
import java.util.ArrayList;

/**
 * Clase OperacionEmpresa
 * Implementa IOperacionEmpresa con ArrayList para almacenamiento
 */
public class OperacionEmpresa implements IOperacionEmpresa {
    
    // ArrayList final - la referencia no cambia
    private final ArrayList<Empresa> listaEmpresas;
    
    public OperacionEmpresa() {
        this.listaEmpresas = new ArrayList<>();
    }
    
    @Override
    public void agregarEmpresa(Empresa empresa) {
        listaEmpresas.add(empresa);
    }
    
    @Override
    public ArrayList<Empresa> obtenerTodasLasEmpresas() {
        return listaEmpresas;
    }
    
    @Override
    public Empresa buscarEmpresaPorNit(String nit) {
        for (Empresa emp : listaEmpresas) {
            // Orden invertido para evitar NullPointerException
            if (nit != null && nit.equals(emp.getNit())) {
                return emp;
            }
        }
        return null;
    }
    
    @Override
    public boolean eliminarEmpresa(String nit) {
        Empresa empresa = buscarEmpresaPorNit(nit);
        if (empresa != null) {
            listaEmpresas.remove(empresa);
            return true;
        }
        return false;
    }
}