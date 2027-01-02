package ge.urju.automationexercise.tests;

import ge.urju.automationexercise.base.BaseTest;
import ge.urju.automationexercise.model.TestUser;
import ge.urju.automationexercise.steps.AuthSteps;
import ge.urju.automationexercise.steps.HomeSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.UUID;

@Epic("Automation Exercise")
@Feature("Authentication")
public class AuthTest extends BaseTest {

    private AuthSteps openHomeAndGetAuthSteps() {
        new HomeSteps(page).open();
        return new AuthSteps(page);
    }

    @DataProvider(name = "rejectedEmails")
    public Object[][] rejectedEmails() {
        return new Object[][]{{""}, {"qa.user"}, {"qa.user@"}};
    }

    @Test
    @Story("Registration")
    @Severity(SeverityLevel.BLOCKER)
    @Description("TC-AUTH-01: Register a new user and delete the account")
    public void registerNewUserAndDeleteAccount() {
        TestUser user = TestUser.random();
        openHomeAndGetAuthSteps()
                .registerNewUser(user)
                .deleteAccount();
    }

    @Test
    @Story("Login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-AUTH-02: Log in with correct credentials")
    public void loginWithCorrectCredentials() {
        TestUser user = TestUser.random();
        AuthSteps auth = openHomeAndGetAuthSteps();
        auth.registerNewUser(user).logout();
        auth.login(user.email(), user.password())
                .verifyLoggedInAs(user.name())
                .deleteAccount();
    }

    @Test
    @Story("Login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-AUTH-03: Log in with incorrect credentials")
    public void loginWithIncorrectCredentials() {
        String unknownEmail = "nobody." + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
        openHomeAndGetAuthSteps()
                .openLoginPage()
                .login(unknownEmail, "WrongPassword1!")
                .verifyLoginErrorShown();
    }

    @Test
    @Story("Logout")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-AUTH-04: Log out")
    public void logoutReturnsToLoginPage() {
        TestUser user = TestUser.random();
        AuthSteps auth = openHomeAndGetAuthSteps();
        auth.registerNewUser(user).logout();
        auth.login(user.email(), user.password()).deleteAccount();
    }

    @Test
    @Story("Registration")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-AUTH-05: Register with an existing email")
    public void registerWithExistingEmail() {
        TestUser user = TestUser.random();
        AuthSteps auth = openHomeAndGetAuthSteps();
        auth.registerNewUser(user).logout();
        auth.startSignup("Another Name", user.email())
                .verifySignupErrorShown();
        auth.login(user.email(), user.password()).deleteAccount();
    }

    @Test
    @Story("Negative login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-AUTH-06: Log in with a registered email and a wrong password")
    public void loginWithWrongPassword() {
        TestUser user = TestUser.random();
        AuthSteps auth = openHomeAndGetAuthSteps();
        auth.registerNewUser(user).logout();
        auth.login(user.email(), "WrongPassword1!")
                .verifyLoginErrorShown();
        auth.login(user.email(), user.password())
                .verifyLoggedInAs(user.name())
                .deleteAccount();
    }

    @Test
    @Story("Negative login")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-AUTH-07: Log in to a deleted account")
    public void loginToDeletedAccount() {
        TestUser user = TestUser.random();
        openHomeAndGetAuthSteps()
                .registerNewUser(user)
                .deleteAccount()
                .openLoginPage()
                .login(user.email(), user.password())
                .verifyLoginErrorShown();
    }

    @Test(dataProvider = "rejectedEmails")
    @Story("Negative login")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-AUTH-08: Log in with an empty or malformed email")
    public void loginWithInvalidEmail(String email) {
        openHomeAndGetAuthSteps()
                .openLoginPage()
                .login(email, "AnyPassword1!")
                .verifyLoginEmailRejected();
    }

    @Test
    @Story("Negative login")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-AUTH-09: Log in with an empty password")
    public void loginWithEmptyPassword() {
        openHomeAndGetAuthSteps()
                .openLoginPage()
                .login("qa.user@example.com", "")
                .verifyLoginPasswordRejected();
    }
}