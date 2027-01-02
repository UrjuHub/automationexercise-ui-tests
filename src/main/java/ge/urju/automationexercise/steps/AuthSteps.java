package ge.urju.automationexercise.steps;

import com.microsoft.playwright.Page;
import ge.urju.automationexercise.model.TestUser;
import ge.urju.automationexercise.pages.AccountConfirmationPage;
import ge.urju.automationexercise.pages.HomePage;
import ge.urju.automationexercise.pages.LoginPage;
import ge.urju.automationexercise.pages.SignupPage;
import ge.urju.automationexercise.support.PageOpener;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AuthSteps {

    private final Page page;
    private final HomePage homePage;
    private final LoginPage loginPage;
    private final SignupPage signupPage;
    private final AccountConfirmationPage confirmationPage;

    public AuthSteps(Page page) {
        this.page = page;
        this.homePage = new HomePage(page);
        this.loginPage = new LoginPage(page);
        this.signupPage = new SignupPage(page);
        this.confirmationPage = new AccountConfirmationPage(page);
    }

    @Step("Open the Signup / Login page")
    public AuthSteps openLoginPage() {
        PageOpener.openLink(page, homePage.navigationLink("Signup / Login"));
        assertThat(loginPage.loginHeading()).isVisible();
        return this;
    }

    @Step("Start signup with name {name} and email {email}")
    public AuthSteps startSignup(String name, String email) {
        loginPage.signupName().fill(name);
        loginPage.signupEmail().fill(email);
        loginPage.signupButton().click();
        return this;
    }

    @Step("Fill in the account information")
    public AuthSteps fillAccountInformation(TestUser user) {
        assertThat(signupPage.heading()).isVisible();
        signupPage.titleMr().check();
        signupPage.password().fill(user.password());
        signupPage.day().selectOption("10");
        signupPage.month().selectOption("5");
        signupPage.year().selectOption("1995");
        signupPage.newsletter().check();
        signupPage.offers().check();
        signupPage.firstName().fill(user.firstName());
        signupPage.lastName().fill(user.lastName());
        signupPage.company().fill(user.company());
        signupPage.address().fill(user.address());
        signupPage.country().selectOption(user.country());
        signupPage.state().fill(user.state());
        signupPage.city().fill(user.city());
        signupPage.zipcode().fill(user.zipcode());
        signupPage.mobile().fill(user.mobile());
        return this;
    }

    @Step("Create the account")
    public AuthSteps createAccount() {
        signupPage.createAccountButton().click();
        assertThat(confirmationPage.createdHeading()).isVisible();
        return this;
    }

    @Step("Continue after the confirmation")
    public AuthSteps continueAfterConfirmation() {
        confirmationPage.continueButton().click();
        return this;
    }

    @Step("Register a new user {user.email}")
    public AuthSteps registerNewUser(TestUser user) {
        openLoginPage();
        startSignup(user.name(), user.email());
        fillAccountInformation(user);
        createAccount();
        continueAfterConfirmation();
        verifyLoggedInAs(user.name());
        return this;
    }

    @Step("Verify the header shows the logged in user {name}")
    public AuthSteps verifyLoggedInAs(String name) {
        assertThat(homePage.loggedInAs(name)).isVisible();
        return this;
    }

    @Step("Log in with email {email}")
    public AuthSteps login(String email, String password) {
        loginPage.loginEmail().fill(email);
        loginPage.loginPassword().fill(password);
        loginPage.loginButton().click();
        return this;
    }

    @Step("Log out")
    public AuthSteps logout() {
        homePage.navigationLink("Logout").click();
        assertThat(loginPage.loginHeading()).isVisible();
        return this;
    }

    @Step("Delete the account")
    public AuthSteps deleteAccount() {
        homePage.navigationLink("Delete Account").click();
        assertThat(confirmationPage.deletedHeading()).isVisible();
        confirmationPage.continueButton().click();
        return this;
    }

    @Step("Verify the incorrect login message is shown")
    public AuthSteps verifyLoginErrorShown() {
        assertThat(loginPage.loginError()).isVisible();
        return this;
    }

    @Step("Verify the browser rejects the login email field")
    public AuthSteps verifyLoginEmailRejected() {
        // The browser moves focus to the invalid field only when it blocks the form
        assertThat(loginPage.invalidLoginEmail()).isFocused();
        return this;
    }

    @Step("Verify the browser rejects the login password field")
    public AuthSteps verifyLoginPasswordRejected() {
        assertThat(loginPage.invalidLoginPassword()).isFocused();
        return this;
    }

    @Step("Verify the existing email message is shown")
    public AuthSteps verifySignupErrorShown() {
        assertThat(loginPage.signupError()).isVisible();
        return this;
    }
}
