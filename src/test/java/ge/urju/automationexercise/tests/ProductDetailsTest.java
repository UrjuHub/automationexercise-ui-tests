package ge.urju.automationexercise.tests;

import ge.urju.automationexercise.base.BaseTest;
import ge.urju.automationexercise.steps.HomeSteps;
import ge.urju.automationexercise.steps.ProductDetailsSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

@Epic("Automation Exercise")
@Feature("Product details")
public class ProductDetailsTest extends BaseTest {

    private ProductDetailsSteps openBlueTop() {
        return new HomeSteps(page).open().openProducts().verifyPageIsOpen()
                .openProductDetails("Blue Top");
    }

    @Test
    @Story("Product information")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC-PRODUCT-01: Product details are correct")
    public void productDetailsAreCorrect() {
        openBlueTop()
                .verifyName("Blue Top")
                .verifyCategory("Women > Tops")
                .verifyPrice("Rs. 500")
                .verifyAvailability("In Stock")
                .verifyCondition("New")
                .verifyBrand("Polo");
    }

    @Test
    @Story("Purchase controls")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC-PRODUCT-02: Product page has purchase controls")
    public void purchaseControlsAreVisible() {
        openBlueTop().verifyPurchaseControls();
    }
}
