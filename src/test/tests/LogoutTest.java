package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.HomePage;
import pages.CartPage;

public class LogoutTest extends TestBase {

    @Test(description = "Verify logout returns user to login page")
    public void testLogout() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("standard_user", "secret_sauce");

        HomePage homePage = new HomePage(page);
        homePage.addFirstItemToCart();
        homePage.openCart();

        CartPage cartPage = new CartPage(page);
        cartPage.logout();

        Assert.assertTrue(page.url().contains("saucedemo.com/v1/"), "Logout failed");
    }
}
