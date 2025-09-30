package testngExtra.annotation;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class DemoForConfigurationAnnotation {
	@BeforeSuite
	public void dbConnection() {
		Reporter.log("Database connectivity + Reporter configuration",true);
	}
	@BeforeTest
	public void precondition() {
		Reporter.log("precondition");
	}
	@BeforeClass
	public void openbro() {
		Reporter.log("Open the Browser");
	}
	@BeforeMethod
	public void login() {
		Reporter.log("Login",true);
	}
	
	@AfterMethod
	public void logOut() {
		Reporter.log("Logout",true);
	}
	
	@AfterClass
	public void closeBro() {
		Reporter.log("Close Browser",true);
	}
	
	@AfterClass
	public void postcondtion() {
		Reporter.log("PostCondition");
	}
		@AfterSuite
		public void dbClose() {
			Reporter.log("Database connectivity close + Report Backup");


	}
}
