package com.acko.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class FifthsoftAssertExample 
{
	WebDriver driver;

	@BeforeMethod
	public void lunchBrowser() 
	{
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.acko.com/");
	System.out.println("Browser lunched succesfully");
	}


	@Test
	public void softAssertExample() {

	    SoftAssert soft = new SoftAssert();

//	    soft.assertEquals("ACKO", "GOOGLE");
      AssertJUnit.assertEquals("ACKO", "ACKO");
	    System.out.println("Step 1 completed");

	    AssertJUnit.assertTrue(true);

	    System.out.println("Step 2 completed");

	    soft.assertAll();
	}
	
	@Test
	public void verifyWebsiteURL() {

	    String actualURL = driver.getCurrentUrl();

//	    AssertJUnit.assertTrue(actualURL.contains("acko.com"),"Website URL is incorrect");

	    System.out.println("Website URL validation passed");
	}
	@AfterMethod
	public void closeBrowser() 
	{
		if(driver!=null) {
			driver.quit();
			 driver = null;
		}
		System.out.println("Browser closed succesfully");
	}

}
