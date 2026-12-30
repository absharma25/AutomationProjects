package demo.pages;

import org.openqa.selenium.*;

public class LoginPage {
    private final WebDriver driver;

    public LoginPage(WebDriver driver) { this.driver = driver; }

    public LoginPage open() {
        driver.get("https://www.saucedemo.com");
        return this;
    }

    public void login(String user, String password) {
        driver.findElement(By.id("user-name")).sendKeys(user);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    public String error() {
        return driver.findElement(By.cssSelector("[data-test='error']")).getText();
    }
}
