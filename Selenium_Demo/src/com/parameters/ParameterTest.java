package com.parameters;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterTest {

	
	WebDriver driver;
	
	@Test
	@Parameters({"browser","url","userName","pwd"})
	public void guruDemoLogin(String browser,String url, String userName, String pwd) throws InterruptedException {
		if(browser.equals("chrome")) {
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Selenium\\chromedriver.exe");
		driver = new ChromeDriver();
		}
		else if(browser.equals("firefox")){
			System.setProperty("webdriver.gecko.driver", "D:\\Study\\Selenium\\geckodriver.exe");
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.get(url);
		driver.findElement(By.xpath("//input[@id='email']")).clear();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(userName);
		Thread.sleep(3000L);
		driver.findElement(By.xpath("//input[@id='passwd']")).clear();
		driver.findElement(By.xpath("//input[@id='passwd']")).sendKeys(pwd,Keys.ENTER);
		Thread.sleep(3000L);
		driver.findElement(By.xpath("//button[@id='SubmitLogin']")).click();
		String actualTtitle=driver.getTitle();
		
		//Assert.assertEquals(actualTtitle, expectedTitle);
		System.out.println(actualTtitle);
	}
	
	@Test
	@Parameters({"browser","url","userName","pwd"})
	public void guruDemoLogin2(String browser,String url, String userName, String pwd) throws InterruptedException {
		if(browser.equals("chrome")) {
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Selenium\\chromedriver.exe");
		driver = new ChromeDriver();
		}
		else if(browser.equals("firefox")){
			System.setProperty("webdriver.gecko.driver", "D:\\Study\\Selenium\\geckodriver.exe");
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.get(url);
		driver.findElement(By.xpath("//input[@id='email']")).clear();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(userName);
		Thread.sleep(3000L);
		driver.findElement(By.xpath("//input[@id='passwd']")).clear();
		driver.findElement(By.xpath("//input[@id='passwd']")).sendKeys(pwd,Keys.ENTER);
		Thread.sleep(3000L);
		driver.findElement(By.xpath("//button[@id='SubmitLogin']")).click();
		String actualTtitle=driver.getTitle();
		
		//Assert.assertEquals(actualTtitle, expectedTitle);
		System.out.println(actualTtitle);
	}
	
	@Test
	@Parameters({"browser","url","userName","pwd"})
	public void guruDemoLogin3(String browser,String url, String userName, String pwd) throws InterruptedException {
		if(browser.equals("chrome")) {
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Selenium\\chromedriver.exe");
		driver = new ChromeDriver();
		}
		else if(browser.equals("firefox")){
			System.setProperty("webdriver.gecko.driver", "D:\\Study\\Selenium\\geckodriver.exe");
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.get(url);
		driver.findElement(By.xpath("//input[@id='email']")).clear();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(userName);
		Thread.sleep(3000L);
		driver.findElement(By.xpath("//input[@id='passwd']")).clear();
		driver.findElement(By.xpath("//input[@id='passwd']")).sendKeys(pwd,Keys.ENTER);
		Thread.sleep(3000L);
		driver.findElement(By.xpath("//button[@id='SubmitLogin']")).click();
		String actualTtitle=driver.getTitle();
		
		//Assert.assertEquals(actualTtitle, expectedTitle);
		System.out.println(actualTtitle);
	}
	
	@AfterMethod
	public void tearDown() {
		driver.manage().deleteAllCookies();
		driver.quit();
	}
}
