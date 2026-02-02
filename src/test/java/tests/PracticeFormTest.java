package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.PracticeFormPage;
import utils.TestBase;
import data.UsersDataProvider;

public class PracticeFormTest extends TestBase {

    @Test
    public void positiveFormSubmission() {
        PracticeFormPage page = new PracticeFormPage(driver);

        page.enterFirstName("Madhu");
        page.enterLastName("G");
        page.enterEmail("madhu@test.com");
        page.selectGender("Male");
        page.enterMobile("9876543210");
        page.submit();

        Assert.assertEquals(page.getSuccessTitle(),
                "Thanks for submitting the form",
                "Form submission success modal not displayed");
    }

    @Test
    public void negativeMissingMobile() {
        PracticeFormPage page = new PracticeFormPage(driver);

        page.enterFirstName("Madhu");
        page.enterLastName("G");
        page.enterEmail("madhu@test.com");
        page.selectGender("Male");
        page.submit();

        Assert.assertTrue(driver.getPageSource().contains("userNumber"),
                "Validation for missing mobile number not triggered");
    }

    @Test(dataProvider = "genderData", dataProviderClass = UsersDataProvider.class)
    public void dataDrivenGenderTest(String gender) {
        PracticeFormPage page = new PracticeFormPage(driver);

        page.enterFirstName("Test");
        page.enterLastName("User");
        page.enterEmail("test@test.com");
        page.selectGender(gender);
        page.enterMobile("9999999999");
        page.submit();

        Assert.assertTrue(page.getSuccessTitle().contains("Thanks"),
                "Submission failed for gender: " + gender);
    }
}
