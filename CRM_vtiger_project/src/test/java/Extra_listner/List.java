package Extra_listner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class List {
	@Test(retryAnalyzer = Extra_listner.Listner_imp_Retry.class)
	public void amazon() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		WebElement verify = driver.findElement(By.cssSelector("a[aria-label=Amazon.in]"));
		Assert.assertTrue(verify.isDisplayed());
		driver.quit();
	}

}
