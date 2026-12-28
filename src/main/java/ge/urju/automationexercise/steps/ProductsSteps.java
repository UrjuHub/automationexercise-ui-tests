package ge.urju.automationexercise.steps;

import com.microsoft.playwright.Page;
import ge.urju.automationexercise.pages.ProductsPage;
import io.qameta.allure.Step;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductsSteps {
    private final Page page;
    private final ProductsPage productsPage;

    public ProductsSteps(Page page) {
        this.page = page;
        this.productsPage = new ProductsPage(page);
    }

    @Step("Verify the All Products page is open")
    public ProductsSteps verifyPageIsOpen() {
        assertThat(page).hasURL(Pattern.compile(".*/products$"));
        assertThat(productsPage.heading()).isVisible();
        return this;
    }
}