package ge.urju.automationexercise.tests;

import ge.urju.automationexercise.base.BaseTest;
import ge.urju.automationexercise.steps.CatalogSteps;
import ge.urju.automationexercise.steps.HomeSteps;
import ge.urju.automationexercise.steps.ProductsSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import java.util.List;

@Epic("Automation Exercise")
@Feature("Catalog")
public class CatalogTest extends BaseTest {

    private ProductsSteps openProductsPage() {
        return new HomeSteps(page).open().openProducts().verifyPageIsOpen();
    }

    @Test
    @Story("Sidebar")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-CATALOG-01: Categories and brands are shown")
    public void categoriesAndBrandsAreShown() {
        openProductsPage();
        new CatalogSteps(page)
                .verifyCategoriesVisible(List.of("Women", "Men", "Kids"))
                .verifyBrandCount(8);
    }

    @Test
    @Story("Filter by category")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-CATALOG-02: Filter by category")
    public void filterByCategory() {
        ProductsSteps products = openProductsPage();
        new CatalogSteps(page)
                .openSubcategory("Women", "Dress")
                .verifyListingHeading("Women - Dress Products");
        products.verifyProductCount(3)
                .verifyProductListed("Sleeveless Dress")
                .verifyProductListed("Stylish Dress")
                .verifyProductListed("Rose Pink Embroidered Maxi Dress");
    }

    @Test
    @Story("Filter by brand")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-CATALOG-03: Filter by brand")
    public void filterByBrand() {
        ProductsSteps products = openProductsPage();
        new CatalogSteps(page)
                .openBrand("Polo")
                .verifyListingHeading("Brand - Polo Products");
        products.verifyProductCount(6)
                .verifyProductListed("Blue Top");
    }
}
