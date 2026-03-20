package config;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

public class UserClient {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String LOGIN_PATH = "/api/auth/login";
    private static final String USER_PATH = "/api/auth/user";

    public UserClient() {
        RestAssured.baseURI = BASE_URL;
    }

    @Step("Создать пользователя")
    public Response createUser(User user) {
        return given()
                .contentType(JSON)
                .body(user)
                .post(REGISTER_PATH);
    }

    @Step("Логин пользователя")
    public Response loginUser(User user) {
        return given()
                .contentType(JSON)
                .body(user)
                .post(LOGIN_PATH);
    }

    @Step("Удалить пользователя")
    public Response deleteUser(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .delete(USER_PATH);
    }
}
