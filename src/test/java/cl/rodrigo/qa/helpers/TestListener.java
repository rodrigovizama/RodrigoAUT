package cl.rodrigo.qa.helpers;

import java.io.File;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class TestListener implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        new File("ExtentReports").mkdirs();
        String fecha = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String rutaReporte = "ExtentReports/ReporteQA_" + fecha + ".html";

        ExtentSparkReporter spark = new ExtentSparkReporter(rutaReporte);
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("Reporte Automatización QA - RodrigoAUT");
        spark.config().setReportName("Suite E2E & Regresión - Catálogo Tecnológico");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Tester QA", "Rodrigo Vizama");
        extent.setSystemInfo("Ambiente", "Tomcat 10.1 / MySQL 8.0");
        extent.setSystemInfo("Navegador", "Google Chrome");
    }

    @Override
    public void onTestStart(ITestResult result) {
        String nombre = result.getMethod().getMethodName();
        String descripcion = result.getMethod().getDescription();
        ExtentTest test = extent.createTest(nombre, descripcion != null ? descripcion : "");
        testThread.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testThread.get().log(Status.PASS, "Prueba ejecutada exitosamente.");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = testThread.get();
        test.log(Status.FAIL, "La prueba falló: " + result.getThrowable());

        WebDriver driver = obtenerDriverDesdeTest(result.getInstance());
        if (driver != null) {
            String rutaRelativa = ScreenshotUtil.capturarPantalla(driver, result.getMethod().getMethodName());
            if (rutaRelativa != null) {
                test.addScreenCaptureFromPath(rutaRelativa, "Captura al momento del fallo");
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testThread.get().log(Status.SKIP, "Prueba omitida: " + result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }

    private WebDriver obtenerDriverDesdeTest(Object instanciaTest) {
        if (instanciaTest instanceof Helper) {
            return ((Helper) instanciaTest).getDriver();
        }
        try {
            Field field = instanciaTest.getClass().getDeclaredField("driver");
            field.setAccessible(true);
            return (WebDriver) field.get(instanciaTest);
        } catch (Exception e) {
            return null;
        }
    }
}
