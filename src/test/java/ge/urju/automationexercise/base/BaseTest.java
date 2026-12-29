package ge.urju.automationexercise.base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import ge.urju.automationexercise.config.Config;
import ge.urju.automationexercise.factory.BrowserFactory;
import ge.urju.automationexercise.support.AdBlocker;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.io.ByteArrayInputStream;

public abstract class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeClass(alwaysRun = true)
    public void startBrowser() {
        playwright = Playwright.create();
        playwright.selectors().setTestIdAttribute("data-qa");
        browser = BrowserFactory.launch(playwright, Config.browser(), Config.headless());
        PlaywrightAssertions.setDefaultAssertionTimeout(Config.timeoutMs());
    }

    @BeforeMethod(alwaysRun = true)
    public void openPage() {
        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1440, 900));
        context.setDefaultTimeout(Config.timeoutMs());
        AdBlocker.install(context);
        page = context.newPage();
    }

    @AfterMethod(alwaysRun = true)
    public void closePage(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE && page != null) {
                System.out.println("[Failure] " + result.getName() + " url=" + page.url());
                try {
                    byte[] screenshot = page.screenshot(
                            new Page.ScreenshotOptions().setFullPage(true).setTimeout(5000));
                    Allure.addAttachment("Failure screenshot", "image/png",
                            new ByteArrayInputStream(screenshot), "png");
                } catch (RuntimeException e) {
                    System.out.println("[Failure] screenshot skipped: " + e.getClass().getSimpleName());
                }
            }
        } finally {
            try {
                context.close();
            } catch (RuntimeException ignored) {
            }
        }
    }

    @AfterClass(alwaysRun = true)
    public void stopBrowser() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}