package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CompanyInfoPage extends BasePage {
    private By companyNameField = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    private By saveButton = By.xpath("//button[normalize-space()='Save']");
    private By edit_toggle_button = By.xpath("//span[@class='oxd-switch-input oxd-switch-input--active --label-left']");
    public CompanyInfoPage(WebDriver driver) {
        super(driver);
    }

    public void modifyCompanyName(String newCompanyName) throws InterruptedException {
        driver.navigate().refresh();
        if(driver.findElement(edit_toggle_button).isEnabled() && driver.findElement(edit_toggle_button).isDisplayed() ){
            driver.findElement(edit_toggle_button).click();

        }
        WebElement companyField = driver.findElement(companyNameField);
        companyField.click();
        companyField.sendKeys(Keys.CONTROL + "a"); // Select all text
        companyField.sendKeys(Keys.DELETE); // Delete selected text
        companyField.sendKeys(newCompanyName);
        driver.findElement(saveButton).click();
        Thread.sleep(4000);
    }


    public String getCompanyName() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(companyNameField));

        // Try getAttribute("value") first, fallback to getText()
        WebElement companyField = driver.findElement(companyNameField);
        String company = companyField.getAttribute("value"); // Works for input fields

        if (company == null || company.isEmpty()) {
            company = companyField.getText(); // Works for div/span elements
        }

        System.out.println("Retrieved Company Name: " + company);
        return company;
    }
}
