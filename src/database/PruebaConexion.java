package database;  // ← COINCIDE CON LA CARPETA

import java.sql.Connection;

public class PruebaConexion {
    public static void main(String[] args) {
        System.out.println("=== PROBANDO CONEXIÓN MYSQL ===");
        System.out.println("Versión del driver: 9.6.0");
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ Driver JDBC encontrado");
            
            Connection conn = ConexionBD.getConexion();
            
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ Conexión exitosa a MySQL");
                System.out.println("✅ Base de datos: " + conn.getCatalog());
                System.out.println("✅ URL: " + conn.getMetaData().getURL());
            } else {
                System.out.println("❌ No se pudo establecer conexión");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("\nPosibles causas:");
            System.out.println("1. XAMPP no está ejecutándose");
            System.out.println("2. La base de datos 'gestion_empresarial' no existe");
            System.out.println("3. El archivo JAR no está en la carpeta lib/");
            e.printStackTrace();
        }
    }
}