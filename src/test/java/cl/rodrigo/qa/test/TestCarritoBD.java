package cl.rodrigo.qa.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import cl.rodrigo.qa.dao.ProductoDAO;
import cl.rodrigo.qa.modelo.Carrito;
import cl.rodrigo.qa.modelo.Producto;

public class TestCarritoBD {

    @Test
    public void agregarProductosAlCarrito() {

        ProductoDAO dao =
                new ProductoDAO();

        Carrito carrito =
                new Carrito();

        Producto notebook =
                dao.obtenerProductoPorId(1);

        Producto tablet =
                dao.obtenerProductoPorId(2);

        carrito.agregarProducto(
                notebook);

        carrito.agregarProducto(
                tablet);

        System.out.println(
                "Total carrito: "
                + carrito.calcularTotal());

        Assert.assertEquals(
                carrito.getProductos()
                       .size(),
                2);
    }

}