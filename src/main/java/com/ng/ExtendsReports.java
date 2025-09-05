package com.ng;
/*
import java.io.File;
import java.io.IOException;
import java.util.Random;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import io.github.bonigarcia.wdm.WebDriverManager;


public class ExtendsReports{
	
	public static ChromeDriver driver;
	ExtendsReports rt;
	ExtentReport report;
	ExtentTest test;
	public static int i=0;
		@Test
		public void register() throws IOException
		{
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			rt=new ExtendsReports();
			driver.get("https://demo.automationtesting.in/Register.html");
			driver.manage().window().maximize();
			test.log(LogStatus.PASS, "Opened Website"+test.addScreenCapture(snap()));
			driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("TESTING");
			test.log(LogStatus.PASS, "Entered a FirstName"+test.addScreenCapture(snap()));
			driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("TRAING");
			test.log(LogStatus.PASS, "Entered LastName"+test.addScreenCapture(snap()));
			driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("SSIT");
			test.log(LogStatus.PASS, "Entered Text Area"+test.addScreenCapture(snap()));
	}
		
		public String snap() throws IOException
		{
			Random r=new Random();
			String dummy="";
			if(r.nextInt()!=0)
			{
				i=i+1;
			File src = driver.getScreenshotAs(OutputType.FILE);
			File dest=new File(".//Images//pic"+i+".png");
			FileUtils.copyFile(src, dest);
			dummy=dest.getAbsolutePath();
			}
			return dummy;
		}
		
		@BeforeSuite
		public void begin()
		{
			report=new ExtentReport(".//Reports//LikithaReport.html",true);
			 test = report.startTest("To verify Register Login Page");
		}
		
		@AfterSuite
		public void last()
		{
			report.endTest(test);
			report.flush();
		}
		
	}

}
}  */
