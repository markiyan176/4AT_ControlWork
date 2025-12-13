package aqa_control_work.api.services;

import aqa_control_work.api.core.ApiClient;
import aqa_control_work.data.LoginData;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.restassured.RestAssured.given;

public class AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    @Step("API: Login user {data.username}")
    public Response login(LoginData data) {
        logger.info("Attempting login for user: {}", data.getUsername());
        return given()
                .spec(ApiClient.getRequestSpec())
                .pathParam("username", data.getUsername())
                .pathParam("password", data.getPassword())
                .get("/login/{username}/{password}");
    }
}