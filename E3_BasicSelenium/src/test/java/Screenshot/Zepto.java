package Screenshot;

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

public class Zepto {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.zeptonow.com/");
		
		
//		TakesScreenshot tks = (TakesScreenshot)driver;
//		File source = tks.getScreenshotAs(OutputType.FILE);
//		File Destination = new File("D:\\workspace\\18nov2024\\E3_BasicSelenium\\src\\test\\java\\Screenshot\\Zep.png");
//		
//		FileHandler.copy(source, Destination);
		 WebElement loginbtn = driver.findElement(By.cssSelector("[data-testid='login-btn']"));
		 File source = loginbtn.getScreenshotAs(OutputType.FILE);
		 File Destination = new File("D:\\workspace\\18nov2024\\E3_BasicSelenium\\src\\test\\java\\Screenshot\\log.png");
		 
		 FileHandler.copy(source, Destination);

        System.out.println("Screenshot saved !!!!!!");
		driver.quit();
		
		
	}

}
