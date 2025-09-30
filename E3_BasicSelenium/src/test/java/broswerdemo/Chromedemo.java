package broswerdemo;

import org.openqa.selenium.chrome.ChromeDriver;

public class Chromedemo {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://in.search.yahoo.com/search?fr=mcafee&type=E210IN826G0&p=instagram+login");
		
		String title = driver.getTitle();
		System.out.println(title);
	}

}
