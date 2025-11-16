package com.sample.selenium;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyFirstTest {
	
	public WebDriver driver;
	
	@BeforeTest
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\himan\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe"); 
		driver = new ChromeDriver();
	}
	
	@Test
	public void testGoogleSearch()
	{
		String expected_title = "Google";
		driver.get("https://www.google.com");
		String title_found = driver.getTitle();
		System.out.println("Page title: " + driver.getTitle());
		AssertJUnit.assertEquals(title_found, expected_title);
		
	}
	
	@Test
	public void testBestBuySearch()
	{
		String expected_title = "Best Buy: Shop Online For Deals & Save | Best Buy Canada";
		driver.get("https://www.bestbuy.ca/en-ca");
		String title_found = driver.getTitle();
		System.out.println("Page title: " + driver.getTitle());
		AssertJUnit.assertEquals(title_found, expected_title);
			}
	
	@Test
	public void testAddtoCart() throws InterruptedException
	
	{  
		
	driver.get("https://www.amazon.ca");

	Thread.sleep(5000);

	//Thread.sleep(5000);
	driver.findElement(By.id("sp-cc-accept")).click();
	System.out.println("Here Now");
	driver.findElement(By.id("twotabsearchtextbox")).click();
	Thread.sleep(5000);
	System.out.println("searchbox found");
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Iphone 17 Pro max");
	
	System.out.println("search text input complete");
	driver.findElement(By.id("nav-search-submit-button")).click();
		
	Thread.sleep(5000);
	
	
	driver.findElement(By.name("submit.addToCart")).click();
	Thread.sleep(3000);
	}
	@AfterTest
	public void quit() {
		driver.quit();
	}

}
