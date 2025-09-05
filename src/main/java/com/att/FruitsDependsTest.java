package com.att;

import org.testng.annotations.Test;

public class FruitsDependsTest {
	@Test(dependsOnMethods = {"orange"})
	public void mango()
	{
		System.out.println("I am Mango");
	}
	@Test(dependsOnMethods = {"pineApple"})
	public void orange()
	{
		System.out.println("I am Orange");
	}
	@Test
	public void grapes()
	{
		System.out.println("I am grapes");
	}
	@Test(dependsOnMethods = {"mango"})
	public void apple()
	{
		System.out.println("I am Apple");
	}
	@Test(dependsOnMethods = {"grapes"})
	public void pineApple()
	{
		System.out.println("I am PineApple");
	}
}
