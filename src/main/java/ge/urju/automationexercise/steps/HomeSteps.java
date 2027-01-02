package ge.urju.automationexercise.steps;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;
import ge.urju.automationexercise.config.Config;
import ge.urju.automationexercise.pages.HomePage;
import io.qameta.allure.Step;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HomeSteps {
    private final Page page;
    private final HomePage homePage;

    public HomeSteps(Page page) {
        this.page = page;
        this.homePage = new HomePage(page);
    }

    @Step("Open the home page")
    public HomeSteps open() {
        page.navigate(Config.baseUrl(),
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
        return this;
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