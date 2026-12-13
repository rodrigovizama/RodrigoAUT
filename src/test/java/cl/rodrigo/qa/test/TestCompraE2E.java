package cl.rodrigo.qa.test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import cl.rodrigo.qa.dao.ProductoDAO;
import cl.rodrigo.qa.database.DBConnection;
import cl.rodrigo.qa.pages.LoginPage;
import cl.rodrigo.qa.pages.ProductosPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCompraE2E {

    private WebDriver driver;
    private ProductoDAO productoDAO;

    /*private static final String URL_LOGIN = "http://localhost:8081/RodrigoAUT/Login.html";*/
    private static final String BASE_URL = System.getenv("APP_URL") != null 
            ? System.getenv("APP_URL") 
            : "http://localhost:8081/RodrigoAUT";
    private static final String URL_LOGIN = BASE_URL + "/Login.html";
    private static final int ID_NOTEBOOK = 1;
    private static final int ID_TABLET = 2;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        productoDAO = new ProductoDAO();
    }

    @Test(description = "Flujo E2E: Login -> Agregar Notebook y Tablet -> Comprar -> Validar Stock y Compra en MySQL")
    public void testFlujoCompraCompletoE2E() throws InterruptedException {
        // 1. Consultar estado inicial en MySQL antes de la compra
    	productoDAO.actualizarStock(ID_NOTEBOOK, 20);
    	productoDAO.actualizarStock(ID_TABLET, 20);

    	int stockInicialNotebook = productoDAO.obtenerProductoPorId(ID_NOTEBOOK).getStock();
    	int stockInicialTablet = productoDAO.obtenerProductoPorId(ID_TABLET).getStock();
        //int stockInicialNotebook = productoDAO.obtenerProductoPorId(ID_NOTEBOOK).getStock();
        //int stockInicialTablet = productoDAO.obtenerProductoPorId(ID_TABLET).getStock();
        int totalComprasAntes = contarRegistrosCompra();

        // 2. Abrir Login e iniciar sesión
        driver.get(URL_LOGIN);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("rodrigo", "12345");

        // 3. Esperar redirección al catálogo de productos
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("productos.html"));

        // 4. Agregar Notebook y Tablet al carrito
        ProductosPage productosPage = new ProductosPage(driver);
        productosPage.agregarNotebook();
        Thread.sleep(1000);
        productosPage.agregarTablet();
        Thread.sleep(1000);

        // Validar que el total en pantalla no sea 0
        Assert.assertNotEquals(productosPage.obtenerTotalCarrito(), "0",
                "El total del carrito debería actualizarse al agregar productos.");

        // 5. Ejecutar compra y validar redirección a confirmacion.html
        productosPage.clickComprar();
        wait.until(ExpectedConditions.urlContains("confirmacion.html"));
        Assert.assertTrue(driver.getCurrentUrl().contains("confirmacion.html"),
                "Debería redirigir a la página de confirmación.");

        // 6. Validar impacto real en MySQL (JDBC)
        int stockFinalNotebook = productoDAO.obtenerProductoPorId(ID_NOTEBOOK).getStock();
        int stockFinalTablet = productoDAO.obtenerProductoPorId(ID_TABLET).getStock();
        int totalComprasDespues = contarRegistrosCompra();

        Assert.assertEquals(stockFinalNotebook, stockInicialNotebook - 1,
                "El stock del Notebook Lenovo debió descontarse en 1 unidad en MySQL.");
        Assert.assertEquals(stockFinalTablet, stockInicialTablet - 1,
                "El stock de la Tablet Samsung debió descontarse en 1 unidad en MySQL.");
        Assert.assertEquals(totalComprasDespues, totalComprasAntes + 1,
                "Debió registrarse una nueva compra en la tabla 'compra' de MySQL.");
    }

    private int contarRegistrosCompra() {
        String sql = "SELECT COUNT(*) FROM compra";
        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    @AfterMethod
    public void cerrarDriver() throws InterruptedException {
        Thread.sleep(5000);
        if (driver != null) {
            driver.quit();
        }
    }
}