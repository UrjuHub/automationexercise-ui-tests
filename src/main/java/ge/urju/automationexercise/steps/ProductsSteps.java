package ge.urju.automationexercise.steps;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import ge.urju.automationexercise.model.Product;
import ge.urju.automationexercise.pages.ProductsPage;
import ge.urju.automationexercise.support.PageOpener;
import io.qameta.allure.Step;

import java.util.List;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductsSteps {
    private final Page page;
    private final ProductsPage productsPage;

    public ProductsSteps(Page page) {
        this.page = page;
        this.productsPage = new ProductsPage(page);
    }

    @Step("Verify the All Products page is open")
    public ProductsSteps verifyPageIsOpen() {
        assertThat(page).hasURL(Pattern.compile(".*/products$"));
        assertThat(productsPage.heading()).isVisible();
        return this;
    }

    @Step("Search for {term}")
    public ProductsSteps searchFor(String term) {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        productsPage.searchInput().fill(term);
        productsPage.searchButton().click();
        return this;
    }

    @Step("Verify the Searched Products heading is shown")
    public ProductsSteps verifySearchResultsHeading() {
        assertThat(productsPage.searchedProductsHeading()).isVisible();
        return this;
    }

    @Step("Verify the product {name} is listed")
    public ProductsSteps verifyProductListed(String name) {
        assertThat(productsPage.productName(name)).hasCount(1);
        return this;
    }

    @Step("Verify no products are listed")
    public ProductsSteps verifyNoProductsListed() {
        assertThat(productsPage.productCards()).hasCount(0);
        return this;
    }

    @Step("Verify {expected} products are listed")
    public ProductsSteps verifyProductCount(int expected) {
        assertThat(productsPage.productCards()).hasCount(expected);
        return this;
    }

    @Step("Verify the page shows exactly the expected products")
    public ProductsSteps verifyProductsShown(List<Product> expected) {
        assertThat(productsPage.productNames())
                .hasText(expected.stream().map(Product::name).toArray(String[]::new));
        assertThat(productsPage.productPrices())
                .hasText(expected.stream().map(Product::price).toArray(String[]::new));
        return this;
    }

    @Step("Open details of {name}")
    public ProductDetailsSteps openProductDetails(String name) {
        PageOpener.openLink(page, productsPage.viewProductLink(name));
        return new ProductDetailsSteps(page);
    }

    @Step("Add {name} to the cart")
    public CartSteps addToCart(String name) {
        productsPage.productCard(name).hover();
        productsPage.addToCartButton(name).click();
        return new CartSteps(page).verifyAddedPopupVisible();
    }
}