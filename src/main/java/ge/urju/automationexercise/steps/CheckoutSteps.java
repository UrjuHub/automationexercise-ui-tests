package ge.urju.automationexercise.steps;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import ge.urju.automationexercise.model.PaymentCard;
import ge.urju.automationexercise.model.TestUser;
import ge.urju.automationexercise.pages.CartPage;
import ge.urju.automationexercise.pages.CheckoutPage;
import ge.urju.automationexercise.pages.LoginPage;
import ge.urju.automationexercise.pages.LoginPromptModal;
import ge.urju.automationexercise.pages.OrderPlacedPage;
import ge.urju.automationexercise.pages.PaymentPage;
import ge.urju.automationexercise.support.PageOpener;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckoutSteps {

    private final Page page;
    private final CartPage cartPage;
    private final LoginPromptModal loginPrompt;
    private final LoginPage loginPage;
    private final CheckoutPage checkoutPage;
    private final PaymentPage paymentPage;
    private final OrderPlacedPage orderPlacedPage;

    public CheckoutSteps(Page page) {
        this.page = page;
        this.cartPage = new CartPage(page);
        this.loginPrompt = new LoginPromptModal(page);
        this.loginPage = new LoginPage(page);
        this.checkoutPage = new CheckoutPage(page);
        this.paymentPage = new PaymentPage(page);
        this.orderPlacedPage = new OrderPlacedPage(page);
    }

    @Step("Click Proceed To Checkout")
    public CheckoutSteps proceedToCheckout() {
        assertThat(cartPage.proceedToCheckoutButton()).isVisible();
        // The click handler is attached by a script at the end of the page
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        cartPage.proceedToCheckoutButton().click();
        return this;
    }

    @Step("Verify the login prompt is shown")
    public CheckoutSteps verifyLoginPromptShown() {
        assertThat(loginPrompt.modal()).isVisible();
        assertThat(loginPrompt.registerLoginLink()).isVisible();
        assertThat(loginPrompt.continueOnCartButton()).isVisible();
        return this;
    }

    @Step("Choose Register / Login in the prompt")
    public CheckoutSteps openLoginFromPrompt() {
        PageOpener.openLink(page, loginPrompt.registerLoginLink());
        assertThat(loginPage.loginHeading()).isVisible();
        return this;
    }

    @Step("Verify the checkout page shows the address and the order review")
    public CheckoutSteps verifyCheckoutPageShown() {
        assertThat(checkoutPage.addressHeading()).isVisible();
        assertThat(checkoutPage.reviewHeading()).isVisible();
        return this;
    }

    @Step("Verify the delivery address matches the user")
    public CheckoutSteps verifyDeliveryAddress(TestUser user) {
        assertThat(checkoutPage.deliveryAddress()).containsText(user.firstName() + " " + user.lastName());
        assertThat(checkoutPage.deliveryAddress()).containsText(user.address());
        assertThat(checkoutPage.deliveryAddress()).containsText(user.city());
        assertThat(checkoutPage.deliveryAddress()).containsText(user.zipcode());
        assertThat(checkoutPage.deliveryAddress()).containsText(user.country());
        assertThat(checkoutPage.deliveryAddress()).containsText(user.mobile());
        return this;
    }

    @Step("Verify the order contains {productName} with {total}")
    public CheckoutSteps verifyOrderItem(String productName, String total) {
        assertThat(checkoutPage.orderRow(productName)).isVisible();
        assertThat(checkoutPage.orderRow(productName)).containsText(total);
        return this;
    }

    @Step("Add a comment and place the order")
    public CheckoutSteps placeOrder(String comment) {
        checkoutPage.comment().fill(comment);
        checkoutPage.placeOrderButton().click();
        assertThat(paymentPage.payButton()).isVisible();
        return this;
    }

    @Step("Pay with the test card")
    public CheckoutSteps pay(PaymentCard card) {
        paymentPage.nameOnCard().fill(card.nameOnCard());
        paymentPage.cardNumber().fill(card.number());
        paymentPage.cvc().fill(card.cvc());
        paymentPage.expiryMonth().fill(card.expiryMonth());
        paymentPage.expiryYear().fill(card.expiryYear());
        paymentPage.payButton().click();
        return this;
    }

    @Step("Verify the order is placed")
    public CheckoutSteps verifyOrderPlaced() {
        assertThat(orderPlacedPage.heading()).isVisible();
        assertThat(orderPlacedPage.confirmationMessage()).isVisible();
        return this;
    }

    @Step("Download the invoice")
    public Download downloadInvoice() {
        return page.waitForDownload(() -> orderPlacedPage.downloadInvoiceLink().click());
    }

    @Step("Verify the invoice file was downloaded")
    public CheckoutSteps verifyInvoiceDownloaded(Download download) {
        org.assertj.core.api.Assertions.assertThat(download.suggestedFilename()).isNotBlank();
        org.assertj.core.api.Assertions.assertThat(download.path()).isRegularFile();
        return this;
    }
}