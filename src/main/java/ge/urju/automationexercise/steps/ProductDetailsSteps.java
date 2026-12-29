package ge.urju.automationexercise.steps;

import com.microsoft.playwright.Page;
import ge.urju.automationexercise.pages.ProductDetailsPage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductDetailsSteps {

    private final Page page;
    private final ProductDetailsPage detailsPage;

    public ProductDetailsSteps(Page page) {
        this.page = page;
        this.detailsPage = new ProductDetailsPage(page);
    }

    @Step("Verify product name is {name}")
    public ProductDetailsSteps verifyName(String name) {
        assertThat(detailsPage.name()).hasText(name);
        return this;
    }

    @Step("Verify category is {category}")
    public ProductDetailsSteps verifyCategory(String category) {
        assertThat(detailsPage.field("Category:")).containsText("Category: " + category);
        return this;
    }

    @Step("Verify price is {price}")
    public ProductDetailsSteps verifyPrice(String price) {
        assertThat(detailsPage.info()).containsText(price);
        return this;
    }

    @Step("Verify availability is {availability}")
    public ProductDetailsSteps verifyAvailability(String availability) {
        assertThat(detailsPage.field("Availability:")).containsText("Availability: " + availability);
        return this;
    }

    @Step("Verify condition is {condition}")
    public ProductDetailsSteps verifyCondition(String condition) {
        assertThat(detailsPage.field("Condition:")).containsText("Condition: " + condition);
        return this;
    }

    @Step("Verify brand is {brand}")
    public ProductDetailsSteps verifyBrand(String brand) {
        assertThat(detailsPage.field("Brand:")).containsText("Brand: " + brand);
        return this;
    }

    @Step("Verify quantity field and Add to cart button are visible")
    public ProductDetailsSteps verifyPurchaseControls() {
        assertThat(detailsPage.quantityInput()).isVisible();
        assertThat(detailsPage.addToCartButton()).isVisible();
        return this;
    }

    @Step("Set quantity to {quantity}")
    public ProductDetailsSteps setQuantity(int quantity) {
        detailsPage.quantityInput().fill(String.valueOf(quantity));
        return this;
    }

    @Step("Add the product to the cart")
    public CartSteps addToCart() {
        detailsPage.addToCartButton().click();
        return new CartSteps(page).verifyAddedPopupVisible();
    }
}