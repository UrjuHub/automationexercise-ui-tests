package ge.urju.automationexercise.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class PaymentPage {

    private final Page page;

    public PaymentPage(Page page) {
        this.page = page;
    }

    public Locator nameOnCard() {
        return page.getByTestId("name-on-card");
    }

    public Locator cardNumber() {
        return page.getByTestId("card-number");
    }

    public Locator cvc() {
        return page.getByTestId("cvc");
    }

    public Locator expiryMonth() {
        return page.getByTestId("expiry-month");
    }

    public Locator expiryYear() {
        return page.getByTestId("expiry-year");
    }

    public Locator payButton() {
        return page.getByTestId("pay-button");
    }
}