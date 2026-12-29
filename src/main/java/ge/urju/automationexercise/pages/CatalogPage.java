package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CatalogPage {

    private final Page page;

    public CatalogPage(Page page) {
        this.page = page;
    }

    public Locator categoryHeader(String category) {
        return page.locator(".left-sidebar a[href='#" + category + "']");
    }

    public Locator subcategoryLink(String category, String name) {
        return page.locator(".left-sidebar #" + category)
                .getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName(name));
    }

    public Locator brandLinks() {
        return page.locator(".left-sidebar a[href^='/brand_products/']");
    }

    public Locator brandLink(String brand) {
        return page.locator(".left-sidebar a[href='/brand_products/" + brand + "']");
    }

    public Locator listingHeading(String text) {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(text));
    }
}
