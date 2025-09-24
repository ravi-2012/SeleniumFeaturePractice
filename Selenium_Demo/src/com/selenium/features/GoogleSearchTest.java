package com.selenium.features;


//import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchTest {

	public static void main(String[] args) {

		WebDriver driver;

		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Selenium\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(20, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.get("https://www.google.com");

		driver.findElement(By.name("q")).sendKeys("Ravi");
		
		List<WebElement> list=driver.findElements(By.xpath("//ul[@role='listbox']//li//descendant::span[contains(text(),'Ravi')]"));
		
		System.out.println(list.size());
	
		for(WebElement we:list) {
			System.out.println(we.getText());
		}
	}

	

}
