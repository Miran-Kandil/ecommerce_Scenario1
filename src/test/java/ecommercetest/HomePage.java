package ecommercetest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePage extends Essence {
	
	//open browser method from parent class
	
	
	@BeforeMethod
	public void launchApp() {
		openBrowser();
	}
	
	@Test
	public void testHomePage() {
		//call mouse hover method
	doMouseHover();
	clickContactLink();
	
	//assert redirection to contact page
	String currentURL = driver.getCurrentUrl();
	Assert.assertEquals(currentURL, "http://localhost/ecomm/contact.html");
	
		
	}
	
	private void clickContactLink() {
		// TODO Auto-generated method stub
		
		WebElement contactLink = driver.findElement(By.xpath("//*[@id=\"essenceNav\"]/div[2]/div[2]/ul/li[2]/ul/li[8]/a"));
		contactLink.click();
		
	}

	public void doMouseHover() {
		//code to do mouse hover action
		//do mouse hover on Pages menu
		WebElement pagesMenu = driver.findElement(By.linkText("Pages"));
		new Actions(driver).moveToElement(pagesMenu).build().perform();
		
	}
	
	@AfterMethod
	public void tearDown() {
		closeBrowser();
	}

}
