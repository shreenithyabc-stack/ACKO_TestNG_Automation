package com.acko.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ThirdSeleniumTestNGDemo 
{
    WebDriver driver;

@BeforeMethod
public void lunchthebrowser()
{
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.acko.com/");
	System.out.println("Browser as launched succesfully");
}
@Test
public void logicpart()
{
    String actualTitle = driver.getTitle();
    System.out.println("Page Title: " + actualTitle);
    AssertJUnit.assertEquals(actualTitle, "ACKO Insurance | Buy Car, Bike, Health, Term & Travel Insurance Online");
    String title = driver.getTitle();

    Assert.assertNotNull(title);

}
@Test
public void verifyCurrentURL() {

//    String actualURL = driver.getCurrentUrl();

//    System.out.println("Current URL: " + actualURL);
    AssertJUnit.assertTrue(driver.getCurrentUrl().contains("acko"));
    AssertJUnit.assertFalse(driver.getCurrentUrl().contains("invalid"));
}

@AfterMethod
public void closeBrowser() {

    if (driver != null) {
        driver.quit();
    }

    System.out.println("Browser closed");
}


}
