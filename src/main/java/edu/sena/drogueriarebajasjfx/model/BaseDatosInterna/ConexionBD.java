package edu.sena.drogueriarebajasjfx.model.BaseDatosInterna;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Datos de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/drogueria_rebajas_db";
    private static final String USER = "root";
    private static final String PASSWORD = "1138525467Eidan!";
    // Método para conectar
    public static Connection conectar() {
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión exitosa a la base de datos.");
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar: " + e.getMessage());
        }
        return conexion;
    }

    // Método de prueba
    public static void main(String[] args) {
        ConexionBD.conectar();
    }
}
