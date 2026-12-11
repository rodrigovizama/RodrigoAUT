package cl.rodrigo.qa.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import cl.rodrigo.qa.dao.CompraDAO;
import cl.rodrigo.qa.dao.ProductoDAO;
import cl.rodrigo.qa.modelo.Carrito;

public class TestSinStock {

    @Test
    public void compraSinStock() {

        ProductoDAO productoDAO =
                new ProductoDAO();

        productoDAO.actualizarStock(
                1,
                0);

        Carrito carrito =
                new Carrito();

        carrito.agregarProducto(
                productoDAO.obtenerProductoPorId(1));

        CompraDAO compraDAO =
                new CompraDAO();

        boolean resultado =
                compraDAO.realizarCompra(
                        1,
                        carrito.getProductos());

        Assert.assertFalse(resultado);
    }
}