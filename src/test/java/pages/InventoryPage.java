package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    WebDriver driver;

    // Locators dinámicos o específicos
    By cartBadge = By.className("shopping_cart_badge");
    By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
    By addBikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    By removeButton = By.id("remove-sauce-labs-backpack");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void añadirMochila() {
        driver.findElement(addBackpack).click();
    }

    public void añadirLuces() {
        driver.findElement(addBikeLight).click();
    }

    public String obtenerNumeroCarrito() {
        return driver.findElement(cartBadge).getText();
    }

    public boolean botonRemoveVisible() {
        return driver.findElement(removeButton).isDisplayed();
    }
}