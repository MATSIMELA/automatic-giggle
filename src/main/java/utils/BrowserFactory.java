package utils;

import com.microsoft.playwright.*;

public class BrowserFactory {
    public static Playwright playwright;
    public static Browser browser;
    public static BrowserContext context;
    public static Page page;

    public static Page initBrowser(String browserType, boolean headless) {
        playwright = Playwright.create();
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(headless);

        switch (browserType.toLowerCase()) {
            case "firefox" -> {
                System.out.println("Launching Firefox...");
                browser = playwright.firefox().launch(options);
            }

            case "webkit" -> {
                System.out.println("Launching WebKit...");
                browser = playwright.webkit().launch(options);
            }

            case "chrome" -> {
                System.out.println("Launching Google Chrome (system installed)...");
                browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                        .setChannel("chrome")  
                        .setHeadless(headless)
                );
            }

            case "edge" -> {
                System.out.println("Launching Microsoft Edge (system installed)...");
                browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                        .setChannel("msedge") 
                        .setHeadless(headless)
                );
            }

            default -> {
                System.out.println("Launching default Chromium browser...");
                browser = playwright.chromium().launch(options);
            }
        }

        context = browser.newContext();
        page = context.newPage();
        return page;
    }

    public static void closeBrowser() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
