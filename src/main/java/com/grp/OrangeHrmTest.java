package com.grp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class OrangeHrmTest {

	@Test(groups = {"sanity"})
		public void hrm() throws InterruptedException
		{
			WebDriverManager.chromedriver().setup();
			ChromeDriver driver = new ChromeDriver();
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.manage().window().maximize();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Likhitha");
			driver.findElement(By.xpath("//input[@type='password']")).sendKeys("karna");
		}
	}

