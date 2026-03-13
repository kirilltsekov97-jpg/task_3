package tests;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageobjects.MainPage;

import java.time.Duration;

public class ConstructorSectionTest extends BaseTest {

    @Test
    public void shouldOpenBunsSection() {
        MainPage mainPage = new MainPage(driver);

        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.attributeContains(mainPage.getBunsTab(), "class", "tab_tab_type_current"));

        Assert.assertTrue(driver.findElement(mainPage.getBunsTab())
                .getAttribute("class")
                .contains("tab_tab_type_current"));
    }

    @Test
    public void shouldOpenSaucesSection() {
        MainPage mainPage = new MainPage(driver);

        mainPage.clickBunsTab();
        mainPage.clickSaucesTab();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.attributeContains(mainPage.getSaucesTab(), "class", "tab_tab_type_current"));

        Assert.assertTrue(driver.findElement(mainPage.getSaucesTab())
                .getAttribute("class")
                .contains("tab_tab_type_current"));
    }

    @Test
    public void shouldOpenFillingsSection() {
        MainPage mainPage = new MainPage(driver);

        mainPage.clickSaucesTab();
        mainPage.clickFillingsTab();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.attributeContains(mainPage.getFillingsTab(), "class", "tab_tab_type_current"));

        Assert.assertTrue(driver.findElement(mainPage.getFillingsTab())
                .getAttribute("class")
                .contains("tab_tab_type_current"));
    }
}
