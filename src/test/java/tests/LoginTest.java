package tests;

import config.TestData;
import config.User;
import config.UserClient;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageobjects.ForgotPasswordPage;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import pageobjects.RegisterPage;

import java.time.Duration;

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
    public void shouldLoginFromMainPageButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.login(user.getEmail(), user.getPassword());

        assertMainPageOpenedAfterLogin();
    }

    @Test
    public void shouldLoginFromPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickPersonalAccountButton();
        loginPage.login(user.getEmail(), user.getPassword());

        assertMainPageOpenedAfterLogin();
    }

    @Test
    public void shouldLoginFromRegisterForm() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.clickRegisterLink();
        registerPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());

        assertMainPageOpenedAfterLogin();
    }

    @Test
    public void shouldLoginFromForgotPasswordForm() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.clickForgotPasswordLink();
        forgotPasswordPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());

        assertMainPageOpenedAfterLogin();
    }

    private void assertMainPageOpenedAfterLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//p[text()='Конструктор']")));

        Assert.assertTrue(driver.findElement(By.xpath(".//p[text()='Конструктор']")).isDisplayed());
    }
}
