import modelos.*;
import operaciones.*;
import utilidad.AuditoriaSistema; 
import memento.GestorRespaldos;
import concurrencia.TareaCalculoNomina;
import database.ConexionBD;

import javax.swing.*;
import javax.swing.border.*;

import estrategias.PagoComision;
import estrategias.PagoFijo;
import estrategias.PagoPorHora;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// Importar excepciones personalizadas
import excepciones.EmpleadoNoEncontradoException;
import excepciones.DatosInvalidosException;

public class Main {
    
    private static IOperacionEmpleado operacionEmpleado;
    private static IOperacionEmpresa operacionEmpresa;
    
    private static final Color COLOR_PRIMARY = new Color(41, 128, 185);
    private static final Color COLOR_SUCCESS = new Color(39, 174, 96);
    private static final Color COLOR_WARNING = new Color(243, 156, 18);
    private static final Color COLOR_DANGER = new Color(192, 57, 43);
    private static final Color COLOR_DARK = new Color(44, 62, 80);
    private static final Color COLOR_GRAY = new Color(236, 240, 241);
    private static final Color COLOR_WHITE = Color.WHITE;
    private static final Color COLOR_TEXT = new Color(33, 37, 41);
    
    public static void main(String[] args) {
        operacionEmpleado = new OperacionEmpleado();
        operacionEmpresa = new OperacionEmpresa();
        
        // --- PATRÓN SINGLETON ---
        AuditoriaSistema.getInstance().registrarAccion("Sistema iniciado.");
        
        // Probar conexión a la base de datos al inicio
        if (ConexionBD.hayConexion()) {
            System.out.println("✅ Conexión a MySQL establecida correctamente");
        } else {
            System.out.println("⚠️ No hay conexión a MySQL, el sistema funcionará en modo memoria");
        }
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        menuPrincipal();
    }
    
