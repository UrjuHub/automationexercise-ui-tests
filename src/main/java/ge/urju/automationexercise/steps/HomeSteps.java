package ge.urju.automationexercise.steps;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.WaitUntilState;
import ge.urju.automationexercise.config.Config;
import ge.urju.automationexercise.pages.HomePage;
import io.qameta.allure.Step;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HomeSteps {
    private static final int MAX_OPEN_ATTEMPTS = 3;
    private static final int RETRY_DELAY_MS = 5000;

    private final Page page;
    private final HomePage homePage;

    public HomeSteps(Page page) {
        this.page = page;
        this.homePage = new HomePage(page);
    }

    @Step("Open the home page")
    public HomeSteps open() {
        int status = navigateHome();
        // The practice site sometimes answers with a server error when it is overloaded
        for (int attempt = 1; status >= 500 && attempt < MAX_OPEN_ATTEMPTS; attempt++) {
            page.waitForTimeout(RETRY_DELAY_MS);
            status = navigateHome();
        }
        if (status >= 500) {
            throw new IllegalStateException("The site returned HTTP " + status
                    + " after " + MAX_OPEN_ATTEMPTS + " attempts");
        }
        return this;
    }

    private int navigateHome() {
        Response response = page.navigate(Config.baseUrl(),
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
        return response == null ? 0 : response.status();
    }

    @Step("Verify the page title is {title}")
    public HomeSteps verifyTitle(String title) {
        assertThat(page).hasTitle(title);
        return this;
    }

    @Step("Verify the {heading} section is visible")
    public HomeSteps verifySectionVisible(String heading) {
        assertThat(homePage.sectionHeading(heading)).isVisible();
        return this;
    }

    @Step("Verify the navigation links are visible")
    public HomeSteps verifyNavigationLinks(List<String> names) {
        for (String name : names) {
            assertThat(homePage.navigationLink(name)).isVisible();
        }
        return this;
    }

    @Step("Open Products from the navigation")
    public ProductsSteps openProducts() {
        homePage.navigationLink("Products").click();
        return new ProductsSteps(page);
    }

    @Step("Open Contact us from the navigation")
    public ContactSteps openContactUs() {
        homePage.navigationLink("Contact us").click();
        return new ContactSteps(page);
    }
}