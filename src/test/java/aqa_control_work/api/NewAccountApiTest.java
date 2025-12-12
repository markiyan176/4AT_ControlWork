package aqa_control_work.api;

import aqa_control_work.api.services.AccountService;
import aqa_control_work.api.services.AuthService;
import aqa_control_work.data.LoginData;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NewAccountApiTest {

    private final AuthService authService = new AuthService();
    private final AccountService accountService = new AccountService();

    @Test
    public void createAccountScenario() {
        LoginData user = new LoginData("john", "demo");
        Response loginResponse = authService.login(user);
        int customerId = loginResponse.jsonPath().getInt("id");

        Response createResponse = accountService.createAccount(customerId, 12345);

        Assert.assertEquals(createResponse.getStatusCode(), 200);

        int newAccountId = createResponse.jsonPath().getInt("id");
        Assert.assertTrue(newAccountId > 0, "Account ID should be generated");
    }
}