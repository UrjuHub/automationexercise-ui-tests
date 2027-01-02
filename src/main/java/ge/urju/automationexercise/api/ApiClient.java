package ge.urju.automationexercise.api;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.FormData;
import com.microsoft.playwright.options.RequestOptions;
import ge.urju.automationexercise.config.Config;
import ge.urju.automationexercise.model.TestUser;

/**
 * Sends requests to the site's public API and returns the JSON body.
 * The API always answers with HTTP 200. The real result is the "responseCode" field in the body.
 */
public class ApiClient {

    private final APIRequestContext request;

    public ApiClient(APIRequestContext request) {
        this.request = request;
    }

    public JsonObject createAccount(TestUser user) {
        FormData form = FormData.create()
                .set("name", user.name())
                .set("email", user.email())
                .set("password", user.password())
                .set("title", "Mr")
                .set("birth_date", "10")
                .set("birth_month", "5")
                .set("birth_year", "1995")
                .set("firstname", user.firstName())
                .set("lastname", user.lastName())
                .set("company", user.company())
                .set("address1", user.address())
                .set("address2", "")
                .set("country", user.country())
                .set("zipcode", user.zipcode())
                .set("state", user.state())
                .set("city", user.city())
                .set("mobile_number", user.mobile());
        return body(request.post(url("createAccount"), RequestOptions.create().setForm(form)));
    }

    public JsonObject deleteAccount(TestUser user) {
        FormData form = FormData.create()
                .set("email", user.email())
                .set("password", user.password());
        return body(request.delete(url("deleteAccount"), RequestOptions.create().setForm(form)));
    }

    public JsonObject userDetails(String email) {
        return body(request.get(url("getUserDetailByEmail"), RequestOptions.create().setQueryParam("email", email)));
    }

    public JsonObject products() {
        return body(request.get(url("productsList")));
    }

    public JsonObject searchProducts(String term) {
        FormData form = FormData.create().set("search_product", term);
        return body(request.post(url("searchProduct"), RequestOptions.create().setForm(form)));
    }

    private static String url(String endpoint) {
        return Config.baseUrl() + "/api/" + endpoint;
    }

    private static JsonObject body(APIResponse response) {
        if (!response.ok()) {
            throw new IllegalStateException("API request failed: HTTP " + response.status() + " " + response.url());
        }
        return JsonParser.parseString(response.text()).getAsJsonObject();
    }
}
