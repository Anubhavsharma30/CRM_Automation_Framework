package advance_report;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Facebook {
	ExtentReports report;
	
	@BeforeSuite
	public void  repConfig(){
		
		LocalDateTime now = LocalDateTime.now();
		
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
		
		String Time = now.format(dtf);
		
		ExtentSparkReporter spark = new ExtentSparkReporter("./advance_html_reports/"+Time+ ".html");
		
		spark.config().setDocumentTitle("Facebook Report");
		spark.config().setReportName("First Facebook Report");
		spark.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		
		report.attachReporter(spark);
		report.setSystemInfo("Browser", "Chromium");
		report.setSystemInfo("OS", "Window");
		report.setSystemInfo("version", "11");
	}
		
		@Test
		
		public void login() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.facebook.com/");
		
		ExtentTest test = report.createTest("login");
		test.log(Status.INFO, "This is info........");
		test.log(Status.FAIL, "This is a fail......");
		test.log(Status.SKIP, "This is a skiiped...");
		test.log(Status.WARNING, "This is a warning.");
		test.log(Status.PASS, "This is a pass.......");
		
		TakesScreenshot tks = (TakesScreenshot) driver;
		
		String ss = tks.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(ss,"image of ss");
		
		driver.quit();
		
		
		}
		
		
		@AfterClass
		
		public void repBackup() {
			report.flush();
		
	}

}
