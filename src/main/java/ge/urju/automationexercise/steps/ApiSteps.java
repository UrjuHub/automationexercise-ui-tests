package ge.urju.automationexercise.steps;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.microsoft.playwright.APIRequestContext;
import ge.urju.automationexercise.api.ApiClient;
import ge.urju.automationexercise.model.Product;
import ge.urju.automationexercise.model.TestUser;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ApiSteps {

    private final ApiClient api;

    public ApiSteps(APIRequestContext request) {
        this.api = new ApiClient(request);
    }

    @Step("API: create the account {user.email}")
    public ApiSteps createAccount(TestUser user) {
        verifyResponseCode(api.createAccount(user), 201);
        return this;
    }

    @Step("API: delete the account {user.email} if it still exists")
    public ApiSteps deleteAccountIfExists(TestUser user) {
        assertThat(responseCode(api.deleteAccount(user))).isIn(200, 404);
        return this;
    }

    @Step("API: verify the saved details of {user.email}")
    public ApiSteps verifyUserDetails(TestUser user) {
        JsonObject response = api.userDetails(user.email());
        verifyResponseCode(response, 200);
        JsonObject details = response.getAsJsonObject("user");
        verifyField(details, "name", user.name());
        verifyField(details, "email", user.email());
        verifyField(details, "first_name", user.firstName());
        verifyField(details, "last_name", user.lastName());
        verifyField(details, "company", user.company());
        verifyField(details, "address1", user.address());
        verifyField(details, "country", user.country());
        verifyField(details, "state", user.state());
        verifyField(details, "city", user.city());
        verifyField(details, "zipcode", user.zipcode());
        return this;
    }

    @Step("API: verify there is no account with email {email}")
    public ApiSteps verifyUserNotFound(String email) {
        verifyResponseCode(api.userDetails(email), 404);
        return this;
    }

    @Step("API: get all products")
    public List<Product> getProducts() {
        return toProducts(api.products());
    }

    @Step("API: search products by {term}")
    public List<Product> searchProducts(String term) {
        return toProducts(api.searchProducts(term));
    }

    private static List<Product> toProducts(JsonObject response) {
        verifyResponseCode(response, 200);
        List<Product> products = new ArrayList<>();
        for (JsonElement element : response.getAsJsonArray("products")) {
            JsonObject product = element.getAsJsonObject();
            products.add(new Product(product.get("name").getAsString(), product.get("price").getAsString()));
        }
        assertThat(products).as("products returned by the API").isNotEmpty();
        return products;
    }

    private static int responseCode(JsonObject response) {
        return response.get("responseCode").getAsInt();
    }

    private static void verifyResponseCode(JsonObject response, int expected) {
        assertThat(responseCode(response)).as("responseCode in %s", response).isEqualTo(expected);
    }

    private static void verifyField(JsonObject details, String field, String expected) {
        assertThat(details.get(field).getAsString()).as(field).isEqualTo(expected);
    }
}
