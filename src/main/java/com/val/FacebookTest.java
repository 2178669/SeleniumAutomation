package com.val;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FacebookTest {

	@Test
	public void fb() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		String actual = driver.getCurrentUrl();
		String expected = "https://www.facebook";
		Assert.assertTrue(expected.equals(actual));
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("likhithakarna2000@gmail.com");
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("LIKHITHA");
	}
}
