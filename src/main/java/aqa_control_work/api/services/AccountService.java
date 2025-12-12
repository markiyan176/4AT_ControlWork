package aqa_control_work.api.services;

import aqa_control_work.api.core.ApiClient;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AccountService {

    @Step("API: Create new account for customer {customerId}")
    public Response createAccount(int customerId, int fromAccountId) {
        return given()
                .spec(ApiClient.getRequestSpec())
                .queryParam("customerId", customerId)
                .queryParam("newAccountType", 1)
                .queryParam("fromAccountId", fromAccountId)
                .post("/createAccount");
    }

    @Step("API: Transfer {amount} from {fromId} to {toId}")
    public Response transfer(int fromAccountId, int toAccountId, double amount) {
        return given()
                .spec(ApiClient.getRequestSpec())
                .queryParam("fromAccountId", fromAccountId)
                .queryParam("toAccountId", toAccountId)
                .queryParam("amount", amount)
                .post("/transfer");
    }

    @Step("API: Get Account Details {accountId}")
    public Response getAccount(int accountId) {
        return given()
                .spec(ApiClient.getRequestSpec())
                .pathParam("accountId", accountId)
                .get("/accounts/{accountId}");
    }
    @Step("API: Get all accounts for customer {customerId}")
    public Response getCustomerAccounts(int customerId) {
        return given()
                .spec(ApiClient.getRequestSpec())
                .pathParam("customerId", customerId)
                .get("/customers/{customerId}/accounts");
    }
}