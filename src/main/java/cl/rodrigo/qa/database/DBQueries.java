package cl.rodrigo.qa.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBQueries {

    public static String obtenerEstadoModulo(String modulo) {

        String estado = "";

        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();

            String query =
                "SELECT estado FROM verificacion_entorno WHERE modulo = '"
                        + modulo + "'";

            ResultSet rs = stmt.executeQuery(query);

            if(rs.next()) {
                estado = rs.getString("estado");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return estado;
    }
}
