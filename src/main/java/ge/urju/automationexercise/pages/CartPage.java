package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CartPage {

    private final Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    public Locator emptyMessage() {
        return page.getByText("Cart is empty!");
    }

    public Locator rows() {
        return page.locator("#cart_info_table tbody tr");
    }

    public Locator row(String productName) {
        return rows().filter(new Locator.FilterOptions().setHasText(productName));
    }

    public Locator quantity(String productName) {
        return row(productName).locator(".cart_quantity");
    }

    public Locator total(String productName) {
        return row(productName).locator(".cart_total");
    }

    public Locator deleteButton(String productName) {
        return row(productName).locator(".cart_quantity_delete");
    }

    public Locator proceedToCheckoutButton() {
        return page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Proceed To Checkout"));
    }

}
