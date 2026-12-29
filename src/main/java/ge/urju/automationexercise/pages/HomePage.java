package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HomePage {
    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public Locator navigationLink(String name) {
        return page.locator("header#header")
                .getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName(name));
    }

    public Locator sectionHeading(String name) {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(name));
    }

    public Locator loggedInAs(String name) {
        return page.locator("header#header").getByText("Logged in as " + name);
    }
}