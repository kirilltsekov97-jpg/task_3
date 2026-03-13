package tests;

import config.TestData;
import config.User;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import pageobjects.RegisterPage;

import java.time.Duration;

public class RegisterTest extends BaseTest {

    @Test
    public void shouldRegisterSuccessfully() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.clickRegisterLink();

        User user = TestData.generateUser();
        registerPage.register(user.getName(), user.getEmail(), user.getPassword());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//button[text()='Войти']")));

        Assert.assertTrue(driver.findElement(By.xpath(".//button[text()='Войти']")).isDisplayed());
    }

    @Test
    public void shouldShowErrorForIncorrectPassword() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.clickLoginAccountButton();
        loginPage.clickRegisterLink();

        User user = TestData.generateUser();
        registerPage.register(user.getName(), user.getEmail(), TestData.generateShortPassword());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerPage.getIncorrectPasswordText()));

        Assert.assertTrue(driver.findElement(registerPage.getIncorrectPasswordText()).isDisplayed());
    }
}
