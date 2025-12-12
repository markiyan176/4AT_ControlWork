package aqa_control_work.api;

import aqa_control_work.api.services.AccountService;
import aqa_control_work.api.services.AuthService;
import aqa_control_work.data.LoginData;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class TransferApiTest {

    private final AuthService authService = new AuthService();
    private final AccountService accountService = new AccountService();

    @Test
    public void transferMoneyScenario() {
        LoginData user = new LoginData("john", "demo");
        Response loginResponse = authService.login(user);
        int customerId = loginResponse.jsonPath().getInt("id");

        Response accountsResponse = accountService.getCustomerAccounts(customerId);

        List<Integer> accountIds = accountsResponse.jsonPath().getList("id");

        if (accountIds.size() < 2) {
            accountService.createAccount(customerId, accountIds.get(0));
            accountsResponse = accountService.getCustomerAccounts(customerId);
            accountIds = accountsResponse.jsonPath().getList("id");
        }

        int fromAccount = accountIds.get(0);
        int toAccount = accountIds.get(1);
        double amount = 100.00;


        double balanceBefore = accountService.getAccount(fromAccount).jsonPath().getDouble("balance");

        Response transferResponse = accountService.transfer(fromAccount, toAccount, amount);

        Assert.assertEquals(transferResponse.getStatusCode(), 200);
        Assert.assertTrue(transferResponse.body().asString().contains("Successfully transferred"));

        double balanceAfter = accountService.getAccount(fromAccount).jsonPath().getDouble("balance");
        Assert.assertEquals(balanceAfter, balanceBefore - amount, 0.01);
    }
}