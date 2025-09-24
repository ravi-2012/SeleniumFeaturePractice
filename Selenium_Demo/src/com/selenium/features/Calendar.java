package com.selenium.features;

import java.util.concurrent.TimeUnit;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Calendar {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Selenium\\chromedriver.exe");
		driver = new ChromeDriver();
		String baseURL = "https://www.goibibo.com";

		// driver.get(baseURL);

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(20L, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(20L, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(baseURL);
	}

	@Test
	public void datePicker() {
		int expDay = 2;
		String expMonth = "February";
		int expYear = 2022;

		if (expMonth.equals("February") && expDay > 29) {
			System.out.println("Wrong Date :" + expDay + " " + expMonth);
			return;
		}

		if (expDay > 31) {
			System.out.println("Wrong Date :" + expDay + " " + expMonth);
			return;
		}

		driver.findElement(By.xpath("//input[@id='departureCalendar']")).click();
		String monthYear = driver.findElement(By.xpath("//div[@class='DayPicker-Caption']//div")).getText();
		System.out.println("Month and Year : " + monthYear);
		String[] arr = monthYear.split(" ");
		System.out.println(arr[0].trim());
		System.out.println(arr[1].trim());

		int actYear = Integer.parseInt(arr[1].trim());
		String actMonth = (arr[0].trim());

		while (!(actYear == expYear && actMonth.equals(expMonth))) {

			driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
			monthYear = driver.findElement(By.xpath("//div[@class='DayPicker-Caption']//div")).getText();
			arr = monthYear.split(" ");
			actYear = Integer.parseInt(arr[1].trim());
			actMonth = (arr[0].trim());
		}
		try {
			driver.findElement(By.xpath("//*[@class='calDate' and text()='" + expDay + "']")).click();
		} catch (Exception e) {
			System.out.println("Wrong Date :" + expDay + " " + expMonth);
		}
	}

	@AfterMethod
	public void tearDown() {
		// driver.quit();
	}
}
