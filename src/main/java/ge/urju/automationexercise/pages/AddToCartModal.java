package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AddToCartModal {

    private final Page page;

    public AddToCartModal(Page page) {
        this.page = page;
    }

    public Locator modal() {
        return page.locator("#cartModal");
    }

    public Locator title() {
        return modal().getByText("Added!");
    }

    public Locator viewCartLink() {
        return modal().getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("View Cart"));
    }

    public Locator continueShoppingButton() {
        return modal().getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Continue Shopping"));
    }
}
