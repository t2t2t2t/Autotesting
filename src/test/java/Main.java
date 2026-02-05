import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

public class Main {

    private WebDriver driver;
    private WebDriverWait wait;

    static Logger LOGGER;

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

        WebElement cookieModal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class, 'cookie')]//button[contains(text(), 'Принять')] | " +
                        "//button[contains(., 'Принять') and contains(@class, 'accept')]")
        ));
        cookieModal.click();
        Thread.sleep(1000);

    }

    @Test
    public void testName() {
        WebElement blockTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@id='pay-section']//section[@class='pay']/div[@class='pay__wrapper']/h2")
        ));
        assertTrue(blockTitle.isDisplayed());
    }

    @Test
    public void testLogo() {

        WebElement partnersContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@id='pay-section']//section[@class='pay']/div[@class='pay__wrapper']/div[@class='pay__partners']/ul")
        ));

        List<WebElement> logos = partnersContainer.findElements(By.tagName("img"));
        assertEquals(5, logos.size());

        for (WebElement logo : logos) {
            assertTrue(logo.getAttribute("src").toString().endsWith(".svg"));
        }
    }

    @Test
    public void testLink() {

        WebElement moreInfoLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(text(), 'Подробнее о сервисе')]")
        ));

        String expectedUrl = "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";

        moreInfoLink.click();
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        assertEquals(expectedUrl, driver.getCurrentUrl());
    }


    @Test
    public void testInput() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='pay-section']")
        ));

        WebElement phoneInput = driver.findElement(By.xpath("//input[@id='connection-phone']"));
        phoneInput.clear();
        phoneInput.sendKeys("297777777");


        WebElement continueButton = driver.findElement(By.xpath("//button[contains(text(), 'Продолжить')]"));
        continueButton.click();

        WebElement sumInput = driver.findElement(By.id("connection-sum"));

        Boolean isRequired = (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].required;", sumInput
        );

        Boolean hasValueMissing = (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validity.valueMissing;", sumInput
        );

        Boolean isValid = (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].checkValidity();", sumInput
        );

        assertTrue(isRequired);
        assertTrue(hasValueMissing);
        assertFalse(isValid);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
