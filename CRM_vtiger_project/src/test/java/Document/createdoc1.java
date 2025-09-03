package Document;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class createdoc1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("http://localhost:8888/");
        WebElement username = driver.findElement(By.name("user_name"));
		
		username.sendKeys("admin");
		
		WebElement password = driver.findElement(By.name("user_password"));
		
		password.sendKeys("manager");
		
		driver.findElement(By.id("submitButton")).click();
		
		driver.findElement(By.linkText("Documents")).click();
		
		driver.findElement(By.cssSelector("img[title='Create Document...']")).click();
		
		WebElement Title = driver.findElement(By.name("notes_title"));
		
		String inputTitle = "Qspider"+(int)(Math.random()*9999);
		
		Title.sendKeys(inputTitle);
		
		driver.switchTo().frame(driver.findElement(By.tagName("iframe")));
		
		WebElement notes = driver.findElement(By.tagName("body"));
		
		notes.sendKeys("this is the Second document");
		
		driver.switchTo().defaultContent();
		
		Actions act = new Actions(driver);
		
		WebElement version = driver.findElement(By.name("fileversion"));
	
		act.scrollToElement(version).perform();
		
		version.sendKeys("version2");
		
		WebElement file = driver.findElement(By.name("filename"));
		
		file.sendKeys("C:\\Users\\anubhav\\Downloads\\Advance Selenium.pdf");
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		String outputTitle = driver.findElement(By.id("dtlview_Title")).getText();
		
		if(outputTitle.equals(inputTitle))
		{
			System.out.println("document successfully created");
		}
		else
		{
			System.out.println("document not created");
		}
		
		WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		
		act.moveToElement(profile).build().perform();
		
		driver.findElement(By.linkText("Sign Out")).click();
		
		driver.quit();
		
	}

	}


