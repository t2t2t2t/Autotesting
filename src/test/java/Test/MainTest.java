package Test;

import Hook.Hook;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import Page.MainPage;
import Page.PaymentPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@Epic("Онлайн-оплата на сайте МТС")
@Feature("UI-тесты формы пополнения")
public class MainTest extends Hook {


    private PaymentPage paymentPage;
    private MainPage mainPage;


    @BeforeEach
    void initPages() {
        mainPage = new MainPage(driver);
    }

    @Test
    @DisplayName("Проверка отображения заголовка блока 'Онлайн пополнение'")
    @Story("Отображение элементов интерфейса")
    @Description("Проверяем, что заголовок 'Онлайн пополнение без комиссии' отображается корректно")
    void testBlockTitleIsDisplayed() {
        assertTrue(mainPage.isTitleDisplayed());
        assertEquals("Онлайн пополнение\n" + "без комиссии", mainPage.getTitleText());
    }

    @Test
    @DisplayName("Проверка наличия 5 SVG-логотипов партнёров")
    @Story("Отображение элементов интерфейса")
    @Description("Проверяем количество и формат логотипов партнёров")
    void testPartnerLogos() {
        assertEquals(5, mainPage.getPartnerLogoCount());
        assertTrue(mainPage.areAllLogosSvg());
    }

    @Test
    @DisplayName("Проверка работы ссылки")
    @Story("Навигация")
    @Description("Клик по ссылке 'Подробнее' должен перенаправлять на страницу условий оплаты")
    public void testLink() {

        String expectedUrl = "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";

        mainPage.clickMoreInfoLink();
        wait.until(ExpectedConditions.urlToBe(expectedUrl));

        WebElement pageTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h3[contains(text(), '\n" +
                                "\t\tОплата банковской картой\n" +
                                "\t')]")
                )
        );

        assertTrue(pageTitle.isDisplayed());

        assertEquals(expectedUrl, driver.getCurrentUrl().trim());

        driver.switchTo().defaultContent();
    }


    @Test
    @DisplayName("Заполнение номера без суммы")
    @Story("Валидация формы")
    @Description("Если указать только номер телефона и нажать 'Продолжить', поле суммы должно быть обязательным")

    public void testInput() {

        mainPage.waitPaySection();

        mainPage.openTab("Услуги связи");
        mainPage.fillPhoneOnly("297777777");
        mainPage.clickContinueButton();

        assertTrue(mainPage.isSumFieldRequired());
    }

    @Test
    @DisplayName("Проверка placeholder'ов во всех вкладках оплаты")
    @Story("Интерфейс формы оплаты")
    @Description("Placeholder'ы должны соответствовать ожидаемым значениям в каждой вкладке")
    void testPlaceholdersInAllTabs() {
        mainPage.openTab("Услуги связи");
        assertTrue(mainPage.checkPhone("Номер телефона"));
        assertTrue(mainPage.checkSum("Сумма"));
        assertTrue(mainPage.checkEmail("E-mail для отправки чека"));

        mainPage.openTab("Домашний интернет");
        assertTrue(mainPage.checkPhone("Номер телефона"));
        assertTrue(mainPage.checkSum("Сумма"));
        assertTrue(mainPage.checkEmail("E-mail для отправки чека"));

        mainPage.openTab("Рассрочка");
        assertTrue(mainPage.checkInstalment("Номер счета на 44"));
        assertTrue(mainPage.checkSum("Сумма"));
        assertTrue(mainPage.checkEmail("E-mail для отправки чека"));


        mainPage.openTab("Задолженность");
        assertTrue(mainPage.checkInstalment("Номер счета на 44"));
        assertTrue(mainPage.checkSum("Сумма"));
        assertTrue(mainPage.checkEmail("E-mail для отправки чека"));
    }


    @Test
    @DisplayName("Проверка окна оплаты")
    @Story("Форма оплаты")
    @Description("После ввода данных должна открыться модалка с корректными данными и плейсхолдерами")
    void testMobilePaymentModal() {
        mainPage.openTab("Услуги связи");

        mainPage.fillPhoneAndSum("297777777", "10");

        mainPage.clickContinueButton();

        paymentPage=new PaymentPage(driver);

        assertEquals("10.00 BYN", paymentPage.getSumText());

        assertTrue(paymentPage.getPhoneText().contains("375297777777"),
                "Номер телефона должен содержать 375297777777, но был: " + paymentPage.getPhoneText());

        assertEquals("Номер карты", paymentPage.getCardNumberPlaceholder());
        assertEquals("Срок действия", paymentPage.getExpiryPlaceholder());
        assertEquals("CVC", paymentPage.getCvvPlaceholder());
        assertEquals("Имя и фамилия на карте", paymentPage.getCardholderNamePlaceholder());

        assertTrue(paymentPage.getPayButtonText().contains("10.00 BYN"),
                "Кнопка должна содержать сумму: " + paymentPage.getPayButtonText());
        driver.switchTo().defaultContent();

    }



}
