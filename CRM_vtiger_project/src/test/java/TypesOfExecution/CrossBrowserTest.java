package TypesOfExecution;

import org.apache.commons.math3.geometry.spherical.twod.Edge;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTest {
	@Parameters("bro")
	@Test
	public void case1(String Browser) throws InterruptedException {
		WebDriver driver = null;
		if(Browser.equals("Chrome")) {
			driver = new ChromeDriver();
			
		}else if(Browser.equals("Edge")) {
			driver = new EdgeDriver();
	}else if(Browser.equals("Firefox")) {
		driver = new FirefoxDriver();
	}
	else {
		driver = new ChromeDriver();
		
	}
		driver.get("https://www.facebook.com/");
		Thread.sleep(4000);
		driver.quit();
}
}