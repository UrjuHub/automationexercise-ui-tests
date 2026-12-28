package ge.urju.automationexercise.tests;

import ge.urju.automationexercise.base.BaseTest;
import ge.urju.automationexercise.steps.HomeSteps;
import ge.urju.automationexercise.steps.ProductsSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Epic("Automation Exercise")
@Feature("Product search")
public class ProductSearchTest extends BaseTest {

    private ProductsSteps openProductsPage() {
        return new HomeSteps(page)
                .open()
                .openProducts()
                .verifyPageIsOpen();
    }

    @DataProvider(name = "caseVariants")
    public Object[][] caseVariants() {
        return new Object[][]{{"blue top"}, {"BLUE TOP"}};
    }

    @Test(description = "TC-SEARCH-01: Search by the full product name")
    @Story("Search by name")
    @Description("Searching for Blue Top shows the Searched Products heading and lists Blue Top")
    @Severity(SeverityLevel.CRITICAL)
    public void searchByFullName() {
        openProductsPage()
                .searchFor("Blue Top")
                .verifySearchResultsHeading()
                .verifyProductListed("Blue Top");
    }

    @Test(description = "TC-SEARCH-02: Search by part of the name")
    @Story("Search by name")
    @Description("Searching for Top lists the products Blue Top, Winter Top and Summer White Top")
    @Severity(SeverityLevel.NORMAL)
    public void searchByPartOfName() {
        openProductsPage()
                .searchFor("Top")
                .verifySearchResultsHeading()
                .verifyProductListed("Blue Top")
                .verifyProductListed("Winter Top")
                .verifyProductListed("Summer White Top");
    }

    @Test(description = "TC-SEARCH-03: Search for a product that does not exist")
    @Story("Search without results")
    @Description("A text that matches no product shows the Searched Products heading and an empty list")
    @Severity(SeverityLevel.NORMAL)
    public void searchWithNoResults() {
        openProductsPage()
                .searchFor("zzzzzz")
                .verifySearchResultsHeading()
                .verifyNoProductsListed();
    }

    @Test(dataProvider = "caseVariants", description = "TC-SEARCH-04: The search ignores letter case")
    @Story("Search by name")
    @Description("The same product is found with lower case and upper case text")
    @Severity(SeverityLevel.NORMAL)
    public void searchIgnoresLetterCase(String term) {
        openProductsPage()
                .searchFor(term)
                .verifySearchResultsHeading()
                .verifyProductListed("Blue Top");
    }
}