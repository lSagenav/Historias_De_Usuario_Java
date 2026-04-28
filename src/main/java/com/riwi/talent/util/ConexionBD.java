package com.riwi.talent.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/corporate_talent_hub?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "123$qwe";

    private ConexionBD() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /*
     * Legacy Java 8 hacia atrás:
     * El cierre de Connection, PreparedStatement y ResultSet solía hacerse en un bloque finally,
     * lo cual era más verboso y propenso a olvidar algún recurso.
     *
     * Java moderno:
     * try-with-resources cierra automáticamente cada recurso JDBC.
     * Esto reduce fugas de memoria y de conexiones (memory/resource leaks).
     */
}
