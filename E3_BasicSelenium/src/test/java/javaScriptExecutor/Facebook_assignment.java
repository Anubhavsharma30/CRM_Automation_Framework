package javaScriptExecutor;

import java.time.Duration;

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
		
		JavascriptExecutor jsr = (JavascriptExecutor)driver;
		
		WebElement firstname = driver.findElement(By.name("firstname"));
		WebElement lastname =  driver.findElement(By.name("lastname"));
		WebElement day =   driver.findElement(By.id("day"));
		//WebElement month =  driver.findElement(By.id("month"));
		WebElement year =  driver.findElement(By.id("year"));
		driver.findElement(By.xpath("//input[@name = 'sex' and @value = '-1']")).click();
		WebElement custom =   driver.findElement(By.name("custom_gender"));
		jsr.executeScript("arguments[0].value='Savan';",firstname);
		jsr.executeScript("arguments[0].value='Chauhan';",lastname);
		jsr.executeScript("arguments[0].value='Text';",custom);
		jsr.executeScript("arguments[0].value='21';",day);
		//jsr.executeScript("arguments[0].value='Aug';",month);
		jsr.executeScript("arguments[0].value='1995';",year);
		
		
		
		Thread.sleep(9000);
		driver.quit();
		
		
		
		
	}

}