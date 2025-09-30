package object_repository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyFacebook_login_page2 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://www.facebook.com/");

		String username = "Admin";
		String pass = "Admin123";

		Facebook_login_page fb = new Facebook_login_page(driver);

		fb.getUsername().sendKeys(username);
		fb.getPassword().sendKeys(pass);
		fb.getLgbutton();
		driver.close();

	}
}
