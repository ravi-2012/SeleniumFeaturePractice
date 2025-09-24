package launchBrowser;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class LaunchBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		System.setProperty("webdriver.chrome.driver","D:\\Study\\Selenium\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		String baseURL = "https://www.google.co.in";
		String expectedTitle = "Google";
        String actualTitle = "";
        
		//driver.get(baseURL);
        driver.manage().window().maximize();
		driver.get(baseURL);
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Fresco Play");
		
		// 2) Find locator for Google Search Box and sendkeys as Enter  as below.
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys(Keys.ENTER);
		try {
			Thread.sleep(6000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		System.out.println("Page Title : " + driver.getTitle());
				
        // get the actual value of the title
        actualTitle = driver.getTitle();

        /*
         * compare the actual title of the page with the expected one and print
         * the result as "Passed" or "Failed"
         */
        if (actualTitle.contentEquals(expectedTitle)){
            System.out.println("Test Passed!");
        } else {
            System.out.println("Test Failed");
        }
        
        WebElement searcH = driver.findElement(By.xpath("//input[@class='gLFyf gsfi']"));
        searcH.sendKeys(actualTitle,Keys.ENTER);
        
        try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// right click on the object by using mouse 
        Actions action = new Actions(driver);
		WebElement element = driver.findElement(By.id("elementId"));
		action.contextClick(element).perform(); 
		
		// Hover on the element 
		Actions action1 = new Actions(driver);
		WebElement element1 = driver.findElement(By.id("elementId"));
		action1.moveToElement(element1).perform();
		
		driver.close();
		
	}

}
