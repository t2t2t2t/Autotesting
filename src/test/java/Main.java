import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import study.kireeva.autotesting.MainPage;
import study.kireeva.autotesting.PaymentPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Main {

    private WebDriver driver;
    private WebDriverWait wait;

    private MainPage mainPage;
    private PaymentPage paymentPage;

    @BeforeAll
    public static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, 15);
        driver.get("https://mts.by");
        mainPage = new MainPage(driver);

        WebElement cookieModal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class, 'cookie')]//button[contains(text(), 'Принять')] | " +
                        "//button[contains(., 'Принять') and contains(@class, 'accept')]")
        ));
        cookieModal.click();
        Thread.sleep(1000);
    }

    @Test
    @DisplayName("Проверка отображения заголовка блока 'Онлайн пополнение'")
    void testBlockTitleIsDisplayed() {
        assertTrue(mainPage.isBlockTitleDisplayed());
    }

    @Test
    @DisplayName("Проверка наличия 5 SVG-логотипов партнёров")
    void testPartnerLogos() {
        assertEquals(5, mainPage.getPartnerLogoCount());
        assertTrue(mainPage.areAllLogosSvg());
    }

    @Test
    @DisplayName("Проверка работы ссылки")
    public void testLink() {

        String expectedUrl = "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";

        mainPage.clickMoreInfoLink();
        wait.until(ExpectedConditions.urlToBe(expectedUrl));

        assertEquals(expectedUrl, driver.getCurrentUrl().trim());
    }


    @Test
    @DisplayName("Заполнение номера")
    public void testInput() {

        mainPage.waitPaySection();

        mainPage.openTab("Услуги связи");
        mainPage.fillPhoneOnly("297777777");
        mainPage.clickContinueButton();

        assertTrue(mainPage.isSumFieldRequired());
    }

    @Test
    @DisplayName("Проверка placeholder'ов во всех вкладках оплаты")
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
    @DisplayName("Проверка окна оплаты'")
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

    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
