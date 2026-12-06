package com.acko.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class twelSeleniumParametersDemo {
	WebDriver driver;
    String appUrl;

    @BeforeMethod
    @Parameters({"url"})
    public void launchBrowser(String url) {

        appUrl = url;

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(appUrl);
    }

    @Test
    public void verifyWebsite() {

        System.out.println("Title: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());
    }

    @AfterMethod
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
