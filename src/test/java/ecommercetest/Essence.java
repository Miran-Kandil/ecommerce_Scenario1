package ecommercetest;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Essence {
	protected WebDriver driver;
	

	//create method to open browser to be used in child classes
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("http://localhost:80/ecomm");
		
	}
	
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
}
