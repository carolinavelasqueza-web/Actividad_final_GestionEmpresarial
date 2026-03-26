package utilidad;

import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.sql.*;
import database.ConexionBD;

/**
 * Patrón Singleton para auditoría del sistema
 * Ahora con persistencia en MySQL (JDBC)
 */
public class AuditoriaSistema {
    private static AuditoriaSistema instancia;
    private ArrayList<String> historial;
    
    private AuditoriaSistema() {
        historial = new ArrayList<>();
        // Cargar historial desde la base de datos al iniciar
        cargarHistorialDesdeBD();
    }
    
    /**
     * Obtiene la única instancia de la clase (Singleton)
     * Thread-safe para concurrencia
     */
    public static synchronized AuditoriaSistema getInstance() {
        if (instancia == null) {
            instancia = new AuditoriaSistema();
        }
        return instancia;
    }
    
    /**
     * Registra una acción en el sistema (en memoria y en BD)
     */
    public void registrarAccion(String accion) {
        String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
        String registro = "[" + fecha + "] " + accion;
        
        // Guardar en memoria (para acceso rápido)
        historial.add(registro);
        
        // Guardar en base de datos (para persistencia)
        guardarEnBaseDeDatos(accion);
    }
    
    /**
     * Guarda el registro en la base de datos MySQL
     */
    private void guardarEnBaseDeDatos(String accion) {
        Connection conn = ConexionBD.getConexion();
        if (conn == null) {
            System.err.println("⚠️ No hay conexión a BD, solo se guarda en memoria");
            return;
        }
        
        String sql = "INSERT INTO historial_auditoria (accion, usuario) VALUES (?, ?)";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, accion);
            pstmt.setString(2, "Sistema");
            pstmt.executeUpdate();
            System.out.println("✅ Auditoría guardada en BD: " + accion);
        } catch (SQLException e) {
            System.err.println("❌ Error al guardar auditoría en BD: " + e.getMessage());
        }
    }
    
    /**
     * Carga el historial desde la base de datos al iniciar
     */
    private void cargarHistorialDesdeBD() {
        Connection conn = ConexionBD.getConexion();
        if (conn == null) {
            System.out.println("⚠️ No hay conexión a BD, historial solo en memoria");
            return;
        }
        
        String sql = "SELECT accion, fecha FROM historial_auditoria ORDER BY fecha DESC LIMIT 100";
        
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            historial.clear();
            while (rs.next()) {
                String accion = rs.getString("accion");
                Timestamp fecha = rs.getTimestamp("fecha");
                String registro = "[" + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(fecha) + "] " + accion;
                historial.add(registro);
            }
            
            System.out.println("✅ Historial cargado desde BD: " + historial.size() + " registros");
            
        } catch (SQLException e) {
            System.err.println("❌ Error al cargar historial desde BD: " + e.getMessage());
        }
    }
    
    /**
     * Obtiene el historial completo desde la base de datos
     * (Para la opción de menú "Ver desde BD")
     */
    public ArrayList<String> obtenerHistorialDesdeBD() {
        ArrayList<String> historialBD = new ArrayList<>();
        Connection conn = ConexionBD.getConexion();
        
        if (conn == null) {
            return historial; // Retorna el de memoria si no hay BD
        }
        
        String sql = "SELECT accion, fecha FROM historial_auditoria ORDER BY fecha DESC LIMIT 200";
        
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String accion = rs.getString("accion");
                Timestamp fecha = rs.getTimestamp("fecha");
                String registro = "[" + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(fecha) + "] " + accion;
                historialBD.add(registro);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener historial desde BD: " + e.getMessage());
        }
        
        return historialBD;
    }
    
    /**
     * Obtiene el historial en memoria
     */
    public ArrayList<String> getHistorial() {
        return new ArrayList<>(historial);
    }
    
    /**
     * Limpia el historial de la base de datos y memoria
     */
    public void limpiarHistorial() {
        historial.clear();
        limpiarHistorialBD();
    }
    
    /**
     * Limpia solo el historial de la base de datos
     */
    public void limpiarHistorialBD() {
        Connection conn = ConexionBD.getConexion();
        if (conn == null) return;
        
        String sql = "DELETE FROM historial_auditoria";
        
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("✅ Historial limpiado de la BD");
        } catch (SQLException e) {
            System.err.println("❌ Error al limpiar historial: " + e.getMessage());
        }
    }
}