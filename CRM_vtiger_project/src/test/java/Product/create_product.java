package Product;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class create_product {
		public static void main(String[] args) 
		{
			WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
			driver.get("http://localhost:8888/");
			
			WebElement username = driver.findElement(By.name("user_name"));
			
			username.sendKeys("admin");
			
			WebElement password = driver.findElement(By.name("user_password"));
			
			password.sendKeys("manager");
			
			driver.findElement(By.id("submitButton")).click();
			
			driver.findElement(By.linkText("Products")).click();
			driver.findElement(By.cssSelector("img[title='Create Product...']")).click();
			
			WebElement ProductName = driver.findElement(By.name("productname"));
			
			String inputProdName = "qsp"+(int)(Math.random()*9999);
			
			ProductName.sendKeys(inputProdName);
			
			WebElement ProductCategory = driver.findElement(By.name("productcategory"));
			
			Select selCat = new Select(ProductCategory);
			
			selCat.selectByValue("Hardware");
			
			WebElement Manufacturer = driver.findElement(By.name("manufacturer"));
			
			Select selMan = new Select(Manufacturer);
			
			selMan.selectByValue("AltvetPet Inc.");
			
			WebElement VendorPartNo = driver.findElement(By.id("vendor_part_no"));
			
			VendorPartNo.sendKeys(""+(int)(Math.random()*99));
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			
			String outputProdName = driver.findElement(By.id("dtlview_Product Name")).getText();
			
			if(outputProdName.equals(inputProdName))
			{
				System.out.println("Product successfully created");
			}
			else
			{
				System.out.println("Product not created");
			}
			
			WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
			
			Actions act = new Actions(driver);
			
			act.moveToElement(profile).build().perform();
			
			driver.findElement(By.linkText("Sign Out")).click();
			
			driver.quit();

		}

	}


