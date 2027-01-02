package ge.urju.automationexercise.steps;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import ge.urju.automationexercise.pages.CatalogPage;
import ge.urju.automationexercise.support.PageOpener;
import io.qameta.allure.Step;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CatalogSteps {

    private final Page page;
    private final CatalogPage catalogPage;

    public CatalogSteps(Page page) {
        this.page = page;
        this.catalogPage = new CatalogPage(page);
    }

    @Step("Verify categories are visible: {categories}")
    public CatalogSteps verifyCategoriesVisible(List<String> categories) {
        categories.forEach(category -> assertThat(catalogPage.categoryHeader(category)).isVisible());
        return this;
    }

    @Step("Verify {expected} brands are listed")
    public CatalogSteps verifyBrandCount(int expected) {
        assertThat(catalogPage.brandLinks()).hasCount(expected);
        return this;
    }

    @Step("Open category {category} / {name}")
    public CatalogSteps openSubcategory(String category, String name) {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        catalogPage.categoryHeader(category).click();
        PageOpener.openLink(page, catalogPage.subcategoryLink(category, name));
        return this;
    }

    @Step("Open brand {brand}")
    public CatalogSteps openBrand(String brand) {
        PageOpener.openLink(page, catalogPage.brandLink(brand));
        return this;
    }

    @Step("Verify listing heading is {text}")
    public CatalogSteps verifyListingHeading(String text) {
        assertThat(catalogPage.listingHeading(text)).isVisible();
        return this;
    }
}
