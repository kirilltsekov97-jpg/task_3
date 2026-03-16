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
import pageobjects.ForgotPasswordPage;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import pageobjects.RegisterPage;

public class LoginTest extends BaseTest {

    private User user;
    private UserClient userClient;
    private String accessToken;

    @Before
    public void createUser() {
        userClient = new UserClient();
        user = TestData.generateUser();

        Response response = userClient.createUser(user);
        accessToken = response.path("accessToken");
    }

    @After
    public void deleteUser() {
        if (accessToken != null) {
            userClient.deleteUser(accessToken);
        }
    }

    @Test
    @Description("Проверяем вход по кнопке Войти в аккаунт на главной странице")
    public void shouldLoginFromMainPageButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.login(user.getEmail(), user.getPassword());

        assertMainPageOpenedAfterLogin(mainPage);
    }

    @Test
    @Description("Проверяем вход через кнопку Личный кабинет")
    public void shouldLoginFromPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickPersonalAccountButton();
        loginPage.login(user.getEmail(), user.getPassword());

        assertMainPageOpenedAfterLogin(mainPage);
    }

    @Test
    @Description("Проверяем вход через форму регистрации")
    public void shouldLoginFromRegisterForm() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.clickRegisterLink();
        registerPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());

        assertMainPageOpenedAfterLogin(mainPage);
    }

    @Test
    @Description("Проверяем входа через форму восстановления пароля")
    public void shouldLoginFromForgotPasswordForm() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.clickForgotPasswordLink();
        forgotPasswordPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());

        assertMainPageOpenedAfterLogin(mainPage);
    }

    private void assertMainPageOpenedAfterLogin(MainPage mainPage) {
        Assert.assertTrue(mainPage.isConstructorButtonVisible());
    }
}
