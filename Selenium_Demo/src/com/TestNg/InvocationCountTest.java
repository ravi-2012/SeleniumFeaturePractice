package com.TestNg;

import org.testng.annotations.Test;

public class InvocationCountTest {

	
	@Test(invocationCount=5) //to run the same test case for multiple time
	public void sum() {
		int a=10;
		int b=40;
		int sum = a+b;
		System.out.println("Sum is :"+ sum);
	}
}
