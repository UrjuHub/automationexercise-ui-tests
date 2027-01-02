package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ProductsPage {
    private final Page page;

    public ProductsPage(Page page) {
        this.page = page;
    }

    public Locator heading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("All Products"));
    }

    public Locator searchedProductsHeading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Searched Products"));
    }

    public Locator searchInput() {
        return page.locator("#search_product");
    }

    public Locator searchButton() {
        return page.locator("#submit_search");
    }

    public Locator productCards() {
        return page.locator(".features_items .product-image-wrapper");
    }

    public Locator productNames() {
        return page.locator(".features_items .productinfo p");
    }

    public Locator productPrices() {
        return page.locator(".features_items .productinfo h2");
    }

    public Locator productName(String name) {
        return page.locator(".features_items .productinfo")
                .getByText(name, new Locator.GetByTextOptions().setExact(true));
    }

    public Locator productCard(String name) {
        return productCards().filter(new Locator.FilterOptions()
                .setHas(page.getByText(name, new Page.GetByTextOptions().setExact(true))));
    }

    public Locator addToCartButton(String name) {
        return productCard(name).locator(".product-overlay .add-to-cart");
    }

    public Locator viewProductLink(String name) {
        return productCard(name).locator(".choose a");
    }
}