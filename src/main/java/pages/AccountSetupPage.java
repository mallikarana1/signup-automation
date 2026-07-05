package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AccountSetupPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By firstNameInput= By.name("firstName");
    private By lastNameInput= By.name("lastName");
    private By emailInput= By.name("email");
    private By phoneInput=By.name("phoneNumber");
    private By passwordInput=By.name("password");
    private By confirmPasswordInput= By.name("confirmPassword");
    private By nextBtn= By.xpath("//button[text()='Next']");

    public AccountSetupPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillAccountDetails(String firstName, String lastName, String email, String phone, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(confirmPasswordInput).sendKeys(password);
    }

    public void clickNext() {
        driver.findElement(nextBtn).click();
    }

}
