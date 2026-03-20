package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;

    private final By loginAccountButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath(".//p[text()='Конструктор']");
    private final By bunsTab = By.xpath(".//span[text()='Булки']/parent::*");
    private final By saucesTab = By.xpath(".//span[text()='Соусы']/parent::*");
    private final By fillingsTab = By.xpath(".//span[text()='Начинки']/parent::*");
    private final By stellarBurgersLogo = By.xpath(".//div[contains(@class,'AppHeader_header__logo')]");
    private final By constructorHeader = By.xpath(".//h1[contains(text(),'Соберите бургер')]");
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

    @Step("Проверить, что главная страница открыта")
    public boolean isConstructorButtonVisible() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(constructorButton));
        return driver.findElement(constructorButton).isDisplayed();
    }
    @Step("Проверить что открыта главная страница с конструктором")
    public boolean isConstructorHeaderDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(constructorHeader));
        return driver.findElement(constructorHeader).isDisplayed();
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

    @Step("Проверить, что вкладка Булки активна")
    public boolean isBunsTabActive() {
        waitForTabToBeActive(bunsTab);
        return driver.findElement(bunsTab)
                .getAttribute("class")
                .contains("tab_tab_type_current");
    }

    @Step("Проверить, что вкладка Соусы активна")
    public boolean isSaucesTabActive() {
        waitForTabToBeActive(saucesTab);
        return driver.findElement(saucesTab)
                .getAttribute("class")
                .contains("tab_tab_type_current");
    }

    @Step("Проверить, что вкладка Начинки активна")
    public boolean isFillingsTabActive() {
        waitForTabToBeActive(fillingsTab);
        return driver.findElement(fillingsTab)
                .getAttribute("class")
                .contains("tab_tab_type_current");
    }

    @Step("Дождаться активности вкладки")
    public void waitForTabToBeActive(By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.attributeContains(locator, "class", "tab_tab_type_current"));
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
}
