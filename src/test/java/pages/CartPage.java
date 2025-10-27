package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

public class CartPage {
    private final Page page;  //  keeps a reference to Playwright's page

    public CartPage(Page page) {
        this.page = page;     //  constructor injects the current Page from the test
    }

    public boolean isItemVisible() {
        return page.isVisible(".cart_item");
    }

    public void logout() {
    System.out.println("Attempting logout from cart page...");

    // Click invisible "Open Menu"
    page.locator("button:has-text('Open Menu')")
        .click(new Locator.ClickOptions().setForce(true));
    System.out.println("Menu button clicked!");

    // Wait for logout link and click it
    page.waitForSelector("#logout_sidebar_link",
        new Page.WaitForSelectorOptions().setTimeout(5000));
    page.click("#logout_sidebar_link");
    System.out.println("Logout link clicked!");

    // Wait for login form 
    page.waitForSelector("#login-button",
        new Page.WaitForSelectorOptions().setTimeout(7000));
    page.waitForSelector("#user-name",
        new Page.WaitForSelectorOptions().setTimeout(7000));
    System.out.println("Successfully logged out — login form visible again!");
}

}
