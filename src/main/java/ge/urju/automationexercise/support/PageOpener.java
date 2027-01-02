package ge.urju.automationexercise.support;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.WaitUntilState;

/**
 * Opens pages and tries again when the overloaded practice site answers with a server error.
 * Use it only for plain links. Actions such as payment must not be repeated.
 */
public final class PageOpener {

    private static final int MAX_ATTEMPTS = 3;
    private static final int RETRY_DELAY_MS = 5000;

    private PageOpener() {
    }

    public static void openUrl(Page page, String url) {
        retryOnServerError(page, navigate(page, url));
    }

    public static void openLink(Page page, Locator link) {
        Response response = page.waitForResponse(
                r -> r.request().isNavigationRequest() && r.frame().equals(page.mainFrame()),
                link::click);
        retryOnServerError(page, response);
    }

    private static void retryOnServerError(Page page, Response response) {
        for (int attempt = 1; isServerError(response) && attempt < MAX_ATTEMPTS; attempt++) {
            page.waitForTimeout(RETRY_DELAY_MS);
            response = navigate(page, response.url());
        }
        if (isServerError(response)) {
            throw new IllegalStateException("The site returned HTTP " + response.status()
                    + " after " + MAX_ATTEMPTS + " attempts: " + response.url());
        }
    }

    private static Response navigate(Page page, String url) {
        return page.navigate(url, new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
    }

    private static boolean isServerError(Response response) {
        return response != null && response.status() >= 500;
    }
}
