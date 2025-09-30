package Dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class facebook1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		WebElement daydd = driver.findElement(By.id("day"));
		Select selday  = new Select(daydd);
		selday.selectByIndex(2);
		
		Thread.sleep(2000);
		WebElement monthdd =driver.findElement(By.id("month"));
		Select selMondd = new Select(monthdd);
		selMondd.selectByIndex(4);
		Thread.sleep(2000);
		WebElement Yeardd = driver.findElement(By.id("year"));
		Select selYear = new Select(Yeardd) ;
		selYear.selectByIndex(6);
		
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
	}

}
