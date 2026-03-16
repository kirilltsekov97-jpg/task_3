package tests;

import config.TestData;
import config.User;

import config.UserClient;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.After;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import pageobjects.RegisterPage;

public class RegisterTest extends BaseTest {

    private User user;
    private UserClient userClient;
    private String accessToken;

    @Before
    public void setUpUserClient() {
        userClient = new UserClient();
    }

    @After
    public void deleteUser() {
        if (user != null) {
            Response loginResponse = userClient.loginUser(user);
            accessToken = loginResponse.path("accessToken");

            if (accessToken != null) {
                userClient.deleteUser(accessToken);
            }
        }
    }

    @Test
    @Description("Проверяем успешная ли регистрация пользователя")
    public void shouldRegisterSuccessfully() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.clickRegisterLink();

        user = TestData.generateUser();
        registerPage.register(user.getName(), user.getEmail(), user.getPassword());

        Assert.assertTrue(registerPage.isLoginButtonVisible());
    }

    @Test
    @Description("Проверяем ошибку для некорректного пароля при регистрации")
    public void shouldShowErrorForIncorrectPassword() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.clickRegisterLink();

        user = TestData.generateUser();
        registerPage.register(user.getName(), user.getEmail(), TestData.generateShortPassword());

        Assert.assertTrue(registerPage.isIncorrectPasswordTextVisible());
    }
}
