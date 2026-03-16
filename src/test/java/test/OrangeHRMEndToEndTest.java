package test;
import org.testng.annotations.Test;

import PIMModule.AddEmployee;
import PIMModule.EmployeeList;
import LoginModule.LoginPage;
import base.BaseTest;

public class OrangeHRMEndToEndTest extends BaseTest {
	
	@Test
	public void testEndtoEnd() throws InterruptedException {
		
		LoginPage loginPageFlowTest = new LoginPage(driver);
		loginPageFlowTest.enterUsername("Admin");
		loginPageFlowTest.enterPassword("admin123");
		loginPageFlowTest.clickLoginButton();
		Thread.sleep(2000);
		
		AddEmployee addEmployeeFlowTest = new AddEmployee(driver);
		addEmployeeFlowTest.clickPIM();
		addEmployeeFlowTest.clickAddEmployeeButton();
		addEmployeeFlowTest.employeeImageUpload();
		addEmployeeFlowTest.enterFirstName("Karanam");
		addEmployeeFlowTest.enterMiddleName("Narasima");
		addEmployeeFlowTest.enterLastName("Kumar");
		addEmployeeFlowTest.enterEmployeeID("2");
		addEmployeeFlowTest.clickCreateLoginDetails();
		addEmployeeFlowTest.enterUserName("Narasima@987");
		addEmployeeFlowTest.clickStatus();
		addEmployeeFlowTest.createNewPassword("Narasima@123", "Narasima@123");
		addEmployeeFlowTest.clickSaveButton();
		Thread.sleep(2000);
		
		
		EmployeeList employeeListFlowTest = new EmployeeList(driver);
		employeeListFlowTest.enterOtherId("122333");
		employeeListFlowTest.enterLicenseNumber("1987456321");
		employeeListFlowTest.enterLicenseNumberExpiry();
		employeeListFlowTest.clickFirstSaveButton();
		Thread.sleep(2000);
		
		
	}
}
