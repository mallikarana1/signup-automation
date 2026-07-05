package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class AgencyDetailsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By agencyNameInput =By.name("agency_name");
    private By roleInput = By.name("role_in_agency");
    private By emailInput = By.name("agency_email");
    private By websiteInput = By.xpath("//input[@placeholder='Enter Your Agency Website']");
    private By addressInput = By.name("agency_address");
    private By regionDropdown = By.xpath("//*[contains(text(),'Select Your Region of Operation')]");
    private By nextBtn = By.xpath("//button[text()='Next']");

    public AgencyDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillAgencyDetails(String agencyName, String role, String email,
                                  String website, String address, String region) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(agencyNameInput)).sendKeys(agencyName);
        driver.findElement(roleInput).sendKeys(role);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(websiteInput).sendKeys(website);
        driver.findElement(addressInput).sendKeys(address);

        selectRegion(region);
    }

    private void selectRegion(String region) {
        // Custom dropdown pattern: click to open, then click the matching option
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(regionDropdown));
        dropdown.click();

        By optionLocator = By.xpath("//*[text()='" + region + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();
    }

    public void clickNext() {
        driver.findElement(nextBtn).click();
    }
}