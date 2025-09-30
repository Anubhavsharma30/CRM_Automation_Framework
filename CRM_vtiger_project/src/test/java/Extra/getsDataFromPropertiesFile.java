package Extra;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getsDataFromPropertiesFile {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.instagram.com/");
		
		FileInputStream fis = new  FileInputStream("C:\\Users\\anubhav\\git\\Selenium_Project\\CRM_vtiger_project\\src\\test\\resources\\comondata.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		
		String BROWSER = pobj.getProperty("bro");
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("us");
		String PASSWORD = pobj.getProperty("pass");
		
		System.out.println("Browser is "+ BROWSER);
		System.out.println("URL is "+ URL);
		System.out.println("USERNAME is "+ USERNAME);
		System.out.println("PASSWORD is "+ PASSWORD);
		
		Thread.sleep(3000);
		
		driver.quit();
	}

}
