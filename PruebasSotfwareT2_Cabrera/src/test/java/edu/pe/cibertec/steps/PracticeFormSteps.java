package edu.pe.cibertec.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PracticeFormSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Given("el usuario navega a la pagina de formulario de practica")
    public void elUsuarioNavegaALaPaginaDeFormularioDePractica() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    @When("ingresa su nombre {string} y apellido {string}")
    public void ingresaSuNombreYApellido(String nombre, String apellido) {
        driver.findElement(By.id("firstName")).sendKeys(nombre);
        driver.findElement(By.id("lastName")).sendKeys(apellido);
    }

    @And("ingresa su email {string}")
    public void ingresaSuEmail(String email) {
        driver.findElement(By.id("userEmail")).sendKeys(email);
    }


    @And("selecciona el genero Masculino")
    public void seleccionaElGeneroMasculino() {
        WebElement radioLabel = driver.findElement(By.cssSelector("label[for='gender-radio-1']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radioLabel);
    }

    @And("selecciona el genero Femenino")
    public void seleccionaElGeneroFemenino() {
        WebElement radioLabel = driver.findElement(By.cssSelector("label[for='gender-radio-2']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radioLabel);
    }

    @And("ingresa su numero movil {string}")
    public void ingresaSuNumeroMovil(String telefono) {
        driver.findElement(By.id("userNumber")).sendKeys(telefono);
    }

    @And("selecciona el hobby Sports")
    public void seleccionaElHobbySports() {
        WebElement hobbyLabel = driver.findElement(By.cssSelector("label[for='hobbies-checkbox-1']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", hobbyLabel);
    }

    @And("ingresa su direccion actual {string}")
    public void ingresaSuDireccionActual(String direccion) {
        driver.findElement(By.id("currentAddress")).sendKeys(direccion);
    }

    @And("hace clic en el boton Submit")
    public void haceClicEnElBotonSubmit() {
        WebElement submitBtn = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);
    }

    @Then("deberia ver el modal de confirmacion con el titulo {string}")
    public void deberiaVerElModalDeConfirmacionConElTitulo(String tituloEsperado) {
        WebElement modalTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg")));
        Assertions.assertEquals(tituloEsperado, modalTitle.getText());
    }

    @Then("deberia ver el modal de confirmacion con el contenido {string}")
    public void deberiaVerElModalDeConfirmacionConElContenido(String contenidoEsperado) {
        WebElement modalBody = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal-body")));
        Assertions.assertTrue(modalBody.getText().contains(contenidoEsperado));
    }

    @Then("deberia ver que los campos requeridos tienen el borde de color rojo")
    public void deberiaVerQueLosCamposRequeridosTienenElBordeDeColorRojo() {
        WebElement firstName = driver.findElement(By.id("firstName"));

        String borderColor = firstName.getCssValue("border-color");
        Assertions.assertNotEquals("rgb(206, 212, 218)", borderColor, "El borde debería haber cambiado de color");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}