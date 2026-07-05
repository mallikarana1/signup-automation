package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import net.datafaker.Faker;
import org.testng.annotations.*;
import pages.*;
import utils.EmailOtpReader;
import java.time.Duration;

public class SignupFlowTest {
    WebDriver driver;
    Faker faker = new Faker();
    WebDriverWait wait;

    String testEmail = System.getenv("TEST_EMAIL");
    String appPassword = System.getenv("TEST_EMAIL_APP_PASSWORD");

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void testFullSignupFlow () throws Exception{
        driver.get("https://authorized-partner.vercel.app/register");
        System.out.println(driver.getTitle());

        driver.findElement(By.id("remember")).click();
        System.out.println("Button clicked successfully!");

        driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).click();
        System.out.println("Button clicked successfully!");

        String testEmail = "testcases2005+" + System.currentTimeMillis() + "@gmail.com";

        AccountSetupPage accountSetup = new AccountSetupPage(driver);
        accountSetup.fillAccountDetails(
                faker.name().firstName(),
                faker.name().lastName(),
                testEmail,
                faker.phoneNumber().subscriberNumber(8),
                "Test@1234"
        );
        accountSetup.clickNext();

        wait.until(ExpectedConditions.urlContains("step=setup"));
        System.out.println("Reached verification step, URL: " + driver.getCurrentUrl());

        // Fetch OTP from real inbox
        EmailOtpReader otpReader = new EmailOtpReader("testcases2005@gmail.com", appPassword);
        String otp = otpReader.getLatestOtp();
        System.out.println("Fetched OTP: " + otp);

        EmailVerificationPage verificationPage = new EmailVerificationPage(driver);
        verificationPage.enterOtp(otp);
        verificationPage.clickVerify();

        wait.until(ExpectedConditions.urlContains("step=details"));
        System.out.println("URL after verification: " + driver.getCurrentUrl());

        Assert.assertTrue(driver.getCurrentUrl().contains("step=details"),
                "Did not proceed past email verification. Actual URL: " + driver.getCurrentUrl());

        AgencyDetailsPage agencyDetails = new AgencyDetailsPage(driver);
        agencyDetails.fillAgencyDetails(
                faker.company().name(),
                "Manager",
                testEmail,
                "www." +faker.internet().domainName(),
                faker.address().fullAddress(),
                "Nepal"
        );
        agencyDetails.clickNext();

        wait.until(ExpectedConditions.urlContains("step=professional-experience"));
        System.out.println("Reached Professional Experience step: " + driver.getCurrentUrl());

        ProfessionalExperiencePage experiencePage = new ProfessionalExperiencePage(driver);
        experiencePage.fillExperience(
                "2 years",
                String.valueOf(faker.number().numberBetween(10, 500)),
                "Undergraduate admissions to Canada",
                "85"
        );
        experiencePage.checkCareerCounseling();
        experiencePage.checkVisaProcessing();
        experiencePage.clickNext();

        wait.until(ExpectedConditions.urlContains("step=verification"));
        System.out.println("Reached Verification step: " + driver.getCurrentUrl());

        VerificationPreferencesPage verificationPrefs = new VerificationPreferencesPage(driver);
        verificationPrefs.fillBusinessDetails(
                faker.number().digits(10),
                "ICEF Certified Education Agent"
        );
        verificationPrefs.selectPreferredCountry("Canada");
        verificationPrefs.checkUniversities();
        verificationPrefs.uploadDocument("C:\\Users\\Acer\\Desktop\\Test_Certificate\\image1.jpeg");
        verificationPrefs.clickSubmit();

        wait.until(ExpectedConditions.urlContains("profile"));
        System.out.println("Signup completed! Final URL: " + driver.getCurrentUrl());
    }

    @AfterMethod
    public void tearDown() {
//        driver.quit();
    }
}