package com.TestNg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNgBasics {
	// Pre-Conditions
	@BeforeSuite
	public void setUp() {
		System.out.println("setup system properties for the test");
	}

	@BeforeTest
    public void launchBrowser() {
		System.out.println("Launch Chrome Browser");
	}
	@BeforeClass
	public void login() {
		System.out.println("login to the system");
	}
	
	@BeforeMethod
	public void enterURL() {

		System.out.println("Enter URL");
	}

	// TEst CAses
	@Test
	public void googlrTitleTest() {
		System.out.println("Google title Test");
	}

	// Post Conditions
	@AfterMethod
	public void logOut() {
		System.out.println("Logout from the system");
	}

	@AfterTest
	public void deleteCookies() {
		System.out.println("delete cookies");
	}

	@AfterClass
	public void closeBrowser() {
		System.out.println("closing browser");
	}

	@AfterSuite
	public void generateReports() {

		System.out.println("Generate Test Report");
	}
}
