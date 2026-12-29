package ge.urju.automationexercise.tests;

import ge.urju.automationexercise.base.BaseTest;
import ge.urju.automationexercise.steps.CartSteps;
import ge.urju.automationexercise.steps.HomeSteps;
import ge.urju.automationexercise.steps.ProductsSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

@Epic("Automation Exercise")
@Feature("Cart")
public class CartTest extends BaseTest {

    private ProductsSteps openProductsPage() {
        return new HomeSteps(page).open().openProducts().verifyPageIsOpen();
    }

    @Test
    @Story("Empty cart")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-CART-01: The empty cart shows a message")
    public void emptyCartShowsMessage() {
        new HomeSteps(page).open();
        new CartSteps(page).openFromHeader().verifyCartIsEmpty();
    }

    @Test
    @Story("Add to cart")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-CART-02: Add a product from the product list")
    public void addProductFromList() {
        openProductsPage()
                .addToCart("Blue Top")
                .viewCartFromPopup()
                .verifyProductInCart("Blue Top")
                .verifyQuantity("Blue Top", 1);
    }

    @Test
    @Story("Add to cart")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-CART-03: Add a product from the details page with a quantity")
    public void addProductFromDetailsWithQuantity() {
        openProductsPage()
                .openProductDetails("Blue Top")
                .setQuantity(3)
                .addToCart()
                .viewCartFromPopup()
                .verifyQuantity("Blue Top", 3)
                .verifyTotal("Blue Top", "Rs. 1500");
    }

    @Test
    @Story("Add to cart")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-CART-04: Add two different products")
    public void addTwoProducts() {
        ProductsSteps products = openProductsPage();
        products.addToCart("Blue Top").continueShopping();
        products.addToCart("Men Tshirt")
                .viewCartFromPopup()
                .verifyRowCount(2)
                .verifyProductInCart("Blue Top")
                .verifyProductInCart("Men Tshirt");
    }

    @Test
    @Story("Remove from cart")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-CART-05: Remove a product from the cart")
    public void removeProductFromCart() {
        openProductsPage()
                .addToCart("Blue Top")
                .viewCartFromPopup()
                .verifyProductInCart("Blue Top")
                .removeProduct("Blue Top")
                .verifyCartIsEmpty();
    }
}
