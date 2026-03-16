package PIMModule;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EmployeeList {
    WebDriver driver;
    
    By otherIdFielid = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[2]/div[1]/div[2]/div/div[2]/input");
    By licenseNumberField = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[2]/div[2]/div[1]/div/div[2]/input");
    By licenseNumberExpiryField = By.cssSelector("i.oxd-date-input-icon");
    By firstSaveButton = By.xpath("(//button[@type='submit'])[1]");
    
    public EmployeeList(WebDriver driver) {
    	this.driver = driver;
    }
    
    public void enterOtherId(String otherId) {
    	driver.findElement(otherIdFielid).sendKeys(otherId);
    }
    
    public void enterLicenseNumber(String licenseNumber) {
    	driver.findElement(licenseNumberField).sendKeys(licenseNumber);
    }
    
    public void enterLicenseNumberExpiry() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    	wait.until(ExpectedConditions.elementToBeClickable(licenseNumberExpiryField)).click();
    	wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.oxd-date-input-calendar"))).click();
    	
    	
    	String currentMonth = driver.findElement(By.cssSelector("p.oxd-calendar-selector-month-selected")).getText();
    	String currentYear = driver.findElement(By.cssSelector("p.oxd-calendar-selector-year-selected")).getText();
    	
    	String expectedMonth = "August";
    	String expectedYear = "2027";
    	
    	while (!(currentMonth.equals(expectedMonth) && currentYear.equals(expectedYear))) {
    		driver.findElement(By.cssSelector("button.oxd-calendar-header-next-button")).click();
    		
    		currentMonth = driver.findElement(By.cssSelector("p.oxd-calendar-selector-month-selected")).getText();
    		currentYear = driver.findElement(By.cssSelector("p.oxd-calendar-selector-year-selected")).getText();
    	}
    	
    	driver.findElement(By.xpath("//div[@text()='25']")).click();
    	
    }
    
    public void clickFirstSaveButton() {
    	driver.findElement(firstSaveButton).click();
    }
}
