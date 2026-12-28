package ge.urju.automationexercise.support;

import com.microsoft.playwright.BrowserContext;

import java.util.regex.Pattern;

public final class AdBlocker {
    private static final Pattern AD_REQUESTS = Pattern.compile(
            ".*(googlesyndication\\.com|doubleclick\\.net|googleadservices\\.com"
                    + "|googletagservices\\.com|adservice\\.google\\.[a-z.]+).*");

    private AdBlocker() {
    }

    public static void install(BrowserContext context) {
        context.route(AD_REQUESTS, route -> route.abort());
    }
}