package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    // Locators
    By usernameField = By.id("user-name");
    By passwordField = By.id("password");
    By loginButton = By.id("login-button");
    By errorMessage = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void escribirUsuario(String usuario) {
        driver.findElement(usernameField).sendKeys(usuario);
    }

    public void escribirPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void pulsarLogin() {
        driver.findElement(loginButton).click();
    }

    // Método completo para la Parte 1
    public void loginCompleto(String usuario, String password) {
        escribirUsuario(usuario);
        escribirPassword(password);
        pulsarLogin();
    }

    public String obtenerMensajeError() {
        return driver.findElement(errorMessage).getText();
    }
}