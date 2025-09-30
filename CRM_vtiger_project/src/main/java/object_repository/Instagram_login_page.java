package object_repository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Instagram_login_page {
	
	public Instagram_login_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	
	@FindBy(xpath="//*[@aria-label='Phone number, username, or email']")
	private WebElement username;
	
	@FindBy(xpath="//*[@aria-label='Password']")
	private WebElement pass;
	
	@FindBy(xpath="//Button[@type='submit']")
	private WebElement loginbtn;
	
	@FindBy(linkText="Forgot password?")
	private WebElement Forgotpassword;
	
	public WebElement getUsername() {
		return username;
	}


	public WebElement getPassword() {
		return pass;
	}


	public WebElement getLoginbtn() {
		return loginbtn;
	}
	public WebElement getForgotpassword() {
		return Forgotpassword;
	}
    
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.instagram.com/");
		String username = "Admin@123";
		String pass = "akndjkw12";
		
		Instagram_login_page insta = new Instagram_login_page(driver);
		insta.getUsername().sendKeys(username);
		insta.getPassword().sendKeys(pass);
		insta.getLoginbtn().click();
	}

	}

