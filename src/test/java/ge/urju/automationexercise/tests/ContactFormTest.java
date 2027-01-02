package ge.urju.automationexercise.tests;

import ge.urju.automationexercise.base.BaseTest;
import ge.urju.automationexercise.model.ContactMessage;
import ge.urju.automationexercise.steps.ContactSteps;
import ge.urju.automationexercise.steps.HomeSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.nio.file.Path;

@Epic("Automation Exercise")
@Feature("Contact form")
public class ContactFormTest extends BaseTest {

    private static final Path ATTACHMENT = Path.of("src/test/resources/files/contact-attachment.txt");

    private ContactSteps openContactForm() {
        return new HomeSteps(page)
                .open()
                .openContactUs()
                .verifyFormIsOpen();
    }

    @DataProvider(name = "rejectedEmails")
    public Object[][] rejectedEmails() {
        return new Object[][]{{""}, {"qa.contact"}};
    }

    @Test
    @Story("Submit the form")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-CONTACT-01: Submit the contact form with a file")
    public void submitFormWithFile() {
        openContactForm()
                .fillForm(ContactMessage.fake())
                .attachFile(ATTACHMENT)
                .verifyFileAttached("contact-attachment.txt")
                .submitAndConfirm()
                .verifySuccessShown()
                .returnHome()
                .verifySectionVisible("Features Items");
    }

    @Test
    @Story("Cancel the form")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-CONTACT-02: Cancel the confirmation dialog")
    public void cancelConfirmationKeepsForm() {
        ContactMessage contact = ContactMessage.fake();
        openContactForm()
                .fillForm(contact)
                .attachFile(ATTACHMENT)
                .submitAndCancel()
                .verifyFormKept(contact)
                .verifyFileAttached("contact-attachment.txt");
    }

    @Test(dataProvider = "rejectedEmails")
    @Story("Form validation")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-CONTACT-03: Submit the form with an empty or malformed email")
    public void submitWithInvalidEmail(String email) {
        ContactMessage contact = ContactMessage.withEmail(email);
        openContactForm()
                .fillForm(contact)
                .submit()
                .verifyEmailRejected()
                .verifyFormKept(contact);
    }
}
