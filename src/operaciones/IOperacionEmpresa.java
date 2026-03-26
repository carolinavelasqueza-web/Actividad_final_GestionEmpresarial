package operaciones;

import java.util.ArrayList;
import modelos.Empresa;

public interface IOperacionEmpresa {
    void agregarEmpresa(Empresa empresa);
    ArrayList<Empresa> obtenerTodasLasEmpresas();
    Empresa buscarEmpresaPorNit(String nit);
    boolean eliminarEmpresa(String nit);
}