package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.JavascriptExecutor;

public class VerificationPreferencesPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By businessRegNumberInput = By.name("business_registration_number");
    private By preferredCountriesDropdown = By.xpath("//*[contains(text(),'Select Your Preferred Countries')]");
    private By certificationDetailsInput = By.name("certification_details");

    private By universitiesCheckbox = checkboxByLabel("Universities");
    private By collegesCheckbox = checkboxByLabel("Colleges");
    private By vocationalSchoolCheckbox = checkboxByLabel("Vocational School");
    private By otherCheckbox = checkboxByLabel("Other");

    private By fileInputs = By.xpath("//input[@type='file']");

    private By submitBtn = By.xpath("//button[contains(., 'Submit')]");

    public VerificationPreferencesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillBusinessDetails(String regNumber, String certificationDetails) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(businessRegNumberInput)).sendKeys(regNumber);
        driver.findElement(certificationDetailsInput).sendKeys(certificationDetails);
    }

    public void selectPreferredCountry(String country) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(preferredCountriesDropdown));
        dropdown.click();

        By optionLocator = By.xpath("//*[text()='" + country + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();

        // If multi-select stays open, close it by clicking elsewhere
        driver.findElement(By.tagName("body")).click();
    }

    public void checkUniversities() { toggleCheckbox(universitiesCheckbox); }
    public void checkColleges() { toggleCheckbox(collegesCheckbox); }
    public void checkVocationalSchool() { toggleCheckbox(vocationalSchoolCheckbox); }
    public void checkOther() { toggleCheckbox(otherCheckbox); }

    public void uploadDocument(String filePath) {
        List<WebElement> inputs = driver.findElements(fileInputs);
        if (!inputs.isEmpty()) {
            inputs.get(0).sendKeys(filePath);
        }
    }

    public void clickSubmit () {
        driver.findElement(submitBtn).click();
    }

    private static By checkboxByLabel(String labelText) {
        return By.xpath(
                "//*[normalize-space(text())='" + labelText + "']" +
                        "/preceding-sibling::button[@role='checkbox'][1] | " +
                        "//*[normalize-space(text())='" + labelText + "']" +
                        "/following-sibling::button[@role='checkbox'][1] | " +
                        "//*[normalize-space(text())='" + labelText + "']" +
                        "/parent::*//button[@role='checkbox']"
        );
    }

    private void toggleCheckbox(By locator) {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", checkbox);
        try {
            checkbox.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
        }
    }
}