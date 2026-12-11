package cl.rodrigo.qa.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import cl.rodrigo.qa.helpers.Helper;
import cl.rodrigo.qa.pages.LoginPage;
import cl.rodrigo.qa.pages.ProductosPage;

public class TestCarrito
        extends Helper {

    LoginPage login;

    ProductosPage productos;

    @BeforeMethod
    public void setUp() {

        iniciarDriver();

        navegar(
        "file:///C:/WorkSpaces_Automation/Ambiente_Base/RodrigoAUT/src/test/resources/html/Login.html");

        login =
            new LoginPage(
                getDriver());

        productos =
            new ProductosPage(
                getDriver());
    }

    @Test
    public void compraBasica() {

        login.login(
                "Rodrigo",
                "12345");

        productos.agregarNotebook();

        productos.agregarTablet();

        productos.clickComprar();

        Assert.assertTrue(
            getDriver()
                .getCurrentUrl()
                .contains("confirmacion"));
    }
}