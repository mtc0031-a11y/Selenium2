package tests;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.InventoryPage;

public class InventoryTest {
    WebDriver driver;
    LoginPage loginPage;
    InventoryPage inventoryPage;

    @BeforeEach
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        // Login previo necesario para tests de inventario
        loginPage.loginCompleto("standard_user", "secret_sauce");
    }

    @Test
    public void anadirUnProductoAlCarrito() {
        inventoryPage.añadirMochila();
        assertEquals("1", inventoryPage.obtenerNumeroCarrito());
    }

    @Test
    public void anadirDosProductosAlCarrito() {
        inventoryPage.añadirMochila();
        inventoryPage.añadirLuces();
        assertEquals("2", inventoryPage.obtenerNumeroCarrito());
    }

    @Test
    public void botonCambiaTrasAnadirProducto() {
        inventoryPage.añadirMochila();
        assertTrue(inventoryPage.botonRemoveVisible());
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}