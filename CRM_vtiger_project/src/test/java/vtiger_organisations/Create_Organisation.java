package vtiger_organisations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Create_Organisation 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("http://localhost:8888/index.php?action=Login&module=Users");
		
		WebElement us = driver.findElement(By.name("user_name"));
		
		WebElement pass = driver.findElement(By.name("user_password"));
		
		us.sendKeys("admin");
        pass.sendKeys("manager");
		
		WebElement loginbtn = driver.findElement(By.id("submitButton"));
		
		loginbtn.click();
		
		WebElement Organisations= driver.findElement(By.linkText("Organizations"));
		
		Organisations.click();
		
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		String inputOrg = "qsp"+(int)(Math.random()*9999);
		
		WebElement orgField = driver.findElement(By.name("accountname"));
		
		orgField.sendKeys(inputOrg);
		
		WebElement phoneField = driver.findElement(By.id("phone"));
		
		phoneField.sendKeys("98776745634535476");
		
		WebElement IndustryDD = driver.findElement(By.name("industry"));
		
		Select selIndustry = new Select(IndustryDD);
		
		selIndustry.selectByValue("Biotechnology");
		
		Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]'][1]")).click();
		
		Thread.sleep(2000);
		
		String outputOrg = driver.findElement(By.id("dtlview_Organization Name")).getText();
		
		if(outputOrg.equals(inputOrg))
		{
			System.out.println("Organisation created successfully");
		}
		else
		{
			System.out.println("organisation not created successfully");
		}
		
		WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		
		Actions act = new Actions(driver);
		
		act.moveToElement(profile).build().perform();
		
		driver.findElement(By.linkText("Sign Out")).click();
	
		driver.close();

	}

}
