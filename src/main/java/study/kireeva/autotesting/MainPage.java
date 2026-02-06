package study.kireeva.autotesting;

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

    @FindBy(xpath = "//div[@id='pay-section']//section[@class='pay']/div[@class='pay__wrapper']/h2")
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


    public void openTab(String tabName) {
        String xpath = "//button[contains(@class, 'select__header')]";
        WebElement header = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        header.click();

        String itemXpath = "//li[contains(@class, 'select__item') and .//p[text()='" + tabName + "']]";
        WebElement item = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(itemXpath)));
        item.click();
    }

    public int getPartnerLogoCount() {
        return partnerLogos.size();
    }

    public boolean areAllLogosSvg() {
        return partnerLogos.stream()
                .map(logo -> logo.getAttribute("src"))
                .allMatch(src -> src != null && src.endsWith(".svg"));
    }

    public void clickMoreInfoLink() {
        moreInfoLink.click();
    }


    public boolean checkPhone(String str) {
        return phoneInput.getAttribute("placeholder").equals(str);
    }

    public boolean checkSum(String str) {
        return sumInput.getAttribute("placeholder").equals(str);
    }

    public boolean checkEmail(String str) {
        return emileInput.getAttribute("placeholder").equals(str);
    }

    public boolean checkInstalment(String str) {
        return instalmentInput.getAttribute("placeholder").equals(str);
    }

    public void fillPhoneAndSum(String phone, String sum) {
        phoneInput.clear();
        phoneInput.sendKeys(phone);
        sumInput.clear();
        sumInput.sendKeys(sum);
    }

    public boolean isBlockTitleDisplayed() {
        return blockTitle.isDisplayed();
    }

    public void waitPaySection() {
        wait.until(ExpectedConditions.elementToBeClickable(
                paySection
        ));
    }


    public void fillPhoneOnly(String phone) {
        phoneInput.clear();
        phoneInput.sendKeys("297777777");
    }

    public void clickContinueButton() {
        continueButton.click();
    }

    public boolean isSumFieldRequired() {
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].required;", sumInput
        );
    }

}
