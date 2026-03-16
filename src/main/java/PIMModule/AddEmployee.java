package PIMModule;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AddEmployee {
     WebDriver driver;
     
     By mainMenuList = By.xpath("//a[@class='oxd-main-menu-item']");
     By addEmployeeButton = By.xpath("//a[text()='Add Employee']");
     By employeeImageAction = By.cssSelector("button.employee-image-action");
     By firstNameField = By.name("firstName");
     By middleNameField = By.name("middleName");
     By lastNameField = By.name("lastName");
     By fieldList = By.cssSelector("input.oxd-input--active");
     By createLoginDetailsLabel = By.cssSelector("span.--label-right");
     By statusLabel = By.xpath("//input[@value='2']/parent::label");
     By passwordField = By.xpath("//input[@type='password']");
     By saveButton = By.xpath("//button[@type='submit']");
     
     public AddEmployee(WebDriver driver) {
    	 this.driver = driver;
     }
     
     public void clickPIM() {
    	 List<WebElement> menuList = driver.findElements(mainMenuList);
    	 WebElement PIM = menuList.get(1);
    	 PIM.click();
     }
     
     public void clickAddEmployeeButton() {
    	driver.findElement(addEmployeeButton).click();
     }
     
     public void employeeImageUpload() {
    	 WebElement imageFlie = driver.findElement(employeeImageAction);
    	 String filepath = "C:\\Users\\karan\\OneDrive\\Pictures\\Saved Pictures\\Hanuman Ji.jpg";
    	 imageFlie.sendKeys(filepath);
    }
     
     public void enterFirstName(String firstName) {
    	 driver.findElement(firstNameField).sendKeys(firstName);
     }
     
     public void enterMiddleName(String middleName) {
    	 driver.findElement(middleNameField).sendKeys(middleName);
     }
     
     public void enterLastName(String lastName) {
    	 driver.findElement(lastNameField).sendKeys(lastName);
     }
     
     public void enterEmployeeID(String ID) {
    	 List<WebElement> list = driver.findElements(fieldList);
    	 WebElement employeeIDFelid = list.get(3);
    	 employeeIDFelid.sendKeys(ID);
     }
     
     public void clickCreateLoginDetails() {
    	 driver.findElement(createLoginDetailsLabel).click();
     }
     
     public void enterUserName(String userName) {
    	 List<WebElement> list = driver.findElements(fieldList);
    	 WebElement userNameField = list.get(5);
    	 userNameField.sendKeys(userName);
     }
     
     public void clickStatus() {
    	 driver.findElement(statusLabel).click();
     }
     
     public void createNewPassword(String password, String confirmPassword) {
    	 List<WebElement> list = driver.findElements(passwordField);
    	 WebElement newPasswordField = list.get(0);
    	 WebElement confirmPasswordField = list.get(1);
    	 newPasswordField.sendKeys(password);
    	 confirmPasswordField.sendKeys(confirmPassword);
     }
     
     public void clickSaveButton() {
    	 driver.findElement(saveButton).click();
     }
 }
