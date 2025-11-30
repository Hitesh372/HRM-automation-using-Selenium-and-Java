package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AdminPage extends BasePage {
    private By adminMenu = By.xpath("//span[normalize-space()='Admin']");
    private By nationality_tab = By.xpath("//a[normalize-space()='Nationalities']");
    private By nationality_add_button = By.xpath("//button[normalize-space()='Add']");
    private By nationality_name_field = By.xpath("//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']");
    private By nationality_save_button = By.xpath("//button[normalize-space()='Save']");
    private By added_nationality = By.xpath("//div[contains(text(),'000aanista')]");
    private By updated_nationality = By.xpath("//div[contains(text(),'000000000000')]");
    private By delete_nationality_button = By.xpath("(//i[@class='oxd-icon bi-trash'])[1]");
    private By update_nationality_button = By.xpath("(//i[@class='oxd-icon bi-pencil-fill'])[1]");
    private By confirm_delete_nationality_button = By.xpath("//button[normalize-space()='Yes, Delete']");
    private By companyInfoMenu = By.xpath("//span[normalize-space()='Organization']");
    private By generalInfo = By.xpath("//a[normalize-space()='General Information']");
    private By jobMenu = By.xpath("//span[@class='oxd-topbar-body-nav-tab-item' and text()='Job ']");
    private By job_title_tab = By.xpath("//a[@class='oxd-topbar-body-nav-tab-link' and text()='Job Titles']");


    public AdminPage(WebDriver driver) {
        super(driver);
    }
    public void navigateToNationality() {
        driver.findElement(nationality_tab).click();
    }
    public void navigateToAdmin() {
        driver.findElement(adminMenu).click();
    }
    public void add_nationality(String nationality) {
        driver.findElement(nationality_add_button).click();
        driver.findElement(nationality_name_field).sendKeys(nationality);
        driver.findElement(nationality_save_button).click();
    }
    public boolean check_nationality_added() {
        return driver.findElement(added_nationality).isDisplayed();
    }
    public void update_nationality(String updatedNationality) throws InterruptedException {
        driver.findElement(update_nationality_button).click();
        driver.findElement(nationality_name_field).clear();
        WebElement companyField = driver.findElement(nationality_name_field);
        companyField.click();
        companyField.sendKeys(Keys.CONTROL + "a"); // Select all text
        companyField.sendKeys(Keys.DELETE); // Delete selected text
        Thread.sleep(2000);
        companyField.sendKeys(updatedNationality);
        driver.findElement(nationality_save_button).click();
    }
    public void remove_nationality() {
        driver.findElement(delete_nationality_button).click();
        driver.findElement(confirm_delete_nationality_button).click();
    }

    public void navigateToCompanyInfo() {
        driver.findElement(companyInfoMenu).click();
        driver.findElement(generalInfo).click();
    }

    public void navigateToJobTitles() {
        driver.findElement(adminMenu).click();
        driver.findElement(jobMenu).click();
        driver.findElement(job_title_tab).click();


    }
}
