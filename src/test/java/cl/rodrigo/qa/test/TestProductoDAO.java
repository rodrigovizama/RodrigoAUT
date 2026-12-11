package cl.rodrigo.qa.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import cl.rodrigo.qa.dao.ProductoDAO;
import java.util.List;

import cl.rodrigo.qa.modelo.Producto;

public class TestProductoDAO {

    @Test
    public void obtenerProductos() {

        ProductoDAO dao =
                new ProductoDAO();

        List<Producto> productos =
                dao.obtenerProductos();

        for(Producto p : productos) {

            System.out.println(
                    p.getIdProducto()
                    + " - "
                    + p.getNombre()
                    + " - "
                    + p.getPrecio());
        }

        Assert.assertFalse(
                productos.isEmpty());
    }
    @Test
    public void obtenerProductoPorId() {

        ProductoDAO dao =
                new ProductoDAO();

        Producto producto =
                dao.obtenerProductoPorId(1);

        Assert.assertNotNull(producto);

        System.out.println(
                producto.getNombre());
        
        System.out.println(
                producto.getStock());

    }
    
}