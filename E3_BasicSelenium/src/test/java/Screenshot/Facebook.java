
package Screenshot;

import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Facebook {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://www.facebook.com/");

//		ss of webelement	
		WebElement loginBtn = driver.findElement(By.name("login"));

		File source = loginBtn.getScreenshotAs(OutputType.FILE);

		File destination = new File("D:\\workspace\\18nov2024\\E3_BasicSelenium\\src\\test\\java\\Screenshot\\dummy.png");

		FileHandler.copy(source, destination);

		driver.findElement(By.linkText("Forgotten password?")).click();

		Thread.sleep(5000);
		
		driver.quit();
	}

}
