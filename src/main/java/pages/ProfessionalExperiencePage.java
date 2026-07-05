package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProfessionalExperiencePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By experienceDropdown = By.xpath(
            "//button[@role='combobox'][.//span[contains(text(),'Select Your Experience Level')]]"
    );
    private By listbox = By.cssSelector("[role='listbox']");
    private By studentsRecruitedInput = By.name("number_of_students_recruited_annually");
    private By focusAreaInput = By.name("focus_area");
    private By successMetricsInput = By.name("success_metrics");

    private By careerCounselingCheckbox = checkboxByLabel("Career Counseling");
    private By admissionApplicationsCheckbox = checkboxByLabel("Admission Applications");
    private By visaProcessingCheckbox = checkboxByLabel("Visa Processing");
    private By testPreparationCheckbox = checkboxByLabel("Test Prepration");

    private By nextBtn = By.xpath("//button[contains(., 'Next')]");

    public ProfessionalExperiencePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillExperience(String experienceLevel, String studentsRecruited,
                               String focusArea, String successMetrics) {
        selectExperienceLevel(experienceLevel);

        typeInto(studentsRecruitedInput, studentsRecruited);
        typeInto(focusAreaInput, focusArea);
        typeInto(successMetricsInput, successMetrics);
    }

    public void checkCareerCounseling() { toggleCheckbox(careerCounselingCheckbox); }
    public void checkAdmissionApplications() { toggleCheckbox(admissionApplicationsCheckbox); }
    public void checkVisaProcessing() { toggleCheckbox(visaProcessingCheckbox); }
    public void checkTestPreparation() { toggleCheckbox(testPreparationCheckbox); }

    public void clickNext() {
        driver.findElement(nextBtn).click();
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

    private void typeInto(By locator, String value) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        wait.until(ExpectedConditions.elementToBeClickable(field));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", field);
        try {
            field.clear();
            field.sendKeys(value);
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value = arguments[1];" +
                            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                    field, value
            );
        }
    }

    private void selectExperienceLevel(String level) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(experienceDropdown));
        try {
            dropdown.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(listbox));

        By optionLocator = By.xpath(
                "//*[@role='option'][normalize-space(.)='" + level + "']"
        );
        WebElement option = wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", option);

        boolean selected = false;
        try {
            option.click();
            selected = true;
        } catch (Exception ignored) { }

        if (!selected || isListboxStillOpen()) {
            ((JavascriptExecutor) driver).executeScript(
                    "const el = arguments[0];" +
                            "const rect = el.getBoundingClientRect();" +
                            "const opts = {bubbles: true, cancelable: true, clientX: rect.x + rect.width/2, clientY: rect.y + rect.height/2};" +
                            "el.dispatchEvent(new PointerEvent('pointerdown', opts));" +
                            "el.dispatchEvent(new MouseEvent('mousedown', opts));" +
                            "el.dispatchEvent(new PointerEvent('pointerup', opts));" +
                            "el.dispatchEvent(new MouseEvent('mouseup', opts));" +
                            "el.dispatchEvent(new MouseEvent('click', opts));",
                    option
            );
        }

        wait.until(ExpectedConditions.invisibilityOfElementLocated(listbox));
    }

    private boolean isListboxStillOpen() {
        try {
            return driver.findElement(listbox).isDisplayed();
        } catch (Exception e) {
            return false;
        }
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