    public static void menuPrincipal() {
        JFrame frame = new JFrame("Sistema de Gestion");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(650, 500);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(COLOR_GRAY);
        
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_PRIMARY);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));
        
        JLabel titulo = new JLabel("SISTEMA DE GESTION");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(COLOR_WHITE);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel fecha = new JLabel(new java.text.SimpleDateFormat("dd/MM/yyyy").format(new java.util.Date()));
        fecha.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        fecha.setForeground(new Color(255, 255, 255, 220));
        
        header.add(titulo, BorderLayout.CENTER);
        header.add(fecha, BorderLayout.EAST);
        
        mainPanel.add(header, BorderLayout.NORTH);
        
        JPanel menuPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        menuPanel.setBackground(COLOR_GRAY);
        menuPanel.setBorder(new EmptyBorder(35, 45, 35, 45));
        
        menuPanel.add(crearBotonMenu("EMPRESAS", "Gestion de empresas", COLOR_PRIMARY));
        menuPanel.add(crearBotonMenu("EMPLEADOS", "Gestion de empleados", COLOR_SUCCESS));
        menuPanel.add(crearBotonMenu("CONSULTAS", "Reportes y busquedas", COLOR_WARNING));
        menuPanel.add(crearBotonMenu("SALIR", "Cerrar aplicacion", COLOR_DANGER));
        
        Component[] botones = menuPanel.getComponents();
        ((JButton)botones[0]).addActionListener(e -> menuEmpresas(frame));
        ((JButton)botones[1]).addActionListener(e -> menuEmpleados(frame));
        ((JButton)botones[2]).addActionListener(e -> menuConsultas(frame));
        ((JButton)botones[3]).addActionListener(e -> {
            if (confirmar("¿Esta seguro que desea salir?")) {
                AuditoriaSistema.getInstance().registrarAccion("Sistema cerrado.");
                ConexionBD.cerrarConexion();
                System.exit(0);
            }
        });
        
        mainPanel.add(menuPanel, BorderLayout.CENTER);
        
        JPanel footer = new JPanel();
        footer.setBackground(COLOR_DARK);
        footer.setBorder(new EmptyBorder(12, 0, 12, 0));
        
        JLabel creditos = new JLabel("2026 - Actividad #3 de POO | Carolina Velasquez");
        creditos.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        creditos.setForeground(new Color(255, 255, 255, 180));
        footer.add(creditos);
        
        mainPanel.add(footer, BorderLayout.SOUTH);
        
        frame.add(mainPanel);
        frame.setVisible(true);
    }
    
    private static JButton crearBotonMenu(String titulo, String subtitulo, Color color) {
        JButton boton = new JButton();
        boton.setLayout(new BorderLayout(0, 8));
        boton.setBackground(COLOR_WHITE);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 5, 0, 0, color),
            new EmptyBorder(25, 20, 25, 20)
        ));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(COLOR_TEXT);
        lblTitulo.setHorizontalAlignment(SwingConstants.LEFT);
        
        JLabel lblSub = new JLabel(subtitulo);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(new Color(108, 117, 125));
        lblSub.setHorizontalAlignment(SwingConstants.LEFT);
        
        boton.add(lblTitulo, BorderLayout.CENTER);
        boton.add(lblSub, BorderLayout.SOUTH);
        
        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(250, 250, 250));
                lblTitulo.setForeground(color);
            }
            public void mouseExited(MouseEvent e) {
                boton.setBackground(COLOR_WHITE);
                lblTitulo.setForeground(COLOR_TEXT);
            }
        });
        
        return boton;
    }
    
    private static void menuEmpresas(JFrame parent) {
        String[] opciones = {
            "1. Agregar Empresa",
            "2. Listar Empresas", 
            "3. Buscar por NIT",
            "4. Eliminar Empresa",
            "5. Volver"
        };
        
        String seleccion = (String) JOptionPane.showInputDialog(parent,
            crearPanelMensaje("GESTION DE EMPRESAS", "Seleccione una operacion:", COLOR_PRIMARY),
            "Empresas",
            JOptionPane.PLAIN_MESSAGE,
            null,
            opciones,
            opciones[0]);
        
        if (seleccion == null) return;
        
        switch (seleccion) {
            case "1. Agregar Empresa": agregarEmpresa(); break;
            case "2. Listar Empresas": listarEmpresas(); break;
            case "3. Buscar por NIT": buscarEmpresa(); break;
            case "4. Eliminar Empresa": eliminarEmpresa(); break;
            default: return;
        }
    }
    
    private static void menuEmpleados(JFrame parent) {
        String[] opciones = {
            "1. Agregar Empleado",
            "2. Listar Empleados",
            "3. Buscar por Documento",
            "4. Asignar Empresa",
            "5. Calcular Sueldo Individual",
            "6. Calcular Nomina Total (CONCURRENTE)",
            "7. Modificar Empleado",
            "8. Deshacer Modificacion",
            "9. Cambiar Estrategia de Pago",  
            "10. Volver"  
        };
        
        String seleccion = (String) JOptionPane.showInputDialog(parent,
            crearPanelMensaje("GESTION DE EMPLEADOS", "Seleccione una operacion:", COLOR_SUCCESS),
            "Empleados",
            JOptionPane.PLAIN_MESSAGE,
            null,
            opciones,
            opciones[0]);
        
        if (seleccion == null) return;
        
        switch (seleccion) {
            case "1. Agregar Empleado": agregarEmpleado(); break;
            case "2. Listar Empleados": listarEmpleados(); break;
            case "3. Buscar por Documento": buscarEmpleado(); break;
            case "4. Asignar Empresa": asignarEmpresa(); break;
            case "5. Calcular Sueldo Individual": calcularSueldo(); break;
            case "6. Calcular Nomina Total (CONCURRENTE)": calcularNominaConcurrente(); break;
            case "7. Modificar Empleado": modificarEmpleado(); break;
            case "8. Deshacer Modificacion": deshacerModificacion(); break;
            case "9. Cambiar Estrategia de Pago": cambiarEstrategiaDePago(); break;
            case "10. Volver": return;
            default: return;
        }
    }
    
    private static void menuConsultas(JFrame parent) {
        String[] opciones = {
            "1. Ver Empresas",
            "2. Ver Empleados",
            "3. Empleados por Empresa",
            "4. Contar Empleados",
            "5. Ver Historial de Auditoría (MEMORIA)",
            "6. Ver Historial de Auditoría (BASE DE DATOS)",
            "7. Volver"
        };
        
        String seleccion = (String) JOptionPane.showInputDialog(parent,
            crearPanelMensaje("CONSULTAS", "Seleccione una consulta:", COLOR_WARNING),
            "Consultas",
            JOptionPane.PLAIN_MESSAGE,
            null,
            opciones,
            opciones[0]);
        
        if (seleccion == null) return;
        
        switch (seleccion) {
            case "1. Ver Empresas": listarEmpresas(); break;
            case "2. Ver Empleados": listarEmpleados(); break;
            case "3. Empleados por Empresa": verEmpleadosPorEmpresa(); break;
            case "4. Contar Empleados": contarEmpleadosEnEmpresa(); break;
            case "5. Ver Historial de Auditoría (MEMORIA)": verAuditoria(); break;
            case "6. Ver Historial de Auditoría (BASE DE DATOS)": verAuditoriaDesdeBD(); break;
            case "7. Volver": return;
            default: return;
        }
    }
    
    private static JPanel crearPanelMensaje(String titulo, String mensaje, Color color) {
        JPanel panel = new JPanel(new GridLayout(2, 1, 5, 5));
        panel.setBackground(COLOR_WHITE);
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(color);
        JLabel lblMensaje = new JLabel(mensaje);
        lblMensaje.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblMensaje.setForeground(COLOR_TEXT);
        panel.add(lblTitulo);
        panel.add(lblMensaje);
        return panel;
    }
    
    private static boolean confirmar(String mensaje) {
        return JOptionPane.showConfirmDialog(null, mensaje, "Confirmar", 
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
    
    private static void mostrarInfo(String titulo, String mensaje, Color color) {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(COLOR_WHITE);
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(color);
        JTextArea txtMensaje = new JTextArea(mensaje);
        txtMensaje.setFont(new Font("Consolas", Font.PLAIN, 12));
        txtMensaje.setEditable(false);
        txtMensaje.setBackground(COLOR_GRAY);
        txtMensaje.setBorder(new EmptyBorder(10, 10, 10, 10));
        JScrollPane scroll = new JScrollPane(txtMensaje);
        scroll.setPreferredSize(new Dimension(450, 200)); 
        scroll.setBorder(null);
        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER); 
        JOptionPane.showMessageDialog(null, panel, titulo, JOptionPane.PLAIN_MESSAGE);
    }
    
    private static String input(String titulo, String etiqueta) {
        JPanel panel = new JPanel(new GridLayout(2, 1, 5, 5));
        panel.setBackground(COLOR_WHITE);
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JTextField campo = new JTextField(20);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_GRAY),
            new EmptyBorder(8, 10, 8, 10)
        ));
        panel.add(lbl);
        panel.add(campo);
        int opcion = JOptionPane.showConfirmDialog(null, panel, titulo, 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        return (opcion == JOptionPane.OK_OPTION) ? campo.getText().trim() : null;
    }
    
    private static void agregarEmpresa() {
        JPanel panel = new JPanel(new GridLayout(8, 1, 5, 5));
        panel.setBackground(COLOR_WHITE);
        JTextField txtNit = new JTextField();
        JTextField txtNom = new JTextField();
        JTextField txtDir = new JTextField();
        JTextField txtCiu = new JTextField();
        panel.add(new JLabel("NIT:")); panel.add(txtNit);
        panel.add(new JLabel("Nombre:")); panel.add(txtNom);
        panel.add(new JLabel("Direccion:")); panel.add(txtDir);
        panel.add(new JLabel("Ciudad:")); panel.add(txtCiu);
        int op = JOptionPane.showConfirmDialog(null, panel, "Agregar Empresa", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (op == JOptionPane.OK_OPTION && !txtNit.getText().trim().isEmpty() 
            && !txtNom.getText().trim().isEmpty()) {
            operacionEmpresa.agregarEmpresa(new Empresa(
                txtNit.getText().trim(), txtNom.getText().trim(),
                txtDir.getText().trim(), txtCiu.getText().trim()
            ));
            AuditoriaSistema.getInstance().registrarAccion("Empresa agregada: " + txtNom.getText().trim());
            mostrarInfo("Exito", "Empresa registrada correctamente", COLOR_SUCCESS);
        }
    }
    
    private static void listarEmpresas() {
        ArrayList<Empresa> lista = operacionEmpresa.obtenerTodasLasEmpresas();
        if (lista.isEmpty()) {
            mostrarInfo("Informacion", "No hay empresas registradas", COLOR_WARNING);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-4s %-15s %-20s %-15s", "No.", "NIT", "NOMBRE", "CIUDAD")).append("\n");
        sb.append("--------------------------------------------------------\n");
        for (int i = 0; i < lista.size(); i++) {
            Empresa e = lista.get(i);
            sb.append(String.format("%-4d %-15s %-20s %-15s", (i + 1), e.getNit(), e.getNombre(), e.getCiudad())).append("\n");
        }
        mostrarInfo("Lista de Empresas", sb.toString(), COLOR_PRIMARY);
    }
    
    private static void buscarEmpresa() {
        String nit = input("Buscar Empresa", "Ingrese el NIT:");
        if (nit == null) return;
        Empresa e = operacionEmpresa.buscarEmpresaPorNit(nit);
        if (e != null) {
            String info = "NIT: " + e.getNit() + "\nNombre: " + e.getNombre() + "\nDireccion: " + e.getDireccion() + "\nCiudad: " + e.getCiudad();
            mostrarInfo("Empresa Encontrada", info, COLOR_SUCCESS);
        } else {
            mostrarInfo("No Encontrado", "No existe empresa con NIT: " + nit, COLOR_DANGER);
        }
    }
    
    private static void eliminarEmpresa() {
        String nit = input("Eliminar Empresa", "NIT de la empresa:");
        if (nit == null) return;
        if (confirmar("¿Eliminar empresa con NIT: " + nit + "?")) {
            if (operacionEmpresa.eliminarEmpresa(nit)) {
                AuditoriaSistema.getInstance().registrarAccion("Empresa eliminada: " + nit);
                mostrarInfo("Exito", "Empresa eliminada", COLOR_SUCCESS);
            } else {
                mostrarInfo("Error", "No se encontro la empresa", COLOR_DANGER);
            }
        }
    }
    
    private static void agregarEmpleado() {
        if (operacionEmpresa.obtenerTodasLasEmpresas().isEmpty()) {
            if (confirmar("No hay empresas. ¿Crear una primero?")) {
                agregarEmpresa();
            }
            return;
        }
        String[] tipos = {"Desarrollador", "GestorProyectos", "Admin"};
        String tipo = (String) JOptionPane.showInputDialog(null, "Tipo de empleado:", "Tipo", 3, null, tipos, tipos[0]);
        if (tipo == null) return;
        JPanel panel = new JPanel(new GridLayout(tipo.equals("GestorProyectos") ? 8 : 6, 1, 5, 5));
        panel.setBackground(COLOR_WHITE);
        JTextField txtDoc = new JTextField(); JTextField txtNom = new JTextField(); JTextField txtSueldo = new JTextField();
        panel.add(new JLabel("Documento:")); panel.add(txtDoc);
        panel.add(new JLabel("Nombre:")); panel.add(txtNom);
        panel.add(new JLabel("Sueldo por hora:")); panel.add(txtSueldo);
        JTextField txtArea = null;
        if (tipo.equals("GestorProyectos")) {
            txtArea = new JTextField();
            panel.add(new JLabel("Area:")); panel.add(txtArea);
        }
        int op = JOptionPane.showConfirmDialog(null, panel, "Agregar " + tipo, 2, JOptionPane.PLAIN_MESSAGE);
        if (op == JOptionPane.OK_OPTION) {
            try {
                // VALIDAR CAMPOS VACÍOS
                if (txtDoc.getText().trim().isEmpty() || txtNom.getText().trim().isEmpty() || txtSueldo.getText().trim().isEmpty()) {
                    throw new DatosInvalidosException("Todos los campos son obligatorios");
                }
                
                double sueldo;
                try {
                    sueldo = Double.parseDouble(txtSueldo.getText().trim());
                    if (sueldo <= 0) {
                        throw new DatosInvalidosException("El sueldo debe ser mayor a cero");
                    }
                } catch (NumberFormatException e) {
                    throw new DatosInvalidosException("Por favor, ingrese solo números para el sueldo (ej: 1500.50)");
                }
                
                String area = (txtArea != null) ? txtArea.getText().trim() : "General";
                // --- PATRÓN FACTORY ---
                Empleado emp = EmpleadoFactory.crearEmpleado(tipo, txtDoc.getText().trim(), txtNom.getText().trim(), sueldo, area);
                if (emp != null) {
                    operacionEmpleado.agregarEmpleado(emp);
                    AuditoriaSistema.getInstance().registrarAccion("Empleado registrado: " + emp.getNombre());
                    if (confirmar("¿Asignar empresa ahora?")) { asignarEmpresaAEmpleado(emp); }
                    else { mostrarInfo("Exito", "Empleado registrado correctamente", COLOR_SUCCESS); }
                }
            } catch (DatosInvalidosException e) {
                mostrarInfo("Datos Inválidos", e.getMessage(), COLOR_WARNING);
                // Permitir reintentar
                agregarEmpleado();
            } catch (Exception e) {
                mostrarInfo("Error", "Error inesperado: " + e.getMessage(), COLOR_DANGER);
            }
        }
    }
    
    private static void asignarEmpresaAEmpleado(Empleado empleado) {
        ArrayList<Empresa> empresas = operacionEmpresa.obtenerTodasLasEmpresas();
        String[] ops = new String[empresas.size()];
        for (int i = 0; i < empresas.size(); i++) {
            ops[i] = empresas.get(i).getNombre() + " | NIT: " + empresas.get(i).getNit();
        }
        String sel = (String) JOptionPane.showInputDialog(null, "Empresa para: " + empleado.getNombre(), "Asignar", 3, null, ops, ops[0]);
        if (sel != null) {
            String nit = sel.substring(sel.indexOf("NIT: ") + 5);
            Empresa emp = operacionEmpresa.buscarEmpresaPorNit(nit);
            empleado.setEmpresa(emp);
            AuditoriaSistema.getInstance().registrarAccion("Asignada empresa " + emp.getNombre() + " a " + empleado.getNombre());
            mostrarInfo("Exito", "Empresa asignada", COLOR_SUCCESS);
        }
    }
    
    private static void listarEmpleados() {
        ArrayList<Empleado> lista = operacionEmpleado.obtenerTodosLosEmpleados();
        if (lista.isEmpty()) {
            mostrarInfo("Informacion", "No hay empleados registrados", COLOR_WARNING);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-4s %-15s %-20s %-15s %-15s", "No.", "DOCUMENTO", "NOMBRE", "TIPO", "EMPRESA")).append("\n");
        sb.append("--------------------------------------------------------------------\n");
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.get(i);
            String tipo = e instanceof Desarrollador ? "Desarrollador" : e instanceof GestorProyectos ? "Gestor" : "Admin";
            String emp = e.getEmpresa() != null ? e.getEmpresa().getNombre() : "Sin asignar";
            sb.append(String.format("%-4d %-15s %-20s %-15s %-15s", (i + 1), e.getDocumento(), e.getNombre(), tipo, emp)).append("\n");
        }
        mostrarInfo("Lista de Empleados", sb.toString(), COLOR_SUCCESS);
    }
    
    private static void buscarEmpleado() {
        String doc = input("Buscar Empleado", "Documento:");
        if (doc == null) return;
        
        try {
            Empleado e = operacionEmpleado.buscarEmpleadoPorDocumento(doc);
            
            if (e == null) {
                throw new EmpleadoNoEncontradoException("No existe empleado con documento: " + doc);
            }
            
            String info = "Nombre: " + e.getNombre() + "\nEmpresa: " + (e.getEmpresa() != null ? e.getEmpresa().getNombre() : "Sin asignar") + "\nSueldo mensual: $" + String.format("%,.0f", e.calcularSueldo());
            mostrarInfo("Empleado Encontrado", info, COLOR_SUCCESS);
            
        } catch (EmpleadoNoEncontradoException e) {
            mostrarInfo("Empleado No Encontrado", e.getMessage(), COLOR_DANGER);
        }
    }
    
    private static void asignarEmpresa() {
        String doc = input("Asignar Empresa", "Documento del empleado:");
        if (doc == null) return;
        
        try {
            Empleado e = operacionEmpleado.buscarEmpleadoPorDocumento(doc);
            
            if (e == null) {
                throw new EmpleadoNoEncontradoException("No existe empleado con documento: " + doc);
            }
            
            asignarEmpresaAEmpleado(e);
            
        } catch (EmpleadoNoEncontradoException e) {
            mostrarInfo("Empleado No Encontrado", e.getMessage(), COLOR_DANGER);
        }
    }
    
    private static void calcularSueldo() {
        String doc = input("Calcular Sueldo", "Documento del empleado:");
        if (doc == null) return;
        
        try {
            Empleado e = operacionEmpleado.buscarEmpleadoPorDocumento(doc);
            
            if (e == null) {
                throw new EmpleadoNoEncontradoException("No existe empleado con documento: " + doc);
            }
            
            // --- PATRÓN STRATEGY (Se usa internamente en calcularSueldo) ---
            String sueldo = operacionEmpleado.calcularSueldoEmpleado(doc);
            if (sueldo != null) {
                JPanel p = new JPanel(new GridLayout(3, 1)); p.setBackground(COLOR_WHITE);
                JLabel n = new JLabel(e.getNombre()); n.setHorizontalAlignment(0); n.setFont(new Font("Segoe UI", 1, 18));
                JLabel s = new JLabel("$ " + sueldo); s.setHorizontalAlignment(0); s.setFont(new Font("Segoe UI", 1, 36)); s.setForeground(COLOR_SUCCESS);
                p.add(n); p.add(s); p.add(new JLabel("Sueldo mensual base 160h"));
                JOptionPane.showMessageDialog(null, p, "Resultado", -1);
            }
            
        } catch (EmpleadoNoEncontradoException e) {
            mostrarInfo("Empleado No Encontrado", e.getMessage(), COLOR_DANGER);
        }
    }
    
    private static void calcularNominaConcurrente() {
        ArrayList<Empleado> empleados = operacionEmpleado.obtenerTodosLosEmpleados();
        
        if (empleados.isEmpty()) {
            mostrarInfo("Información", "No hay empleados registrados para calcular nómina", COLOR_WARNING);
            return;
        }
        
        // Confirmar inicio del cálculo
        int confirmacion = JOptionPane.showConfirmDialog(null,
            "Se calculará la nómina de " + empleados.size() + " empleados en segundo plano.\n" +
            "El sistema seguirá respondiendo durante el proceso.\n\n" +
            "¿Desea continuar?",
            "Calcular Nómina Concurrente",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE);
        
        if (confirmacion != JOptionPane.YES_OPTION) return;
        
        // Crear y ejecutar la tarea en un hilo separado
        TareaCalculoNomina tarea = new TareaCalculoNomina(empleados);
        Thread hiloNomina = new Thread(tarea);
        
        // Mostrar mensaje de inicio
        mostrarInfo("Cálculo Iniciado", 
            "El cálculo de nómina se está ejecutando en segundo plano.\n" +
            "Puede continuar usando el sistema.\n" +
            "Revise la consola para ver el progreso.\n" +
            "Total de empleados: " + empleados.size(),
            COLOR_PRIMARY);
        
        // Iniciar el hilo
        hiloNomina.start();
        
        // Registrar en auditoría
        AuditoriaSistema.getInstance().registrarAccion(
            "Cálculo de nómina iniciado en hilo separado: " + empleados.size() + " empleados");
        
        // Opcional: Mostrar diálogo de progreso (no bloqueante)
        JOptionPane.showMessageDialog(null,
            "✅ Cálculo en segundo plano iniciado\n" +
            "📊 Empleados a procesar: " + empleados.size() + "\n" +
            "🔍 Revise la consola para ver el progreso",
            "Nómina en Proceso",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void verEmpleadosPorEmpresa() {
        String nit = input("Consulta", "NIT de la empresa:");
        if (nit == null) return;
        Empresa empresa = operacionEmpresa.buscarEmpresaPorNit(nit);
        if (empresa == null) { mostrarInfo("Error", "No existe", COLOR_DANGER); return; }
        ArrayList<Empleado> lista = operacionEmpleado.obtenerEmpleadosPorEmpresa(nit);
        StringBuilder sb = new StringBuilder("Empleados en " + empresa.getNombre() + ":\n\n");
        for (Empleado e : lista) sb.append("- ").append(e.getNombre()).append("\n");
        mostrarInfo("Resultado", sb.toString(), COLOR_WARNING);
    }
    
    private static void contarEmpleadosEnEmpresa() {
        String nit = input("Contar", "NIT de la empresa:");
        if (nit == null) return;
        Empresa empresa = operacionEmpresa.buscarEmpresaPorNit(nit);
        if (empresa == null) return;
        int cant = operacionEmpleado.contarEmpleadosEnEmpresa(nit);
        mostrarInfo("Conteo", empresa.getNombre() + " tiene " + cant + " empleados.", COLOR_PRIMARY);
    }

    private static void verAuditoria() {
        ArrayList<String> historial = AuditoriaSistema.getInstance().getHistorial();
        StringBuilder sb = new StringBuilder("LOGS DEL SISTEMA (MEMORIA):\n\n");
        for (String log : historial) sb.append(log).append("\n");
        mostrarInfo("Auditoría (Singleton)", sb.toString(), COLOR_PRIMARY);
    }
    
    private static void verAuditoriaDesdeBD() {
        // Verificar conexión antes de consultar
        if (!ConexionBD.hayConexion()) {
            mostrarInfo("Error de Conexión", 
                "No hay conexión a la base de datos MySQL.\n" +
                "Verifique que XAMPP esté ejecutándose.\n" +
                "Los datos solo se muestran desde memoria.",
                COLOR_DANGER);
            verAuditoria();
            return;
        }
        
        ArrayList<String> historial = AuditoriaSistema.getInstance().obtenerHistorialDesdeBD();
        
        if (historial.isEmpty()) {
            mostrarInfo("Información", "No hay registros en la base de datos", COLOR_WARNING);
            return;
        }
        
        StringBuilder sb = new StringBuilder("HISTORIAL DESDE BASE DE DATOS (MySQL):\n\n");
        sb.append("Total de registros: ").append(historial.size()).append("\n\n");
        
        for (String log : historial) {
            sb.append(log).append("\n");
        }
        
        mostrarInfo("Auditoría (JDBC - MySQL)", sb.toString(), COLOR_PRIMARY);
    }
    
    private static void modificarEmpleado() {
        String doc = input("Modificar", "Documento:");
        if (doc == null) return;
        
        try {
            Empleado e = operacionEmpleado.buscarEmpleadoPorDocumento(doc);
            
            if (e == null) {
                throw new EmpleadoNoEncontradoException("No existe empleado con documento: " + doc);
            }
            
            // --- PATRÓN MEMENTO (GUARDAR ESTADO ANTES) ---
            GestorRespaldos.getInstance().guardarRespaldo(e);
            
            String nNom = input("Modificar", "Nuevo nombre (actual: " + e.getNombre() + "):");
            String nSueldo = input("Modificar", "Nuevo sueldo/hora:");
            
            if (nNom != null && !nNom.isEmpty()) e.setNombre(nNom);
            
            if (nSueldo != null && !nSueldo.isEmpty()) {
                try {
                    double nuevoSueldo = Double.parseDouble(nSueldo);
                    if (nuevoSueldo <= 0) {
                        throw new DatosInvalidosException("El sueldo debe ser mayor a cero");
                    }
                    e.setSueldoHora(nuevoSueldo);
                } catch (NumberFormatException ex) {
                    throw new DatosInvalidosException("Por favor, ingrese solo números para el sueldo");
                }
            }
            
            AuditoriaSistema.getInstance().registrarAccion("Modificado empleado " + e.getDocumento());
            mostrarInfo("Exito", "Modificado. Puede deshacer el cambio.", COLOR_SUCCESS);
            
        } catch (EmpleadoNoEncontradoException e) {
            mostrarInfo("Empleado No Encontrado", e.getMessage(), COLOR_DANGER);
        } catch (DatosInvalidosException e) {
            mostrarInfo("Datos Inválidos", e.getMessage(), COLOR_WARNING);
        }
    }

    private static void deshacerModificacion() {
        // --- PATRÓN MEMENTO (RESTAURAR ESTADO) ---
        if (GestorRespaldos.getInstance().deshacer()) {
            AuditoriaSistema.getInstance().registrarAccion("Se aplicó UNDO (Memento).");
            mostrarInfo("Exito", "Estado anterior restaurado.", COLOR_SUCCESS);
        } else {
            mostrarInfo("Atencion", "Nada que deshacer.", COLOR_WARNING);
        }
    }

    private static void cambiarEstrategiaDePago() {
        String doc = input("Cambiar Estrategia", "Documento del empleado:");
        if (doc == null) return;

        try {
            Empleado e = operacionEmpleado.buscarEmpleadoPorDocumento(doc);
            
            if (e == null) {
                throw new EmpleadoNoEncontradoException("No existe empleado con documento: " + doc);
            }

            String[] opciones = {"Pago Fijo", "Pago por Hora", "Pago por Comisión"};
            String seleccion = (String) JOptionPane.showInputDialog(null, 
                    "Seleccione la nueva forma de pago para: " + e.getNombre(),
                    "Cambiar Estrategia", 3, null, opciones, opciones[0]);

            if (seleccion != null) {
                switch (seleccion) {
                    case "Pago Fijo":
                        e.setEstrategiaPago(new PagoFijo());
                        break;
                    case "Pago por Hora":
                        e.setEstrategiaPago(new PagoPorHora());
                        break;
                    case "Pago por Comisión":
                        e.setEstrategiaPago(new PagoComision());
                        break;
                }
                AuditoriaSistema.getInstance().registrarAccion("Cambio de estrategia a [" + seleccion + "] para " + e.getNombre());
                mostrarInfo("Éxito", "Estrategia de pago actualizada.\nNuevo sueldo calculado: $" + String.format("%,.0f", e.calcularSueldo()), COLOR_SUCCESS);
            }
        } catch (EmpleadoNoEncontradoException e) {
            mostrarInfo("Empleado No Encontrado", e.getMessage(), COLOR_DANGER);
        }
    }
}