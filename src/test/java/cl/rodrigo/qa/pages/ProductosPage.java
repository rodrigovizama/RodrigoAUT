package cl.rodrigo.qa.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductosPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProductosPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By btnNotebook = By.id("btnNotebook");
    private By btnTablet = By.id("btnTablet");
    private By btnIpad = By.id("btnIpad");
    private By btnComprar = By.id("btnComprar");
    private By totalCarrito = By.id("total");

    private void clickSeguro(By locator) {
        WebElement elemento = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
    }

    public void agregarNotebook() {
        clickSeguro(btnNotebook);
    }

    public void agregarTablet() {
        clickSeguro(btnTablet);
    }

    public void agregarIpad() {
        clickSeguro(btnIpad);
    }

    public String obtenerTotalCarrito() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalCarrito)).getText().trim();
    }

    public void clickComprar() {
        clickSeguro(btnComprar);
    }
}