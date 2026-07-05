package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class EmailVerificationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By otpInput = By.cssSelector("input[data-input-otp='true']");
    private By verifyBtn = By.xpath("//button[text()='Verify Code']");

    public EmailVerificationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void enterOtp(String otp) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(otpInput));
        input.sendKeys(otp); // types all 6 digits into the single hidden input
    }

    public void clickVerify() {
        driver.findElement(verifyBtn).click();
    }
}