package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ProductDetailsPage {

    private final Page page;

    public ProductDetailsPage(Page page) {
        this.page = page;
    }

    public Locator info() {
        return page.locator(".product-information");
    }

    public Locator name() {
        return info().locator("h2");
    }

    public Locator field(String label) {
        return info().locator("p").filter(new Locator.FilterOptions().setHasText(label));
    }

    public Locator quantityInput() {
        return info().locator("input").first();
    }

    public Locator addToCartButton() {
        return info().getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Add to cart"));
    }
}