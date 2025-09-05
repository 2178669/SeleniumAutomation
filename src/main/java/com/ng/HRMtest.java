package com.ng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HRMtest {

	@Test
	public void hrm()
	{
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://hrms.bank.sbi/2015/pages/authentication/sbihrms.htm");
		driver.manage().window().maximize();
	}
}
