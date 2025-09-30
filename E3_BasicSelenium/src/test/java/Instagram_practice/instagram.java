package Instagram_practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class instagram {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.instagram.com/");
		WebElement us =driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']"));
		us.sendKeys("andjksbdhj@bcjk");
		WebElement pass = driver.findElement(By.xpath("//input[@aria-label='Password']"));
		pass.sendKeys("214325rsf");
		driver.findElement(By.xpath("//button[@class=' _aswp _aswr _aswu _asw_ _asx2']"));
		driver.findElement(By.linkText("Forgot password?"));
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[text()='Log in with Facebook']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()='']")).click();
		
		driver.quit();
	}

}
