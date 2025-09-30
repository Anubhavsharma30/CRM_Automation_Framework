package broswerdemo;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebooksignup {
	public static void main (String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	JavascriptExecutor jse = (JavascriptExecutor)driver;
	
	driver.get("https://www.facebook.com/");
	jse.executeScript("document.querySelector('a[data-testid=\"open-registration-form-button\"]').click();");
	 Thread.sleep(2000);
	 
	 jse.executeScript("document.getElementsByName('firstname')[0].value='Anubhav';");
     jse.executeScript("document.getElementsByName('lastname')[0].value='Sharma';");
     jse.executeScript("document.getElementsByName('reg_email__')[0].value='anubhav@example.com';");
     Thread.sleep(1000);
     
     jse.executeScript("document.getElementsByName('reg_email_confirmation__')[0].value='anubhav@example.com';");
     jse.executeScript("document.getElementsByName('reg_passwd__')[0].value='StrongPassword123';");
     
     jse.executeScript("document.getElementById('day').value='9';");
     jse.executeScript("document.getElementById('month').value='7';"); 
     jse.executeScript("document.getElementById('year').value='2000';");
     
     jse.executeScript("document.querySelector('input[value=\"-1\"]').click();");
     Thread.sleep(1000);
     
     jse.executeScript("document.getElementsByName('custom_gender')[0].value='Male';");
     Thread.sleep(3000);
     
     driver.quit();
    }

}

     
     
     
     
     
	 

