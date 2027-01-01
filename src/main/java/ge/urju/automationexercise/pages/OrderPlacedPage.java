package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class OrderPlacedPage {

    private final Page page;

    public OrderPlacedPage(Page page) {
        this.page = page;
    }

    public Locator heading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Order Placed!"));
    }

    public Locator confirmationMessage() {
        return page.getByText("Congratulations! Your order has been confirmed!");
    }

    public Locator downloadInvoiceLink() {
        return page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Download Invoice"));
    }
}