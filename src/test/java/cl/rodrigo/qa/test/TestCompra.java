package cl.rodrigo.qa.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import cl.rodrigo.qa.dao.CompraDAO;
import cl.rodrigo.qa.dao.ProductoDAO;
import cl.rodrigo.qa.modelo.Carrito;

public class TestCompra {

    @Test
    public void registrarCompra() {

        ProductoDAO productoDAO =
                new ProductoDAO();

        CompraDAO compraDAO =
                new CompraDAO();

        Carrito carrito =
                new Carrito();

        carrito.agregarProducto(
                productoDAO.obtenerProductoPorId(1));

        carrito.agregarProducto(
                productoDAO.obtenerProductoPorId(2));

        boolean resultado =
                compraDAO.realizarCompra(
                        1,
                        carrito.getProductos());

        Assert.assertTrue(resultado);
    }
}