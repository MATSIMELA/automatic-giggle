package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;
    private final String usernameField = "#user-name";
    private final String passwordField = "#password";
    private final String loginButton = "#login-button";
    private final String errorMessage = "[data-test='error']";

    public LoginPage(Page page) { this.page = page; }

    public void login(String username, String password) {
        page.fill(usernameField, username);
        page.fill(passwordField, password);
        page.click(loginButton);
    }

    public boolean isErrorVisible() { return page.isVisible(errorMessage); }
}
