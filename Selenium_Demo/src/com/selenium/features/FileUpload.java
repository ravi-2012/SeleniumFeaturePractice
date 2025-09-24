package com.selenium.features;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FileUpload {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		System.setProperty("webdriver.gecko.driver","D:\\Study\\Selenium\\geckodriver.exe");
		driver = new FirefoxDriver();
	
		String baseURL = "http://softwaretestingplace.blogspot.com/2015/10/sample-web-page-to-test.html";

		// driver.get(baseURL);

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(20L, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(20L, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(baseURL);
	}

	@Test
	public void fileUpload() throws AWTException {
		String Filepath="‪D:\\Study\\workspace\\Selenium_Demo\\resources\\TestDoc.txt";
		
		Robot r = new Robot();
		WebElement addFile = driver.findElement(By.id("uploadfile"));
		addFile.sendKeys("Filepath");
		Actions action = new Actions(driver);
		
		action.moveToElement(addFile);
		Action act = action.build();
		act.perform();
		
		
		
		r.keyPress(java.awt.event.KeyEvent.VK_ALT);
		r.keyPress(java.awt.event.KeyEvent.VK_N);
		r.keyRelease(java.awt.event.KeyEvent.VK_N);
		r.keyRelease(java.awt.event.KeyEvent.VK_ALT);
		r.delay(2000);
		
		StringSelection selection = new StringSelection(Filepath);
		
		Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		
		clipboard.setContents(selection, selection);
		
		r.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
		r.keyPress(java.awt.event.KeyEvent.VK_V);
		r.keyRelease(java.awt.event.KeyEvent.VK_V);
		r.keyRelease(java.awt.event.KeyEvent.VK_CONTROL);
		r.delay(2000);
		
		r.keyPress(java.awt.event.KeyEvent.VK_ALT);
		r.keyPress(java.awt.event.KeyEvent.VK_O);
		r.keyRelease(java.awt.event.KeyEvent.VK_O);
		r.keyRelease(java.awt.event.KeyEvent.VK_ALT);
		
	}

	@AfterMethod
	public void tearDown() {
		// driver.quit();
	}

}
