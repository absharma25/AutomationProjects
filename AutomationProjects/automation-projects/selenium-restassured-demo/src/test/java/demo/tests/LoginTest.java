package demo.tests;

import demo.pages.*;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTest extends BaseTest {
    @Test
    public void validUserSeesProducts() {
        new LoginPage(driver).open().login("standard_user", "secret_sauce");
        Assert.assertEquals(new InventoryPage(driver).title(), "Products");
    }

    @DataProvider
    public Object[][] badLogins() {
        return new Object[][] {
            {"locked_out_user", "secret_sauce", "locked out"},
            {"standard_user", "wrong", "do not match"},
            {"", "secret_sauce", "Username is required"},
        };
    }

    @Test(dataProvider = "badLogins")
    public void invalidLoginShowsError(String user, String password, String expected) {
        LoginPage page = new LoginPage(driver).open();
        page.login(user, password);
        Assert.assertTrue(page.error().contains(expected), page.error());
    }
}
