package ge.urju.automationexercise.support;

import com.microsoft.playwright.BrowserContext;
import ge.urju.automationexercise.config.Config;

import java.net.URI;

public final class AdBlocker {

    private AdBlocker() {
    }

    public static void install(BrowserContext context) {
        String siteHost = URI.create(Config.baseUrl()).getHost();
        context.route(url -> isThirdParty(url, siteHost), route -> route.abort());
        context.route("**/*.{png,jpg,jpeg,gif,webp,svg,woff,woff2,ttf,eot}", route -> route.abort());
    }

    private static boolean isThirdParty(String url, String siteHost) {
        try {
            String host = URI.create(url).getHost();
            return host != null && !host.equals(siteHost) && !host.endsWith("." + siteHost);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}