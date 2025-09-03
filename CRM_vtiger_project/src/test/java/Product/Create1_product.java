package Product;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Create1_product {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("http://localhost:8888/");

        // Login
        driver.findElement(By.name("user_name")).sendKeys("admin");
        driver.findElement(By.name("user_password")).sendKeys("manager");
        driver.findElement(By.id("submitButton")).click();

        // Navigate to Products
        driver.findElement(By.linkText("Products")).click();
        driver.findElement(By.cssSelector("img[title='Create Product...']")).click();

        // Enter Product Name
        WebElement ProductName = driver.findElement(By.name("productname"));
        String inputProdName = "qsp" + (int)(Math.random() * 9999);
        ProductName.sendKeys(inputProdName);

        // Select Category
        WebElement ProductCategory = driver.findElement(By.name("productcategory"));
        Select selCat = new Select(ProductCategory);
        selCat.selectByValue("Software");

        // Select Manufacturer
        WebElement Manufacturer = driver.findElement(By.name("manufacturer"));
        Select selMan = new Select(Manufacturer);
        selMan.selectByValue("LexPon Inc.");

        // Enter Part Number
        WebElement PartNumber = driver.findElement(By.id("productcode"));
        PartNumber.sendKeys("" + (int)(Math.random() * 999));

        // Enter Website
        driver.findElement(By.name("website")).sendKeys("abcd.com");

        // Enter Unit Price (scroll first)
        Actions act = new Actions(driver);
        WebElement UnitPrice = driver.findElement(By.id("unit_price"));
        act.scrollToElement(UnitPrice).perform();   // ✅ added perform()
        UnitPrice.sendKeys("" + (int)(Math.random() * 99));

        // Save Product
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

        // ✅ Wait until product details page loads and fresh element is available
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement prodNameElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("dtlview_Product Name"))
        );

        String outputProdName = prodNameElement.getText();

        if (outputProdName.equals(inputProdName)) {
            System.out.println("Product successfully created");
        } else {
            System.out.println("Product not created");
        }

        // Sign Out
        WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
        act.moveToElement(profile).perform();
        driver.findElement(By.linkText("Sign Out")).click();

        // Quit browser
        driver.quit();
    }
}
