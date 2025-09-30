package broswerdemo;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook_assignment {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		
		WebElement firstname = driver.findElement(By.name("firstname"));
		WebElement lastname =  driver.findElement(By.name("lastname"));
		WebElement day =   driver.findElement(By.id("day"));
		//WebElement month =  driver.findElement(By.id("month"));
		WebElement year =  driver.findElement(By.id("year"));
		driver.findElement(By.xpath("//input[@name = 'sex' and @value = '-1']")).click();
		WebElement custom =   driver.findElement(By.name("custom_gender"));
		jse.executeScript("arguments[0].value='Anubhav';",firstname);
		jse.executeScript("arguments[0].value='Sharma';",lastname);
		jse.executeScript("arguments[0].value='Male';",custom);
		jse.executeScript("arguments[0].value='14';",day);
		//jse.executeScript("arguments[0].value='Aug';", month);
		jse.executeScript("arguments[0].value='2003';",year);
		
		
		
		Thread.sleep(9000);
		driver.quit();
		
		
		
		
	}

}