package com.att;

import org.testng.annotations.Test;

public class FriutsTester {

	@Test(priority = 4)
	public void mango()
	{
		System.out.println("I am Mango");
	}
	@Test(priority = 3)
	public void orange()
	{
		System.out.println("I am Orange");
	}
	@Test(priority = 1)
	public void grapes()
	{
		System.out.println("I am grapes");
	}
	@Test(priority = 5)
	public void apple()
	{
		System.out.println("I am Apple");
	}
	@Test(priority = 2)
	public void pineApple()
	{
		System.out.println("I am PineApple");
	}
}

