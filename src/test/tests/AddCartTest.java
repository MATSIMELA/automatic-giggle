package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.HomePage;
import pages.CartPage;

public class AddToCartTest extends TestBase {

    @Test(description = "Add first item to cart and verify cart contents")
    public void testAddItemToCart() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("standard_user", "secret_sauce");

        HomePage homePage = new HomePage(page);
        homePage.addFirstItemToCart();
        homePage.openCart();

        CartPage cartPage = new CartPage(page);
        Assert.assertTrue(cartPage.isItemVisible(), "Item not found in cart");
    }
}