package Page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class MainPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//div[@id='pay-section']//div[@class='pay__wrapper']/h2")
    private WebElement blockTitle;

    @FindBy(xpath = "//a[contains(text(), 'Подробнее о сервисе')]")
    private WebElement moreInfoLink;

    @FindBy(xpath = "//div[@id='pay-section']")
    private WebElement paySection;

    @FindBy(id = "connection-phone")
    private WebElement phoneInput;

    @FindBy(id = "connection-sum")
    private WebElement sumInput;

    @FindBy(id = "connection-email")
    private WebElement emileInput;

    @FindBy(id = "score-instalment")
    private WebElement instalmentInput;

    @FindBy(xpath = "//button[contains(text(), 'Продолжить')]")
    private WebElement continueButton;

    @FindBy(xpath = "//div[@class='pay__partners']//img")
    private List<WebElement> partnerLogos;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 5);
        PageFactory.initElements(driver, this);
    }

    @Step("Открыть вкладку: {tabName}")
    public void openTab(String tabName) {
        String xpath = "//button[contains(@class, 'select__header')]";
        WebElement header = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        header.click();

        String itemXpath = "//li[contains(@class, 'select__item') and .//p[text()='" + tabName + "']]";
        WebElement item = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(itemXpath)));
        item.click();
    }

    @Step("Получить количество логотипов партнёров")
    public int getPartnerLogoCount() {
        return partnerLogos.size();
    }

    @Step("Проверить, что все логотипы имеют формат SVG")
    public boolean areAllLogosSvg() {
        return partnerLogos.stream()
                .map(logo -> logo.getAttribute("src"))
                .allMatch(src -> src != null && src.endsWith(".svg"));
    }

    @Step("Нажать ссылку 'Подробнее о сервисе'")
    public void clickMoreInfoLink() {
        moreInfoLink.click();
    }

    @Step("Проверить placeholder поля 'Номер телефона': ожидается '{str}'")
    public boolean checkPhone(String str) {
        return phoneInput.getAttribute("placeholder").equals(str);
    }

    @Step("Проверить placeholder поля 'Сумма': ожидается '{str}'")
    public boolean checkSum(String str) {
        return sumInput.getAttribute("placeholder").equals(str);
    }

    @Step("Проверить placeholder поля 'E-mail': ожидается '{str}'")
    public boolean checkEmail(String str) {
        return emileInput.getAttribute("placeholder").equals(str);
    }

    @Step("Проверить placeholder поля 'Номер счета на 44': ожидается '{str}'")
    public boolean checkInstalment(String str) {
        return instalmentInput.getAttribute("placeholder").equals(str);
    }

    @Step("Заполнить номер телефона '{phone}' и сумму '{sum}'")
    public void fillPhoneAndSum(String phone, String sum) {
        phoneInput.clear();
        phoneInput.sendKeys(phone);
        sumInput.clear();
        sumInput.sendKeys(sum);
    }

    @Step("Проверить, что заголовок блока отображается")
    public boolean isTitleDisplayed() {
        return blockTitle.isDisplayed();
    }

    @Step("Получить текст заголовка блока")
    public String getTitleText() {
        return blockTitle.getText();
    }

    @Step("Дождаться появления секции оплаты")
    public void waitPaySection() {
        wait.until(ExpectedConditions.elementToBeClickable(paySection));
    }

    @Step("Заполнить только номер телефона: {phone}")
    public void fillPhoneOnly(String phone) {
        phoneInput.clear();
        phoneInput.sendKeys(phone);
    }

    @Step("Нажать кнопку 'Продолжить'")
    public void clickContinueButton() {
        continueButton.click();
    }

    @Step("Проверить, что поле 'Сумма' является обязательным")
    public boolean isSumFieldRequired() {
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].required;", sumInput
        );
    }
}