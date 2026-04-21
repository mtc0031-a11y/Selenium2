ackage tests;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

public class LoginTest {
        WebDriver driver;
        LoginPage loginPage;

        @BeforeEach
        public void setup() {
                driver = new ChromeDriver();
                driver.get("https://www.saucedemo.com/");
                loginPage = new LoginPage(driver);
        }

        @Test
        public void loginCorrecto() {
                loginPage.loginCompleto("standard_user", "secret_sauce");
                assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        }

        @Test
        public void loginIncorrecto() {
                loginPage.loginCompleto("standard_user", "password_falsa");
                assertTrue(loginPage.obtenerMensajeError().contains("Username and password do not match"));
        }

        @AfterEach
        public void tearDown() {
                driver.quit();
        }
}