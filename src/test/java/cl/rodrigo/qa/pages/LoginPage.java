package cl.rodrigo.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By txtUsuario = By.id("usuario");
    private By txtPassword = By.id("password");
    private By btnIngresar = By.xpath("//button[contains(text(),'Ingresar')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        esperar(3000); // 1 segundo
    }
    private void esperar(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
     
    public void ingresarUsuario(String usuario) {
        driver.findElement(txtUsuario).sendKeys(usuario);
        esperar(3000); // 1 segundo
    }

    public void ingresarPassword(String password) {
        driver.findElement(txtPassword).sendKeys(password);
        esperar(3000); // 1 segundo
    }

    public void clickIngresar() {
        driver.findElement(btnIngresar).click();
        esperar(3000); // 1 segundo
    }
    
    

    public void login(String usuario, String password) {

        ingresarUsuario(usuario);
        ingresarPassword(password);
        clickIngresar();

    }
}
    







        
