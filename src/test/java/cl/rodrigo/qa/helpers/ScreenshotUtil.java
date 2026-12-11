package cl.rodrigo.qa.helpers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static String capturarPantalla(WebDriver driver, String nombreTest) {
        if (driver == null) {
            return null;
        }

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String carpeta = "ExtentReports/screenshots/";
        new File(carpeta).mkdirs();

        String rutaArchivo = carpeta + nombreTest + "_" + timestamp + ".png";
        File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destino = new File(rutaArchivo);

        try {
            Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return "screenshots/" + nombreTest + "_" + timestamp + ".png";
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
