package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

import java.util.List;

public class AdminModuleTest extends BaseTest {
    @Test
    public void testModifyCompanyInfo() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        AdminPage adminPage = new AdminPage(driver);
        adminPage.navigateToAdmin();
        adminPage.navigateToCompanyInfo();
        CompanyInfoPage companyInfoPage = new CompanyInfoPage(driver);
        companyInfoPage.modifyCompanyName("Test");
        String updated_company_name = companyInfoPage.getCompanyName();
        Assert.assertEquals(updated_company_name, "Test");
        companyInfoPage.modifyCompanyName("OrangeHRM");
        String company_name = companyInfoPage.getCompanyName();
        Assert.assertEquals(company_name, "OrangeHRM");

//        Nationality
        LeavePage leavePage = new LeavePage(driver);
        leavePage.logout();

        loginPage.login("Admin", "admin123");

        adminPage.navigateToAdmin();
        adminPage.navigateToNationality();
        adminPage.add_nationality("000aanista");
        adminPage.update_nationality("0000000SIKHA");
        Thread.sleep(4000);
        adminPage.remove_nationality();
        List<WebElement> elements = driver.findElements(By.xpath("//div[contains(text(),'0000000SIKHA')]"));
        Assert.assertTrue(elements.isEmpty());

    }
}
