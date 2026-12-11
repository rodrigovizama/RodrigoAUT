package cl.rodrigo.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmacionPage {

    private WebDriver driver;

    public ConfirmacionPage(
            WebDriver driver) {

        this.driver = driver;
    }

    private By titulo = By.tagName("h1");

    public String obtenerTitulo() {

        return driver
                .findElement(titulo)
                .getText();
    }
}