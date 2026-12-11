package cl.rodrigo.qa.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/qa_automation";
    private static final String USER = "root";
    private static final String PASSWORD = "admin123"; // Ajusta si cambiaste la clave

    public static Connection getConnection()
            throws SQLException {

        try {

            Class.forName(
                "com.mysql.cj.jdbc.Driver");

        } catch (
                ClassNotFoundException e) {

            throw new SQLException(
                    "Driver MySQL no encontrado",
                    e);
        }

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD);
    }
}