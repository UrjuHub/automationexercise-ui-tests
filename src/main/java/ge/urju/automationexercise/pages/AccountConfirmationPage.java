package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AccountConfirmationPage {

    private final Page page;

    public AccountConfirmationPage(Page page) {
        this.page = page;
    }

    public Locator createdHeading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Account Created!"));
    }

    public Locator deletedHeading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Account Deleted!"));
    }

    public Locator continueButton() {
        return page.getByTestId("continue-button");
    }
}