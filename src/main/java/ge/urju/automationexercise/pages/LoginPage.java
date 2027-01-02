package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {

    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public Locator loginHeading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Login to your account"));
    }

    public Locator loginEmail() {
        return page.getByTestId("login-email");
    }

    public Locator loginPassword() {
        return page.getByTestId("login-password");
    }

    public Locator invalidLoginEmail() {
        return page.locator("input[data-qa='login-email']:invalid");
    }

    public Locator invalidLoginPassword() {
        return page.locator("input[data-qa='login-password']:invalid");
    }

    public Locator loginButton() {
        return page.getByTestId("login-button");
    }

    public Locator signupHeading() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("New User Signup!"));
    }

    public Locator signupName() {
        return page.getByTestId("signup-name");
    }

    public Locator signupEmail() {
        return page.getByTestId("signup-email");
    }

    public Locator signupButton() {
        return page.getByTestId("signup-button");
    }

    public Locator loginError() {
        return page.getByText("Your email or password is incorrect!");
    }

    public Locator signupError() {
        return page.getByText("Email Address already exist!");
    }
}
