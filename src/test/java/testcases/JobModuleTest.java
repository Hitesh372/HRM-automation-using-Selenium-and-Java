package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.JobPage;
import pages.LoginPage;

import java.util.List;

public class JobModuleTest extends BaseTest {
    @Test
    public void testJobTitle() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        AdminPage adminPage = new AdminPage(driver);
        adminPage.navigateToJobTitles();

        JobPage jobPage = new JobPage(driver);
        jobPage.addNewJobTitle("000AA checker");
        Assert.assertTrue(jobPage.check_jobtitle_added());

        jobPage.editJobTitle(" test");
        List<WebElement> elements = driver.findElements(By.xpath("//div[text()='000AA checker test']"));
        Assert.assertFalse(elements.isEmpty());

        jobPage.deleteJobTitle();
        List<WebElement> updated_list = driver.findElements(By.xpath("//div[text()='000AA checker']"));
        Assert.assertTrue(updated_list.isEmpty());

    }
}
