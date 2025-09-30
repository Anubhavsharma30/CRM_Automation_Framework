package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebElement;


public class rahulshetty {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy", 0,500);
		Thread.sleep(3000);
		
		//driver.findElement(By.cssSelector("button.btn.btn-primary")).click();
		

		//driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
		//driver.findElement(By.xpath("//input[@placeholder='Type to Select Countries']")).click();
		//Thread.sleep(3000);
		
		//driver.findElement(By.xpath("//input[@value='option1']")).click();
		//Thread.sleep(3000);
		//driver.findElement(By.xpath("//select[@id='dropdown-class-example']")).click();
		//driver.findElement(By.xpath("//button[text()='Login']")).click();
	    //Thread.sleep(3000);
	    //driver.findElement(By.xpath("//select[@id='dropdown-class-example']")).click();
	    //Thread.sleep(3000);
      // WebElement nameField = driver.findElement(By.xpath("//input[@name='enter-name']"));
       //nameField.sendKeys("Anubhav sharma");
       //Thread.sleep(3000);
       //driver.findElement(By.xpath("//a[@class='btn-style class1 class2']")).click();
       //Thread.sleep(3000);
//       WebElement FrameElement = driver.findElement(By.cssSelector("iFrame Example"));
       driver.switchTo().frame("courses-iframe");
       Thread.sleep(3000);
       driver.findElement(By.linkText("theme-btn register-btn")).click();
       Thread.sleep(3000);
	    
	    
	    
	    
		driver.quit();
		

	}
}


