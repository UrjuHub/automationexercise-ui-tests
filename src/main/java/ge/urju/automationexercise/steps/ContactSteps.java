package ge.urju.automationexercise.steps;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import ge.urju.automationexercise.model.ContactMessage;
import ge.urju.automationexercise.pages.ContactPage;
import io.qameta.allure.Step;

import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ContactSteps {

    private final Page page;
    private final ContactPage contactPage;

    public ContactSteps(Page page) {
        this.page = page;
        this.contactPage = new ContactPage(page);
    }

    @Step("Verify the contact form is open")
    public ContactSteps verifyFormIsOpen() {
        assertThat(contactPage.heading()).isVisible();
        // The submit handler is attached by a script at the end of the page
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        return this;
    }

    @Step("Fill in the contact form with email {contact.email}")
    public ContactSteps fillForm(ContactMessage contact) {
        contactPage.name().fill(contact.name());
        contactPage.email().fill(contact.email());
        contactPage.subject().fill(contact.subject());
        contactPage.message().fill(contact.message());
        return this;
    }

    @Step("Attach the file {file}")
    public ContactSteps attachFile(Path file) {
        contactPage.fileInput().setInputFiles(file);
        return this;
    }

    @Step("Verify the file {fileName} is attached")
    public ContactSteps verifyFileAttached(String fileName) {
        // Browsers hide the real folder and report C:\fakepath\<file name>
        assertThat(contactPage.fileInput()).hasValue("C:\\fakepath\\" + fileName);
        return this;
    }

    @Step("Submit the form and press OK in the dialog")
    public ContactSteps submitAndConfirm() {
        submitAndAnswerDialog(Dialog::accept);
        return this;
    }

    @Step("Submit the form and press Cancel in the dialog")
    public ContactSteps submitAndCancel() {
        submitAndAnswerDialog(Dialog::dismiss);
        return this;
    }

    @Step("Submit the form")
    public ContactSteps submit() {
        contactPage.submitButton().click();
        return this;
    }

    @Step("Verify the success message is shown")
    public ContactSteps verifySuccessShown() {
        assertThat(contactPage.successMessage())
                .hasText("Success! Your details have been submitted successfully.");
        assertThat(contactPage.successMessage()).isVisible();
        return this;
    }

    @Step("Verify the form was not submitted and keeps its data")
    public ContactSteps verifyFormKept(ContactMessage contact) {
        assertThat(contactPage.successMessage()).isHidden();
        assertThat(contactPage.name()).hasValue(contact.name());
        assertThat(contactPage.email()).hasValue(contact.email());
        assertThat(contactPage.subject()).hasValue(contact.subject());
        assertThat(contactPage.message()).hasValue(contact.message());
        return this;
    }

    @Step("Verify the browser rejects the email field")
    public ContactSteps verifyEmailRejected() {
        // The browser moves focus to the invalid field only when it blocks the form
        assertThat(contactPage.invalidEmail()).isFocused();
        return this;
    }

    @Step("Return to the home page")
    public HomeSteps returnHome() {
        contactPage.homeButton().click();
        return new HomeSteps(page);
    }

    private void submitAndAnswerDialog(Consumer<Dialog> answer) {
        AtomicReference<String> dialogText = new AtomicReference<>();
        // The handler must be registered before the click, which waits for the dialog to close
        page.onceDialog(dialog -> {
            dialogText.set(dialog.message());
            answer.accept(dialog);
        });
        contactPage.submitButton().click();
        org.assertj.core.api.Assertions.assertThat(dialogText.get()).isEqualTo("Press OK to proceed!");
    }
}
