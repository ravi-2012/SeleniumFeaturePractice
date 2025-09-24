package com.TestNg;

import org.testng.annotations.Test;

public class ExceptionTimoutTest {

	/*
	 * @Test(invocationTimeOut =100L,expectedExceptions =
	 * NumberFormatException.class) public void infiniteLoopTest() { int i=1;
	 * while(i==1) { System.out.println(i);
	 * 
	 * 
	 * } }
	 */
		
	@Test(expectedExceptions = NumberFormatException.class) //to define expected exceptions
	public void test1() {
		String s="100A";
		Integer.parseInt(s);
	}
}

