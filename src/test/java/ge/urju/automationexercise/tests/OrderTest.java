package ge.urju.automationexercise.tests;

import com.microsoft.playwright.Download;
import ge.urju.automationexercise.base.BaseTest;
import ge.urju.automationexercise.model.PaymentCard;
import ge.urju.automationexercise.model.TestUser;
import ge.urju.automationexercise.steps.AuthSteps;
import ge.urju.automationexercise.steps.CartSteps;
import ge.urju.automationexercise.steps.CheckoutSteps;
import ge.urju.automationexercise.steps.HomeSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

@Epic("Automation Exercise")
@Feature("Order")
public class OrderTest extends BaseTest {

    private static final String PRODUCT = "Blue Top";
    private static final String PRICE = "Rs. 500";

    private void addProductToCart() {
        new HomeSteps(page).open()
                .openProducts()
                .verifyPageIsOpen()
                .addToCart(PRODUCT)
                .continueShopping();
    }

    private CheckoutSteps checkoutAndPay(TestUser user) {
        CheckoutSteps checkout = new CheckoutSteps(page);
        new CartSteps(page).openFromHeader();
        checkout.proceedToCheckout()
                .verifyCheckoutPageShown()
                .verifyDeliveryAddress(user)
                .verifyOrderItem(PRODUCT, PRICE)
                .placeOrder("Please deliver in the afternoon")
                .pay(PaymentCard.fake())
                .verifyOrderPlaced();
        return checkout;
    }

    @Test
    @Story("Checkout")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-ORDER-01: Guest sees the login prompt at checkout")
    public void guestSeesLoginPromptAtCheckout() {
        addProductToCart();
        new CartSteps(page).openFromHeader();
        new CheckoutSteps(page)
                .proceedToCheckout()
                .verifyLoginPromptShown()
                .openLoginFromPrompt();
    }

    @Test
    @Story("Place order")
    @Severity(SeverityLevel.BLOCKER)
    @Description("TC-ORDER-02: Place an order after registration")
    public void placeOrderAfterRegistration() {
        TestUser user = TestUser.random();
        new HomeSteps(page).open();
        AuthSteps auth = new AuthSteps(page);
        auth.registerNewUser(user);
        addProductToCart();
        checkoutAndPay(user);
        auth.deleteAccount();
    }

    @Test
    @Story("Place order")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-ORDER-03: Register while checking out")
    public void placeOrderAndRegisterAtCheckout() {
        TestUser user = TestUser.random();
        AuthSteps auth = new AuthSteps(page);
        addProductToCart();
        new CartSteps(page).openFromHeader();
        new CheckoutSteps(page)
                .proceedToCheckout()
                .verifyLoginPromptShown()
                .openLoginFromPrompt();
        auth.startSignup(user.name(), user.email())
                .fillAccountInformation(user)
                .createAccount()
                .continueAfterConfirmation()
                .verifyLoggedInAs(user.name());
        checkoutAndPay(user);
        auth.deleteAccount();
    }

    @Test
    @Story("Invoice")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-ORDER-04: Download the invoice after an order")
    public void downloadInvoiceAfterOrder() {
        TestUser user = TestUser.random();
        new HomeSteps(page).open();
        AuthSteps auth = new AuthSteps(page);
        auth.registerNewUser(user);
        addProductToCart();
        CheckoutSteps checkout = checkoutAndPay(user);
        Download invoice = checkout.downloadInvoice();
        checkout.verifyInvoiceDownloaded(invoice);
        auth.deleteAccount();
    }
}