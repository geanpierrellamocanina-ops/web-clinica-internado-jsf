package com.clinica.internado.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conexion {

    private static final String URL = "jdbc:mysql://localhost/bdClinicaInt";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    private Conexion() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            throw new SQLException("No se encontró el driver de MySQL Connector/J.", ex);
        }
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
