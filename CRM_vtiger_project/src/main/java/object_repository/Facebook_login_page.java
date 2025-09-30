package object_repository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Facebook_login_page {

	WebDriver driver;

	public Facebook_login_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "email")
	private WebElement username;

	@FindBy(id = "pass")
	private WebElement password;

	@FindBy(css = "a._42ft._4jy0._6lti._4jy6._4jy2.selected._51sy")
	private WebElement lgbutton;

	@FindBy(linkText = "Forgotten password?")
	private WebElement fgbutton;

	@FindBy(css = "a._42ft._4jy0._6lti._4jy6._4jy2.selected._51sy")  
	private WebElement create;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLgbutton() {
		return lgbutton;
	}

	public WebElement getFgbutton() {
		return fgbutton;
	}

	public WebElement getCreate() {
		return create;
	}

//  	public static void main(String[] args) {
//		
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		
//		driver.get("https://www.facebook.com/");
//		
//		String username = "Admin";
//		String pass = "Admin123";
//		
//	
//		Facebook_login_page fb = new Facebook_login_page(driver);
//		
//		fb.getUsername().sendKeys(username);
//		fb.getPassword().sendKeys(pass);
//		fb.lgbutton.click();
//		
//		
//	}
	
	
}
