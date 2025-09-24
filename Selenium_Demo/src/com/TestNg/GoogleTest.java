package com.TestNg;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GoogleTest {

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

	@Test(priority=1,groups="Serach Test")
	public void googleLaunchTest() {
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Fresco Play");
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys(Keys.ENTER);
		String Title = driver.getTitle();
		System.out.println(Title);
	}

	@Test(priority=2,groups="Logo")
	public void googleLogoTest() {

		boolean logoImg = driver.findElement(By.xpath("//img[@class='lnXdpd']")).isDisplayed();

	}

	@Test(priority=4,groups="LinkTest")
	public void googleIamFeelingLuckyTest() {

		driver.findElement(By.xpath("//div[@class='FPdoLc lJ9FBc']//input[@name='btnI' and @class='RNmpXc']")).click();
		
		System.out.println(driver.getTitle());
	}
	
	@Test(priority=3,groups="Test")
	public void test4() {

		
		System.out.println("Test 4 Executed at no 3");
	}
	
	@Test(retryAnalyzer=com.analyzer.RetryAnalyzer.class)
	public void test5() {
		
		Assert.assertEquals(false, true);
	}
	@Test
	public void test6() {
		
		Assert.assertEquals(false, true);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
