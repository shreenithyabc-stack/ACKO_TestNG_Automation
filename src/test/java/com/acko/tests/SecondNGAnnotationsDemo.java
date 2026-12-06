package com.acko.tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SecondNGAnnotationsDemo {

	@BeforeSuite
    public void beforeSuite() {
        System.out.println("1. Before Suite - Start complete test suite");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("2. Before Test - Prepare test section");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("3. Before Class - Initialise test class");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("4. Before Method - Prepare test");
    }

    @Test
    public void verifyLandingPage() {
        System.out.println("5. Test 1 - Verify landing page");
    }

    @Test
    public void verifyVehicleField() {
        System.out.println("5. Test 2 - Verify vehicle field");
    }

    @Test
    public void verifyInvalidRegistration() {
        System.out.println("5. Test 3 - Verify invalid registration");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("6. After Method - Clean up test");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("7. After Class - Close test class");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("8. After Test - Complete test section");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("9. After Suite - Complete suite");
    }
}
