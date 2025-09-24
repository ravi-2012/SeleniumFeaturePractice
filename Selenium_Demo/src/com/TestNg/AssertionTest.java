package com.TestNg;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class AssertionTest {

	WebDriver driver;
	// WebDriver driver = new ChromeDriver();

	@BeforeMethod
	public void setUP() {
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Selenium\\chromedriver.exe");
		driver = new ChromeDriver();
		String baseURL = "https://www.google.co.in";

		// driver.get(baseURL);

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(20L, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(20L, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(baseURL);
	}

	
	@Test
	public void googleIamFeelingLuckyTest() {

		driver.findElement(By.xpath("//div[@class='FPdoLc lJ9FBc']//input[@name='btnI' and @class='RNmpXc']")).click();
		String pageTitle= driver.getTitle();
		Assert.assertEquals(pageTitle, "Google Doodles");
		
	}
	
	@Test
	public void googleLogoTest() {

		boolean logoImg = driver.findElement(By.xpath("//img[@class='lnXdpd']")).isDisplayed();
		Assert.assertTrue(logoImg);
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
