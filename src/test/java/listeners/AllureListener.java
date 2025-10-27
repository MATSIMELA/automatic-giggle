package listeners;

import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.BrowserFactory;
import java.io.ByteArrayInputStream;

public class AllureListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        Page page = BrowserFactory.page;
        if (page != null) {
            byte[] screenshot = page.screenshot();
            Allure.addAttachment("Failure Screenshot", new ByteArrayInputStream(screenshot));
        }
    }
}
