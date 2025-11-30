package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Random;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LeavePage extends BasePage {

    // **Login Locators**
    private By user_dropdown_tab = By.xpath("//span[@class='oxd-userdropdown-tab']");
    private By logout_button = By.xpath("//a[text()='Logout']");

    // **Admin - Create User Locators**
    private By pimTab = By.xpath("//span[normalize-space()='PIM']");
    private By addUserButton = By.xpath("//button[normalize-space()='Add']");
    private By employeefirstNameField = By.xpath("//input[@placeholder='First Name']");
    private By employeelastNameField = By.xpath("//input[@placeholder='Last Name']");
    private By credential_switch = By.xpath("//span[@class='oxd-switch-input oxd-switch-input--active --label-right']");
    private By employeeid_field = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");

    private By usernameInput = By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]");
    private By passwordInput = By.xpath("(//input[@type='password'])[1]");
    private By confirmPasswordInput = By.xpath("(//input[@type='password'])[2]");
    private By saveButton = By.xpath("//button[normalize-space()='Save']");

    // **Leave Entitlement Locators**
    private By leaveTab = By.xpath("//span[text()='Leave']");
    private By entitlementsTab = By.xpath("//span[normalize-space()='Entitlements']");
    private By addEntitlementOption = By.xpath("//a[normalize-space()='Add Entitlements']");
    private By leaveTypeDropdown = By.xpath("//div[contains(text(),'-- Select --')]");
    private By leaveTypeselect = By.xpath("//div[@role='listbox']//div[3]");
    private By entitlementField = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    private By search_employee = By.xpath("//input[@placeholder='Type for hints...']");
    private By select_employee = By.xpath("//div[@role='option']");
    private By confirm_button = By.xpath("(//button[normalize-space()='Confirm'])[1]");


    // **Apply Leave Locators**
    private By applyLeaveButton = By.xpath("//a[normalize-space()='Apply']");
    private By startDateField = By.xpath("(//input[@placeholder='yyyy-dd-mm'])[1]");
    private By endDateField = By.xpath("(//input[@placeholder='yyyy-dd-mm'])[2]");
    private By submitLeaveButton = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']");
    private By leaveTypeselectAsUser = By.xpath("//div[@role='listbox']//div[2]");

    // **Approve/Reject Leave Locators**
    private By approveButton = By.xpath("(//button[text()=' Approve '])[1]");
    private By employee_search_option = By.xpath("//div[@class='oxd-autocomplete-option']");
    private By search_button = By.xpath("//button[text()=' Search ']");
    private By leave_reject_button = By.xpath("(//button[text()=' Reject '])[1]");
    private By rejected_leave = By.xpath("//div[contains(text(),'Rejected (1.00)')]");

    public LeavePage(WebDriver driver) {
        super(driver);
    }


    //  Logout Method
    public void logout() {
        driver.findElement(user_dropdown_tab).click();
        driver.findElement(logout_button).click();
    }
    public String getCurrentDate() {
        LocalDate today = LocalDate.now();
        return today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }


    public String getTomorrowDate() {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        return tomorrow.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }


    public String generateUniqueUsername() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        return "TestUser_" + formatter.format(new Date());
    }

    public String generateRandomPassword() {
        Random random = new Random();
        return "Pass@" + (1000 + random.nextInt(9000)); // Generates Pass@1234-like passwords
    }

    public void createNewUser(String employeefirstName, String employeelastName, String username, String password) throws InterruptedException {
        driver.findElement(pimTab).click();
        driver.findElement(addUserButton).click();
        driver.findElement(credential_switch).click();
        driver.findElement(employeefirstNameField).sendKeys(employeefirstName);
        driver.findElement(employeelastNameField).sendKeys(employeefirstName);
        driver.findElement(usernameInput).sendKeys(username);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(confirmPasswordInput).sendKeys(password);
        driver.findElement(saveButton).click();
        Thread.sleep(3000);
    }

    public void assignLeaveToUser(String employeeName, int leaveDays) throws InterruptedException {
        driver.findElement(leaveTab).click();
        driver.findElement(entitlementsTab).click();
        driver.findElement(addEntitlementOption).click();
        driver.findElement(search_employee).sendKeys(employeeName);
        Thread.sleep(4000);
        driver.findElement(select_employee).click();
        driver.findElement(leaveTypeDropdown).click(); // Select leave type
        driver.findElement(leaveTypeselect).click(); // Select leave type
        driver.findElement(entitlementField).sendKeys(String.valueOf(leaveDays));
        driver.findElement(saveButton).click();
        driver.findElement(confirm_button).click();
        Thread.sleep(4000);
    }

    public void applyForLeave(String startDate, String endDate) throws InterruptedException {
        driver.findElement(leaveTab).click();
        driver.findElement(applyLeaveButton).click();
        Thread.sleep(4000);
        driver.findElement(leaveTypeDropdown).click(); // Select leave type
        driver.findElement(leaveTypeselectAsUser).click(); // Select leave type
        driver.findElement(startDateField).sendKeys(startDate);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Adjust timeout as needed
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(submitLeaveButton));
        submitButton.click();
        Thread.sleep(8000);
    }

    public void approveLeave(String employeeName) throws InterruptedException {
        driver.findElement(leaveTab).click();
        driver.findElement(search_employee).sendKeys(employeeName);
        Thread.sleep(4000);
        driver.findElement(employee_search_option).click();
        Thread.sleep(4000);
        driver.findElement(search_button).click();
        driver.findElement(approveButton).click();
        Thread.sleep(4000);
    }
    public void rejectLeave(String employeeName) throws InterruptedException {
        driver.findElement(leaveTab).click();
        driver.findElement(search_employee).sendKeys(employeeName);
        driver.findElement(employee_search_option).click();
        driver.findElement(search_button).click();
        driver.findElement(leave_reject_button).click();
        Thread.sleep(4000);
    }
    public boolean check_leave() {
        driver.findElement(leaveTab).click();
        return driver.findElement(rejected_leave).isDisplayed();
    }
}
