package cl.rodrigo.qa.test;

import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import cl.rodrigo.qa.helpers.Helper;
import cl.rodrigo.qa.pages.LoginPage;

public class TestLogin extends Helper {

    LoginPage login;

    @BeforeMethod
    public void setUp() {
        iniciarDriver();
        /*navegar("http://localhost:8081/RodrigoAUT/Login.html");*/
        String baseUrl = System.getenv("APP_URL") != null 
                ? System.getenv("APP_URL") 
                : "http://localhost:8081/RodrigoAUT";
        navegar(baseUrl + "/Login.html");
        login = new LoginPage(getDriver());
    }

    @Test
    public void validarLogin() {
        login.login("rodrigo", "12345");

        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("productos.html"));

        String urlActual = getDriver().getCurrentUrl();
        Assert.assertTrue(
                urlActual.contains("productos.html"),
        		//urlActual.contains("pagina_inexistente.html"),
                "No redirigió a productos.html");
    }
}