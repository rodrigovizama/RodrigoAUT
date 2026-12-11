package cl.rodrigo.qa.dao;

import cl.rodrigo.qa.database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import cl.rodrigo.qa.modelo.Producto;
import cl.rodrigo.qa.dao.ProductoDAO;


import cl.rodrigo.qa.modelo.DetalleCompra;

public class CompraDAO {

    public int crearCompra(int idUsuario) {

        String sql =
                "INSERT INTO compra(id_usuario) VALUES(?)";

        try (

                Connection conn =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(
                                sql,
                                PreparedStatement.RETURN_GENERATED_KEYS)

        ) {

            ps.setInt(1, idUsuario);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {

                return rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return -1;
    }

    public boolean agregarDetalle(
            int idCompra,
            int idProducto,
            int cantidad) {

        String sql =
                "INSERT INTO detalle_compra " +
                "(id_compra,id_producto,cantidad) " +
                "VALUES(?,?,?)";

        try (

                Connection conn =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)

        ) {

            ps.setInt(1, idCompra);
            ps.setInt(2, idProducto);
            ps.setInt(3, cantidad);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean realizarCompra(
            int idUsuario,
            int idProducto) {

        int idCompra =
                crearCompra(idUsuario);

        if (idCompra <= 0) {
            return false;
        }

        return agregarDetalle(
                idCompra,
                idProducto,
                1);
    }
    /*public boolean realizarCompra(
            int idUsuario,
            List<DetalleCompra> carrito) {

        int idCompra =
                crearCompra(idUsuario);

        if (idCompra <= 0) {

            return false;
        }

        for (DetalleCompra detalle : carrito) {

            boolean insertado =
                    agregarDetalle(
                            idCompra,
                            detalle.getIdProducto(),
                            detalle.getCantidad());

            if (!insertado) {

                return false;
            }
        }

        return true;
    }*/

    public boolean realizarCompra(
            int idUsuario,
            List<Producto> productos) {

        int idCompra =
                crearCompra(idUsuario);

        if (idCompra <= 0) {

            return false;
        }

        ProductoDAO productoDAO =
                new ProductoDAO();
        for (Producto producto : productos) {

            if (!productoDAO.tieneStock(
                    producto.getIdProducto(),
                    1)) {

                return false;
            }

            boolean detalleInsertado =
                    agregarDetalle(
                            idCompra,
                            producto.getIdProducto(),
                            1);
       

            if (!detalleInsertado) {

                return false;
            }

            boolean stockActualizado =
                    productoDAO.descontarStock(
                            producto.getIdProducto(),
                            1);

            if (!stockActualizado) {

                return false;
            }
        }
        return true;
    }
    
}
