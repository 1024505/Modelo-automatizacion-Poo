package com.alkomprar.steps;

import com.alkomprar.pages.RegistroPage;
import com.alkomprar.utils.Excel;
import io.cucumber.datatable.DataTable;
import net.thucydides.core.annotations.Step;
import org.fluentlenium.core.annotation.Page;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Map;

public class RegistroSteps {
    @Page
    RegistroPage registro;

    private static final String EXCEL_PATH = "src/test/resources/Data/RegistroAlcomprar.xlsx";

    private WebDriver getDriver() {
        return registro.getDriver();
    }

    @Step("Ingresar datos de registro")
    public void ingresarDatos(DataTable dataTable) {
        Excel excel = new Excel(EXCEL_PATH);

        try {
            // Obtener primer registro directamente
            Map<String, String> datos = excel.getDataAsMap().get(0);

            // Llenar campos directamente
            registro.getDriver().findElement(registro.getTxtNombre()).sendKeys(datos.get("Nombre"));
            registro.getDriver().findElement(registro.getTxtApellido()).sendKeys(datos.get("Apellido"));
            registro.getDriver().findElement(registro.getTxtNumero()).sendKeys(datos.get("Telefono"));

            System.out.println("✓ Formulario completado exitosamente");
            System.out.println("  - Nombre: " + datos.get("Nombre"));
            System.out.println("  - Apellido: " + datos.get("Apellido"));
            System.out.println("  - Teléfono: " + datos.get("Telefono"));

        } finally {
            excel.close();
        }
    }

    @Step("Aceptar terminos y registrar")
    public void autorizarYRegistrar() {
        WebDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1. Primero manejar el checkbox de términos
        try {
            WebElement checkboxTerminos = wait.until(ExpectedConditions.elementToBeClickable(
                    driver.findElement(registro.getChAutorizar())));

            // Scroll al checkbox y hacer clic con JavaScript
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", checkboxTerminos);
            js.executeScript("arguments[0].click();", checkboxTerminos);

            // Pequeña pausa para asegurar que el checkbox se marque
            Thread.sleep(1000);

        } catch (Exception e) {
            System.out.println("Error al hacer clic en checkbox: " + e.getMessage());
        }

        // 2. Luego manejar el botón de registro
        try {
            WebElement botonRegistro = wait.until(ExpectedConditions.elementToBeClickable(
                    driver.findElement(registro.getBtnRegistrar())));

            // Scroll al botón
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", botonRegistro);

            // Esperar un momento adicional
            Thread.sleep(1000);

            // Hacer clic con JavaScript
            js.executeScript("arguments[0].click();", botonRegistro);

        } catch (Exception e) {
            System.out.println("Error al hacer clic en botón registrar: " + e.getMessage());
            // Reintentar con método alternativo
            clickBotonRegistroAlternativo();
        }
    }

    private void clickBotonRegistroAlternativo() {
        WebDriver driver = getDriver();
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            // Método alternativo 1: Ejecutar click directamente via JavaScript
            js.executeScript("document.querySelector('#alkostoRegisterForm div:nth-child(6) button').click();");
        } catch (Exception e1) {
            try {
                // Método alternativo 2: Usar XPath via JavaScript
                js.executeScript("document.evaluate('//*[@id=\"alkostoRegisterForm\"]/div[6]/button', document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.click();");
            } catch (Exception e2) {
                // Método alternativo 3: Forzar el evento click
                WebElement boton = driver.findElement(registro.getBtnRegistrar());
                js.executeScript("var event = new MouseEvent('click', {view: window, bubbles: true, cancelable: true}); arguments[0].dispatchEvent(event);", boton);
            }
        }
    }
}