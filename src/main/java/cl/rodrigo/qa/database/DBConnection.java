/*package cl.rodrigo.qa.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/qa_automation";
    private static final String USER = "root";
    private static final String PASSWORD = "admin123"; // Ajusta si cambiaste la clave
	String host = System.getenv("DB_HOST") != null ? System.getenv("DB_HOST") : "localhost";
	String port = System.getenv("DB_PORT") != null ? System.getenv("DB_PORT") : "3306";
	String db   = System.getenv("DB_NAME") != null ? System.getenv("DB_NAME") : "qa_automation";
	String user = System.getenv("DB_USER") != null ? System.getenv("DB_USER") : "root";
	String pass = System.getenv("DB_PASS") != null ? System.getenv("DB_PASS") : "admin123";

	String url = "jdbc:mysql://" + host + ":" + port + "/" + db + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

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
}*/

package cl.rodrigo.qa.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String HOST = System.getenv("DB_HOST") != null ? System.getenv("DB_HOST") : "localhost";
    private static final String PORT = System.getenv("DB_PORT") != null ? System.getenv("DB_PORT") : "3306";
    private static final String DB   = System.getenv("DB_NAME") != null ? System.getenv("DB_NAME") : "qa_automation";
    private static final String USER = System.getenv("DB_USER") != null ? System.getenv("DB_USER") : "root";
    private static final String PASSWORD = System.getenv("DB_PASS") != null ? System.getenv("DB_PASS") : "tu_password_local";

    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL no encontrado", e);
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
