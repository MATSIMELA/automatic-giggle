package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.HomePage;

public class LoginTest extends TestBase {

    @Test(description = "Valid login should navigate to inventory page")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("standard_user", "secret_sauce");

        HomePage homePage = new HomePage(page);
        Assert.assertTrue(homePage.isInventoryDisplayed(), "Inventory page not loaded");
    }

    @Test(description = "Invalid login should show error message")
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("invalid_user", "wrong_pass");

        Assert.assertTrue(loginPage.isErrorVisible(), "Error message not displayed");
    }
}
