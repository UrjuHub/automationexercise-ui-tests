package ge.urju.automationexercise.tests;

import ge.urju.automationexercise.base.BaseTest;
import ge.urju.automationexercise.steps.HomeSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import java.util.List;

@Epic("Automation Exercise")
@Feature("Home page")
public class HomePageTest extends BaseTest {

    @Test(description = "The home page opens with its title and main section")
    @Story("Open the home page")
    @Description("The page title is Automation Exercise and the Features Items section is visible")
    @Severity(SeverityLevel.BLOCKER)
    public void homePageOpens() {
        new HomeSteps(page)
                .open()
                .verifyTitle("Automation Exercise")
                .verifySectionVisible("Features Items");
    }

    @Test(description = "The main navigation links are visible")
    @Story("Navigation")
    @Description("Home, Products, Cart, Signup / Login, Test Cases, API Testing and Contact us are shown in the header")
    @Severity(SeverityLevel.CRITICAL)
    public void navigationLinksAreVisible() {
        new HomeSteps(page)
                .open()
                .verifyNavigationLinks(List.of(
                        "Home", "Products", "Cart", "Signup / Login",
                        "Test Cases", "API Testing", "Contact us"));
    }

    @Test(description = "The Products link opens the All Products page")
    @Story("Navigation")
    @Description("Clicking Products in the header opens the /products page with the All Products heading")
    @Severity(SeverityLevel.CRITICAL)
    public void productsLinkOpensProductsPage() {
        new HomeSteps(page)
                .open()
                .openProducts()
                .verifyPageIsOpen();
    }
}