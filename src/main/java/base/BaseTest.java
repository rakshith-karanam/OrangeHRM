package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    public WebDriver driver; 
    
    @BeforeClass
    public void Setup() {
    	driver = new EdgeDriver(); 
    	driver.get("https://opensource-demo.orangehrmlive.com"); 
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    
    @AfterClass
    public void Teardown() {
    	if (driver != null) {
    		driver.quit();
    	}
    }
}
