package tests;
import io.qameta.allure.Description;
import config.TestData;
import config.User;
import config.UserClient;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;


import pageobjects.LoginPage;
import pageobjects.MainPage;
import pageobjects.ProfilePage;



public class ProfileNavigationTest extends BaseTest {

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
    @Description("Проверяем переход в личный кабинет по клику на кнопку Личный кабинет")
    public void shouldOpenPersonalAccountByClick() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);
        mainPage.clickLoginAccountButton();
        loginPage.login(user.getEmail(), user.getPassword());
        mainPage.clickPersonalAccountButton();



        Assert.assertTrue(profilePage.isProfilePageOpened());
    }

    @Test
    @Description("Проверяем переход из личного кабинета в конструктор по кнопке Конструктор")
    public void shouldOpenConstructorFromPersonalAccountByConstructorButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.login(user.getEmail(), user.getPassword());
        mainPage.clickPersonalAccountButton();
        mainPage.clickConstructorButton();


        Assert.assertTrue(mainPage.isConstructorHeaderDisplayed());
    }

    @Test
    @Description("Проверяем переход из личного кабинета в конструктор по клику на логотип Stellar Burgers")
    public void shouldOpenConstructorFromPersonalAccountByLogo() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.login(user.getEmail(), user.getPassword());
        mainPage.clickPersonalAccountButton();
        mainPage.clickStellarBurgersLogo();


        Assert.assertTrue(mainPage.isConstructorHeaderDisplayed());
    }

    @Test
    @Description("Выход из аккаунта по кнопке Выйти в личном кабинете")
    public void shouldLogoutFromPersonalAccount() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.login(user.getEmail(), user.getPassword());
        mainPage.clickPersonalAccountButton();
        profilePage.clickLogoutButton();


        Assert.assertTrue(loginPage.isLoginButtonDisplayed());
    }
}
