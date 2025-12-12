package aqa_control_work.api.services;

import aqa_control_work.api.core.ApiClient;
import aqa_control_work.data.LoginData;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthService {

    @Step("API: Login user {data.username}")
    public Response login(LoginData data) {
        return given()
                .spec(ApiClient.getRequestSpec())
                .pathParam("username", data.getUsername())
                .pathParam("password", data.getPassword())
                .get("/login/{username}/{password}");
    }
}