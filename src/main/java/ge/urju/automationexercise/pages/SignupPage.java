package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class SignupPage {

    private final Page page;

    public SignupPage(Page page) {
        this.page = page;
    }

    public Locator heading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Enter Account Information"));
    }

    public Locator titleMr() {
        return page.locator("#id_gender1");
    }

    public Locator password() {
        return page.getByTestId("password");
    }

    public Locator day() {
        return page.getByTestId("days");
    }

    public Locator month() {
        return page.getByTestId("months");
    }

    public Locator year() {
        return page.getByTestId("years");
    }

    public Locator newsletter() {
        return page.locator("#newsletter");
    }

    public Locator offers() {
        return page.locator("#optin");
    }

    public Locator firstName() {
        return page.getByTestId("first_name");
    }

    public Locator lastName() {
        return page.getByTestId("last_name");
    }

    public Locator company() {
        return page.getByTestId("company");
    }

    public Locator address() {
        return page.getByTestId("address");
    }

    public Locator country() {
        return page.getByTestId("country");
    }

    public Locator state() {
        return page.getByTestId("state");
    }

    public Locator city() {
        return page.getByTestId("city");
    }

    public Locator zipcode() {
        return page.getByTestId("zipcode");
    }

    public Locator mobile() {
        return page.getByTestId("mobile_number");
    }

    public Locator createAccountButton() {
        return page.getByTestId("create-account");
    }
}