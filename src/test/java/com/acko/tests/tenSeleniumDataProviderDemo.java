package com.acko.tests;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class tenSeleniumDataProviderDemo 
{
WebDriver driver;
@BeforeMethod
public void launchapp()
{
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.acko.com/");
}
@DataProvider(name="loginData")
public Object[][] logindata()
{
	return new Object[][] 
			{
		 {"validuser", "validpass"},
         {"invaliduser", "wrongpass"},
         {"", "wrongpass"}
			};
}
@Test(dataProvider = "loginData")
public void loginTest(String username, String password) 
{

    driver.findElement(By.id("username")).sendKeys(username);

    driver.findElement(By.id("password")).sendKeys(password);

    driver.findElement(By.id("login")).click();

    System.out.println("Tested username: " + username);
}

@AfterMethod
public void closeBrowser() {

    if (driver != null) {
        driver.quit();
        driver = null;
    }
}
}
