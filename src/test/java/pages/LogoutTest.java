package pages;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends TestBase {

    @Test(description = "Verify logout works from cart page using the invisible Open Menu button")
    public void testLogoutFromCart() {
        // Step 1 - Login
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("standard_user", "secret_sauce");

        // Step 2 - Add item and go to cart
        HomePage homePage = new HomePage(page);
        homePage.addFirstItemToCart();
        homePage.openCart();

        // Step 3 - Logout from cart page
        CartPage cartPage = new CartPage(page);  
        cartPage.logout();

        // Step 4 - Verify redirect back to login
        Assert.assertTrue(page.url().contains("https://www.saucedemo.com/v1/index.html"), "Logout failed!");
    }
}
