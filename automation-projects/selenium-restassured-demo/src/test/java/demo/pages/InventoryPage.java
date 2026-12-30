package demo.pages;

import org.openqa.selenium.*;

public class InventoryPage {
    private final WebDriver driver;

    public InventoryPage(WebDriver driver) { this.driver = driver; }

    public String title() {
        return driver.findElement(By.className("title")).getText();
    }

    public void addBackpack() {
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
    }

    public String cartCount() {
        return driver.findElement(By.className("shopping_cart_badge")).getText();
    }
}
