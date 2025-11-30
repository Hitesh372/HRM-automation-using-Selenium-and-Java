package testcases;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LeavePage;
import pages.LoginPage;

import java.util.List;

public class LeaveModuleTest extends BaseTest {
    @Test
    public void testFullLeaveProcess() throws InterruptedException {
        // **Generate Unique User Credentials**
        LeavePage leavePage = new LeavePage(driver);
        String uniqueUsername = leavePage.generateUniqueUsername();
        String uniquePassword = leavePage.generateRandomPassword();
        String startDate = leavePage.getCurrentDate();
        String endDate = leavePage.getTomorrowDate();
        String employeeFirstName = "Shubham"; // Use an existing employee name
        String employeeLastName = "Sharma";


        // **Step 1: Login as Admin**
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // **Step 2: Create a New User**
        leavePage.createNewUser(uniqueUsername, employeeLastName, uniqueUsername, uniquePassword);

        // **Step 3: Assign Leave Entitlement**
        leavePage.assignLeaveToUser(uniqueUsername, 5);

        // **Step 4: Logout Admin & Login as New User**
        leavePage.logout();
        loginPage.login(uniqueUsername, uniquePassword);

        // **Step 5: Apply for Leave**
        leavePage.applyForLeave(startDate, startDate);
        Thread.sleep(2000);
        leavePage.applyForLeave(endDate, endDate);



        // **Step 6: Logout New User & Login as Admin**
        leavePage.logout();
        loginPage.login("Admin", "admin123");

        // **Step 7: Approve Leave**
        leavePage.approveLeave(uniqueUsername);
        leavePage.rejectLeave(uniqueUsername);
        leavePage.logout();
        loginPage.login(uniqueUsername, uniquePassword);
        driver.findElement(By.xpath("//span[text()='Leave']")).click();
        List<WebElement> updated_list = driver.findElements(By.xpath("//div[contains(text(),'Rejected (1.00)')]"));
        Assert.assertFalse(updated_list.isEmpty());


    }
}
