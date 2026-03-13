package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class MainPage {

    private final WebDriver driver;

    private final By loginAccountButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath(".//p[text()='Конструктор']");
    private final By bunsTab = By.xpath(".//span[text()='Булки']/parent::*");
    private final By saucesTab = By.xpath(".//span[text()='Соусы']/parent::*");
    private final By fillingsTab = By.xpath(".//span[text()='Начинки']/parent::*");
    private final By stellarBurgersLogo = By.xpath(".//div[contains(@class,'AppHeader_header__logo')]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Войти в аккаунт на главной странице")
    public void clickLoginAccountButton() {
        driver.findElement(loginAccountButton).click();
    }

    @Step("Нажать Личный Кабинет")
    public void clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Нажать Конструктор")
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }

    @Step("Нажать на логотип Stellar Burgers")
    public void clickStellarBurgersLogo() {
        driver.findElement(stellarBurgersLogo).click();
    }

    @Step("Нажать на Булки")
    public void clickBunsTab() {
        clickByJs(bunsTab);
    }

    @Step("Нажать Соусы")
    public void clickSaucesTab() {
        clickByJs(saucesTab);
    }

    @Step("Нажать Начинки")
    public void clickFillingsTab() {
        clickByJs(fillingsTab);
    }

    @Step("Кликнуть по элементу через JavaScript")
    public void clickByJs(By locator) {
        scrollToElement(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                driver.findElement(locator)
        );
    }

    @Step("Прокрутить страницу к элементу")
    public void scrollToElement(By locator) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                driver.findElement(locator)
        );
    }

    public By getBunsTab() {
        return bunsTab;
    }

    public By getSaucesTab() {
        return saucesTab;
    }

    public By getFillingsTab() {
        return fillingsTab;
    }
}
