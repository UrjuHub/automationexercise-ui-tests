package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CheckoutPage {

    private final Page page;

    public CheckoutPage(Page page) {
        this.page = page;
    }

    public Locator addressHeading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Address Details"));
    }

    public Locator reviewHeading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Review Your Order"));
    }

    public Locator deliveryAddress() {
        return page.locator("#address_delivery");
    }

    public Locator orderRow(String productName) {
        return page.locator("#cart_info tr").filter(new Locator.FilterOptions().setHasText(productName));
    }

    public Locator comment() {
        return page.locator("textarea[name='message']");
    }

    public Locator placeOrderButton() {
        return page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Place Order"));
    }
}