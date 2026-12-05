package com.sgpc.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión con la base de datos MySQL mediante JDBC.
 * Los valores se pueden cambiar con variables de entorno
 * (SGPC_DB_URL, SGPC_DB_USER, SGPC_DB_PASS).
 */
public class ConexionBD {

    private static final String URL = System.getenv().getOrDefault("SGPC_DB_URL",
            "jdbc:mysql://localhost:3306/sgpc_bd?useSSL=false&serverTimezone=UTC");
    private static final String USUARIO = System.getenv().getOrDefault("SGPC_DB_USER", "root");
    private static final String CLAVE = System.getenv().getOrDefault("SGPC_DB_PASS", "");

    private ConexionBD() {
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
