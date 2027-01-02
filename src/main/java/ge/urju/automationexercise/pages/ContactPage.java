package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ContactPage {

    private final Page page;

    public ContactPage(Page page) {
        this.page = page;
    }

    public Locator heading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Get In Touch"));
    }

    public Locator name() {
        return page.getByTestId("name");
    }

    public Locator email() {
        return page.getByTestId("email");
    }

    public Locator invalidEmail() {
        return page.locator("input[data-qa='email']:invalid");
    }

    public Locator subject() {
        return page.getByTestId("subject");
    }

    public Locator message() {
        return page.getByTestId("message");
    }

    public Locator fileInput() {
        return page.locator("input[name='upload_file']");
    }

    public Locator submitButton() {
        return page.getByTestId("submit-button");
    }

    public Locator successMessage() {
        return page.locator("#contact-page .status.alert-success");
    }

    public Locator homeButton() {
        return page.locator("#form-section").getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Home"));
    }
}
