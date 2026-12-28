package ge.urju.automationexercise.factory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public final class BrowserFactory {
    private BrowserFactory() {
    }

    public static Browser launch(Playwright playwright, String engine, boolean headless) {
        BrowserType type = switch (engine.toLowerCase()) {
            case "chromium" -> playwright.chromium();
            case "firefox" -> playwright.firefox();
            case "webkit" -> playwright.webkit();
            default -> throw new IllegalArgumentException(
                    "Unknown browser: " + engine + " (use chromium, firefox or webkit)");
        };
        return type.launch(new BrowserType.LaunchOptions().setHeadless(headless));
    }
}