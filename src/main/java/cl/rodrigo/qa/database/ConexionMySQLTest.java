/*package cl.rodrigo.qa.database;
import java.sql.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ConexionMySQLTest {
	//@Test
    public void validarConexionYConsultaLocal() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/qa_automation";
        String user = "root";
        String password = "admin123"; // Cambiar por la clave configurada en MySQL Server

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT estado FROM verificacion_entorno WHERE modulo = 'Conexion Local MySQL'")) {

            Assertions.assertFalse(conn.isClosed(), "La conexión debe estar abierta");
            Assertions.assertTrue(rs.next(), "Debe existir al menos un registro");
            Assertions.assertEquals("OPERATIVO", rs.getString("estado"));
        }
    }
}

*/