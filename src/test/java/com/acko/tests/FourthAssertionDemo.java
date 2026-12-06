package com.acko.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FourthAssertionDemo 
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
public void getTitle()
{
	String actualTitle=driver.getTitle();
	
    String expectedTitle = "ACKO Insurance | Buy Car, Bike, Health, Term & Travel Insurance Online";
    
    AssertJUnit.assertEquals(actualTitle,expectedTitle, "Page title validation failed");
//    Assert.assertEquals("ACKO", "GOOGLE");

    
    System.out.println("Page title validation passed");
}
@Test
public void verifyWebsiteURL() {

    String actualURL = driver.getCurrentUrl();

    AssertJUnit.assertTrue(actualURL.contains("acko.com"));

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
