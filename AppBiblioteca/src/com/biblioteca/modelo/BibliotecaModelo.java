package com.biblioteca.modelo;

import java.sql.*;
import java.util.Properties;

public class BibliotecaModelo {
    // Configuración de conexión con Wallet
    private static final String TNS_ALIAS = "bbdd2_high";
    private static final String WALLET_PATH = "C:\\Users\\drjav\\OneDrive\\Documentos\\Ev2BD\\wallet";
    private static final String USERNAME = "biblio_one";
    private static final String PASSWORD = "Duoc_2025_s2";
    
    private Connection connection;
    
    public BibliotecaModelo() {
        // El constructor puede inicializar la conexión o hacerla bajo demanda
    }
    
    /**
     * Establece conexión con la BDD usando Wallet
     */
    public Connection conectar() throws SQLException {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            
            String url = "jdbc:oracle:thin:@" + TNS_ALIAS;
            
            Properties props = new Properties();
            props.setProperty("user", USERNAME);
            props.setProperty("password", PASSWORD);
            props.setProperty("oracle.net.tns_admin", WALLET_PATH);
            props.setProperty("oracle.net.ssl_server_dn_match", "true");
            
            this.connection = DriverManager.getConnection(url, props);
            System.out.println("✅ Conexión establecida con Wallet");
            return this.connection;
            
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver Oracle no encontrado: " + e.getMessage());
        }
    }
    
    /**
     * Cierra la conexión
     */
    public void desconectar() {
        if (this.connection != null) {
            try {
                this.connection.close();
                System.out.println("✅ Conexión cerrada");
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
    
    public void agregarLibro(String titulo, String autor) {
        String sql = "{ call PKG_BIBLIOTECA.AGREGAR_LIBRO(?, ?) }";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setString(1, titulo);
            stmt.setString(2, autor);
            stmt.execute();
            System.out.println("Libro agregado correctamente.");
        } catch (SQLException e) {
            System.err.println("Error al agregar libro: " + e.getMessage());
        }
    }
    public void agregarPrestamo(int idLibro, int idUsuario) throws Exception {
    // Implement the logic to add a loan to your database or data structure
    // Example:
    // String sql = "INSERT INTO prestamos (id_libro, id_usuario, fecha_prestamo) VALUES (?, ?, CURRENT_DATE)";
    // Use your database connection and execute the statement here
    // Throw an exception if something goes wrong
}
public void devolverLibro(int idPrestamo) throws Exception {
    // Implement the logic to mark the loan as returned in your database
    // For example, update the loan record with the return date
    // This is a placeholder implementation
    // TODO: Replace with actual database update logic
    System.out.println("Libro devuelto para el préstamo con ID: " + idPrestamo);
}
public String obtenerPrimerLibro() {
    String resultado = "Sin datos";
    String sql = "SELECT TITULO FROM LIBROS WHERE ROWNUM = 1";
    try (Statement stmt = connection.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        if (rs.next()) {
            resultado = rs.getString("TITULO");
        }
    } catch (SQLException e) {
        resultado = "Error: " + e.getMessage();
    }
    return resultado;
}
public java.util.List<String> obtenerTitulosLibros() {
    java.util.List<String> lista = new java.util.ArrayList<>();
    String sql = "SELECT nombre_libro FROM LIBRO ORDER BY nombre_libro ASC";
    try (Statement stmt = connection.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        while (rs.next()) {
            lista.add(rs.getString("nombre_libro"));
        }
    } catch (SQLException e) {
        lista.add("Error: " + e.getMessage());
    }
    return lista;
}
}
