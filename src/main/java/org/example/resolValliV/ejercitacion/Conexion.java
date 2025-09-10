package org.example.resolValliV.ejercitacion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static Connection connection = null;
    private static final String URL = "jdbc:postgresql://localhost:5432/tutifruti";
    private static final String USUARIO = "postgres";
    private static final String CONTRASENA = "adminICOP2025";
    public static Connection obtenerConexion() throws SQLException {
        connection = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        return connection;
    }
    public static void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
            System.out.println("Conexión cerrada correctamente");
        }
    }
}

