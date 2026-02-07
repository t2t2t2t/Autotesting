package Page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By CARD_NUMBER_LABEL = By.xpath("//input[@id='cc-number']/following-sibling::label");
    private By EXP_LABEL = By.xpath("//input[@formcontrolname='expirationDate']/following-sibling::label");
    private By CVC_LABEL = By.xpath("//input[@formcontrolname='cvc']/following-sibling::label");
    private By USER_NAME_LABEL = By.xpath("//input[@autocomplete='cc-name']/following-sibling::label");

    private static final By AMOUNT =
            By.xpath("//span[contains(@class, 'ng-star-inserted') and contains(., 'BYN')]");
    private static final By PHONE_NUMBER =
            By.xpath("//div[contains(@class, 'pay-description__text')]//span[contains(text(), 'Номер:')]");
    private static final By PAY_BUTTON =
            By.xpath("//button[contains(@type, 'submit')]/span[contains(text(),'Оплатить  ')]");

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 15);
        WebElement iframe = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//iframe[contains(@class, 'payment-widget-iframe')]")
                )
        );
        driver.switchTo().frame(iframe);
    }

    @Step("Получить текст суммы к оплате")
    public String getSumText() {
        WebElement amountEl = wait.until(ExpectedConditions.visibilityOfElementLocated(AMOUNT));
        return amountEl.getText().trim();
    }

    @Step("Получить текст с номером телефона")
    public String getPhoneText() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(PHONE_NUMBER));
        return el.getText().trim();
    }

    @Step("Получить placeholder поля 'Номер карты'")
    public String getCardNumberPlaceholder() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(CARD_NUMBER_LABEL));
        return el.getText();
    }

    @Step("Получить placeholder поля 'Срок действия'")
    public String getExpiryPlaceholder() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(EXP_LABEL));
        return el.getText();
    }

    @Step("Получить placeholder поля 'CVC'")
    public String getCvvPlaceholder() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(CVC_LABEL));
        return el.getText();
    }

    @Step("Получить placeholder поля 'Имя и фамилия на карте'")
    public String getCardholderNamePlaceholder() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(USER_NAME_LABEL));
        return el.getText();
    }

    @Step("Получить текст кнопки 'Оплатить'")
    public String getPayButtonText() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(PAY_BUTTON));
        return el.getText().trim();
    }
}