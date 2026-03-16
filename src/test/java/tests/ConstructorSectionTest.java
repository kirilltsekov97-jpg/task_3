package tests;

import io.qameta.allure.Description;
import org.junit.Assert;
import org.junit.Test;
import pageobjects.MainPage;

public class ConstructorSectionTest extends BaseTest {

    @Test
    @Description("Проверяем переход в раздел Булки")
    public void shouldOpenBunsSection() {
        MainPage mainPage = new MainPage(driver);

        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        Assert.assertTrue(mainPage.isBunsTabActive());
    }

    @Test
    @Description("Проверяем переход в раздел Соусы")
    public void shouldOpenSaucesSection() {
        MainPage mainPage = new MainPage(driver);

        mainPage.clickBunsTab();
        mainPage.clickSaucesTab();

        Assert.assertTrue(mainPage.isSaucesTabActive());
    }

    @Test
    @Description("Проверяем переход в раздел Начинки")
    public void shouldOpenFillingsSection() {
        MainPage mainPage = new MainPage(driver);

        mainPage.clickSaucesTab();
        mainPage.clickFillingsTab();

        Assert.assertTrue(mainPage.isFillingsTabActive());
    }
}
