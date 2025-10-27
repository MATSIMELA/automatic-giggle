package base;

import com.microsoft.playwright.Page;
import org.testng.annotations.*;
import utils.BrowserFactory;
import utils.ConfigReader;
import listeners.AllureListener;

@Listeners(AllureListener.class)
public class TestBase {
    protected Page page;  

    @BeforeMethod
    public void setup() {
        page = BrowserFactory.initBrowser(
            ConfigReader.getProperty("browser"),
            Boolean.parseBoolean(ConfigReader.getProperty("headless"))
        );
        page.navigate(ConfigReader.getProperty("baseUrl"));
    }

    @AfterMethod
    public void tearDown() {
        BrowserFactory.closeBrowser();
    }
}
