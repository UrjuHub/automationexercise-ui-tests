package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPromptModal {

    private final Page page;

    public LoginPromptModal(Page page) {
        this.page = page;
    }

    public Locator modal() {
        return page.locator("#checkoutModal");
    }

    public Locator registerLoginLink() {
        return modal().getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Register / Login"));
    }

    public Locator continueOnCartButton() {
        return modal().getByText("Continue On Cart");
    }
}