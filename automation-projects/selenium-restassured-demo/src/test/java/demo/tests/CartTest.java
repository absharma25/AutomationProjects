package demo.tests;

import demo.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    @Test
    public void addingItemUpdatesBadge() {
        new LoginPage(driver).open().login("standard_user", "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addBackpack();
        Assert.assertEquals(inventory.cartCount(), "1");
    }
}
