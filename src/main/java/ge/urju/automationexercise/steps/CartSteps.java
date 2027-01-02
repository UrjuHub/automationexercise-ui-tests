package ge.urju.automationexercise.steps;

import com.microsoft.playwright.Page;
import ge.urju.automationexercise.pages.AddToCartModal;
import ge.urju.automationexercise.pages.CartPage;
import ge.urju.automationexercise.pages.HomePage;
import ge.urju.automationexercise.support.PageOpener;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartSteps {

    private final Page page;
    private final HomePage homePage;
    private final CartPage cartPage;
    private final AddToCartModal modal;

    public CartSteps(Page page) {
        this.page = page;
        this.homePage = new HomePage(page);
        this.cartPage = new CartPage(page);
        this.modal = new AddToCartModal(page);
    }

    @Step("Verify the 'Added!' popup is shown")
    public CartSteps verifyAddedPopupVisible() {
        assertThat(modal.title()).isVisible();
        return this;
    }

    @Step("Continue shopping")
    public CartSteps continueShopping() {
        modal.continueShoppingButton().click();
        assertThat(modal.modal()).isHidden();
        return this;
    }

    @Step("Open the cart from the popup")
    public CartSteps viewCartFromPopup() {
        PageOpener.openLink(page, modal.viewCartLink());
        return this;
    }

    @Step("Open the cart from the header")
    public CartSteps openFromHeader() {
        PageOpener.openLink(page, homePage.navigationLink("Cart"));
        return this;
    }

    @Step("Verify the cart is empty")
    public CartSteps verifyCartIsEmpty() {
        assertThat(cartPage.emptyMessage()).isVisible();
        return this;
    }

    @Step("Verify {productName} is in the cart")
    public CartSteps verifyProductInCart(String productName) {
        assertThat(cartPage.row(productName)).hasCount(1);
        return this;
    }

    @Step("Verify the cart has {expected} rows")
    public CartSteps verifyRowCount(int expected) {
        assertThat(cartPage.rows()).hasCount(expected);
        return this;
    }

    @Step("Verify quantity of {productName} is {quantity}")
    public CartSteps verifyQuantity(String productName, int quantity) {
        assertThat(cartPage.quantity(productName)).hasText(String.valueOf(quantity));
        return this;
    }

    @Step("Verify total of {productName} is {total}")
    public CartSteps verifyTotal(String productName, String total) {
        assertThat(cartPage.total(productName)).hasText(total);
        return this;
    }

    @Step("Remove {productName} from the cart")
    public CartSteps removeProduct(String productName) {
        cartPage.deleteButton(productName).click();
        return this;
    }
}
