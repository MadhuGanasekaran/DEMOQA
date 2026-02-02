package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class PracticeFormPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Attribute-based
    private By firstName = By.xpath("//input[@id='firstName' and @type='text']");
    private By lastName  = By.xpath("//input[@id='lastName' and @type='text']");
    private By email     = By.xpath("//input[@id='userEmail' and @type='text']");
    private By mobile    = By.xpath("//input[@id='userNumber' and @type='text']");

    // Text-based
    public By gender(String value) {
        return By.xpath("//label[normalize-space()='" + value + "']");
    }

    // Submit
    private By submitBtn = By.xpath("//button[@id='submit' and normalize-space()='Submit']");

    // Success modal
    private By successTitle = By.xpath("//div[contains(@class,'modal-header')]//div[@id='example-modal-sizes-title-lg']");

    public void enterFirstName(String value) {
        driver.findElement(firstName).sendKeys(value);
    }

    public void enterLastName(String value) {
        driver.findElement(lastName).sendKeys(value);
    }

    public void enterEmail(String value) {
    	driver.findElement(email).sendKeys(value);
       // WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(email));
        //emailField.clear();
        //emailField.sendKeys(value);
    }

    //public void selectGender(String gender) {
    //    driver.findElement(gender(gender)).click();
    //}

    public void selectGender(String genderValue) {
        By genderLocator = gender(genderValue);

        WebElement genderElement = wait.until(ExpectedConditions.elementToBeClickable(genderLocator));

        // Scroll to avoid footer ad overlay
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", genderElement);
        try {
            genderElement.click();
        } catch (ElementClickInterceptedException e) {
            // Fallback if ad iframe blocks click
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", genderElement
            );
        }
    }

    
    
    
    public void enterMobile(String value) {
        driver.findElement(mobile).sendKeys(value);
    }

   // public void submit() {
   //     driver.findElement(submitBtn).click();
   // }

    public void submit() {
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));

        // Scroll to avoid footer ad overlay
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", submitButton);

        try {
            submitButton.click();
        } catch (ElementClickInterceptedException e) {
            // Fallback: JS click when ad iframe blocks
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", submitButton);
        }
    }
    
        public String getSuccessTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successTitle)).getText();
    }
}
