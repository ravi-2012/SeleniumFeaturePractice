package com.selenium.features;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) {

		WebDriver driver;

		//System.setProperty("webdriver.chrome.driver", "D:\\Study\\Selenium\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(20, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.get("https://www.amazon.com");

		List<WebElement> links = driver.findElements(By.tagName("a"));

		System.out.println("Number of Links are :" + links.size());

		List<String> urlList = new ArrayList<String>();

		for (WebElement ele : links) {

			String url = ele.getAttribute("href");
			urlList.add(url);
			//checkBrokenLinks(url);
		}

		urlList.parallelStream().forEach(ele -> checkBrokenLinks(ele));

		driver.quit();

	}

	public static void checkBrokenLinks(String linkUrl) {

		try {
			URL url = new URL(linkUrl);
			HttpURLConnection httpUrlConnection = (HttpURLConnection) url.openConnection();
			httpUrlConnection.setConnectTimeout(5000);
			httpUrlConnection.connect();

			if (httpUrlConnection.getResponseCode() >= 400) {
				System.out.println(linkUrl + "--->"+" "+ httpUrlConnection.getResponseMessage() +" "+ "is a Broken link.");
			} else {

				System.out.println(linkUrl + "--->" + httpUrlConnection.getResponseMessage());
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

}
