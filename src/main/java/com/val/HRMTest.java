package com.val;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HRMTest {

	@Test
	public void hrm() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		String actual = driver.getCurrentUrl();
		String expected = "https://opensource-demo.orangehrmlive.com";
		SoftAssert st = new SoftAssert();
		st.assertTrue(expected.equals(actual));
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Likhitha");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("karna");
	}
}
