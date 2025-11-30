package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class JobPage extends BasePage {
    private By add_job_title_button = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']");
    private By save_job_title_button = By.xpath("//button[@type='submit']");
    private By job_title_input_field = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    private By added_job_title = By.xpath("//div[text()='000AA checker']");
    private By updated_job_title = By.xpath("//div[text()='000AA checker test]");
    private By delete_job_title = By.xpath("(//i[@class='oxd-icon bi-trash'])[1]");
    private By update_job_title = By.xpath("(//i[@class='oxd-icon bi-pencil-fill'])[1]");
    private By confirm_delete_job_title = By.xpath("//button[text()=' Yes, Delete ']");


    public JobPage(WebDriver driver) {
        super(driver);
    }

    public void addNewJobTitle(String jobTitle) {
        driver.findElement(add_job_title_button).click();
        driver.findElement(job_title_input_field).sendKeys(jobTitle);
        driver.findElement(save_job_title_button).click();
    }
    public boolean check_jobtitle_added() {
        return driver.findElement(added_job_title).isDisplayed();
    }



    public void editJobTitle(String newJobTitle) throws InterruptedException {
        driver.findElement(update_job_title).click();
        Thread.sleep(4000);
        driver.findElement(job_title_input_field).clear();
        driver.findElement(job_title_input_field).sendKeys(newJobTitle);
        driver.findElement(save_job_title_button).click();
    }

    public void deleteJobTitle() {
        driver.findElement(delete_job_title).click();
        driver.findElement(confirm_delete_job_title).click();
    }
}
