package ge.urju.automationexercise.tests;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import ge.urju.automationexercise.base.BaseTest;
import ge.urju.automationexercise.config.Config;
import ge.urju.automationexercise.model.Product;
import ge.urju.automationexercise.model.TestUser;
import ge.urju.automationexercise.steps.ApiSteps;
import ge.urju.automationexercise.steps.AuthSteps;
import ge.urju.automationexercise.steps.HomeSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

@Epic("Automation Exercise")
@Feature("UI and API hybrid checks")
public class HybridTest extends BaseTest {

    private APIRequestContext request;
    private ApiSteps api;
    private TestUser user;

    @BeforeMethod(alwaysRun = true)
    public void openApi() {
        user = null;
        // A separate request context does not share cookies with the browser
        request = playwright.request().newContext(
                new APIRequest.NewContextOptions().setTimeout(Config.timeoutMs()));
        api = new ApiSteps(request);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanUpApi() {
        try {
            if (user != null) {
                api.deleteAccountIfExists(user);
            }
        } finally {
            if (request != null) {
                request.dispose();
            }
        }
    }

    @Test
    @Story("Accounts")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-HYBRID-01: Log in on the site with an account created through the API")
    public void loginWithAccountCreatedByApi() {
        user = TestUser.random();
        api.createAccount(user);
        new HomeSteps(page).open();
        new AuthSteps(page)
                .openLoginPage()
                .login(user.email(), user.password())
                .verifyLoggedInAs(user.name());
    }

    @Test
    @Story("Accounts")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-HYBRID-02: The API returns the account registered on the site until it is deleted")
    public void accountRegisteredOnSiteIsReturnedByApi() {
        user = TestUser.random();
        new HomeSteps(page).open();
        AuthSteps auth = new AuthSteps(page).registerNewUser(user);
        api.verifyUserDetails(user);
        auth.deleteAccount();
        api.verifyUserNotFound(user.email());
    }

    @Test
    @Story("Products")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-HYBRID-03: The Products page shows the same products as the API")
    public void productsPageMatchesApi() {
        List<Product> expected = api.getProducts();
        new HomeSteps(page)
                .open()
                .openProducts()
                .verifyPageIsOpen()
                .verifyProductsShown(expected);
    }

    @Test
    @Story("Products")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-HYBRID-04: The search page shows the same products as the API search")
    public void searchResultsMatchApi() {
        List<Product> expected = api.searchProducts("dress");
        new HomeSteps(page)
                .open()
                .openProducts()
                .verifyPageIsOpen()
                .searchFor("dress")
                .verifySearchResultsHeading()
                .verifyProductsShown(expected);
    }
}
