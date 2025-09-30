package Dropdown;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class facebook {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
	WebElement Daydd =	driver.findElement(By.id("day"));
	Select selDay = new Select(Daydd);	
	selDay.selectByIndex(2);
	
	WebElement monthDD = driver.findElement(By.id("month"));
	Select selMon = new Select(monthDD);
	selMon.selectByIndex(4);
	
	WebElement yearDD = driver.findElement(By.id("year"));
    Select selYea = new Select(yearDD);
    selYea.selectByVisibleText("1947");
	
	WebElement yearDD1 = driver.findElement(By.id("year"));
	Select selYea1 = new Select(yearDD1);
	List<WebElement> years =  selYea1.getOptions();
	for (WebElement i : years) {
		String vt = i.getText();
		System.out.println(vt);
		Thread.sleep(100);
	}
	
	driver.quit();

	}
}
