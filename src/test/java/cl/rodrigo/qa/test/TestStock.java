package cl.rodrigo.qa.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import cl.rodrigo.qa.dao.ProductoDAO;

public class TestStock {

    @Test
    public void descontarStock() {

        ProductoDAO dao =
                new ProductoDAO();

        boolean resultado =
                dao.descontarStock(
                        1,
                        1);

        Assert.assertTrue(resultado);
    }
    
}