package Working_with_js;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Swiggy {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
	JavascriptExecutor jse =(JavascriptExecutor) driver;
		jse.executeScript("window.location = 'https://www.swiggy.com/';");
		System.out.println(jse.executeScript("document.title;"));
		
		jse.executeScript("window.scrollBy(0,1000);");
		Thread.sleep(2000);
		jse.executeScript("window.scrollTo(0,0);");
		Thread.sleep(2000);
		
		driver.quit();
		
		
	}

}
