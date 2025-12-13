package aqa_control_work.api;

import aqa_control_work.api.services.AuthService;
import aqa_control_work.data.LoginData;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginApiTest {

    private final AuthService authService = new AuthService();

    @Test
    public void validLoginTest() {
        LoginData invalidData = new LoginData("invalid", "invalid");
        Response response = authService.login(invalidData);
        Assert.assertEquals(response.getStatusCode(), 400);

        LoginData validData = new LoginData("john", "demo");
        response = authService.login(validData);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("id"));
    }
}