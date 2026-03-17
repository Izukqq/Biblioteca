package com.untec.biblioteca.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static Connection conexion = null;

    private static final String Driver = "org.postgresql.Driver";
    private static final String URL = "jdbc:postgresql://localhost:5432/biblioteca_untec";
    private static final String USER = "postgres";
    private static final String PASSWORD = "6zpthnGThwhq.";

    public static Connection getConexion() throws SQLException, ClassNotFoundException {
        if (conexion == null || conexion.isClosed()) {
            try {
                Class.forName(Driver);
                conexion = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Conexion exitosa a UNTEC DB!");
            } catch (ClassNotFoundException e) {
                System.err.println("Error al en conectar Base: " + e.getMessage());
                throw e;
            }
        }
        return conexion;
    }

    public static void desconectar() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("Conexion cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar conexion: " + e.getMessage());
        }
        ;
    }
}
