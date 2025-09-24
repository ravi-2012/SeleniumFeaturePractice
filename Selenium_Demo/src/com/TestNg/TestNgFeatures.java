package com.TestNg;

import org.testng.annotations.Test;

public class TestNgFeatures {

	@Test
	public void loginTest() {
		System.out.println("Login test");
		//int sum= 9/0;
	}
	
	@Test(dependsOnMethods="loginTest") //depends on the loginTest test. if login test fails then it wont be executed means ignored.
	public void homePageTest() {
		System.out.println("Home page Test");
	}
	
	@Test(dependsOnMethods="loginTest")
	public void searchPageTest() {
		System.out.println("search Page Test");
	}
	
	@Test(dependsOnMethods="loginTest")
	public void regPageTest() {
		System.out.println("Registration Page Test");
	}
	
	
}
