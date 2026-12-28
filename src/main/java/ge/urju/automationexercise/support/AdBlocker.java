package ge.urju.automationexercise.support;

import com.microsoft.playwright.BrowserContext;
import ge.urju.automationexercise.config.Config;

import java.net.URI;

public final class AdBlocker {

    private AdBlocker() {
    }

    public static void install(BrowserContext context) {
        String siteHost = URI.create(Config.baseUrl()).getHost();
        context.route("**/*", route -> {
            String requestHost = URI.create(route.request().url()).getHost();
            String type = route.request().resourceType();
            boolean sameSite = requestHost == null
                    || requestHost.equals(siteHost)
                    || requestHost.endsWith("." + siteHost);
            boolean heavy = type.equals("image") || type.equals("font") || type.equals("media");
            if (sameSite && !heavy) {
                route.resume();
            } else {
                route.abort();
            }
        });
    }
}