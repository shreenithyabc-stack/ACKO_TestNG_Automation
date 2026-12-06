package com.acko.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGReportDemo
{
	@Test
    public void loginTest() {

        System.out.println("Executing login test");

        Assert.assertTrue(true);
    }

    @Test
    public void vehicleDetailsTest() {

        System.out.println("Executing vehicle details test");

        Assert.assertEquals("ACKO", "ACKO");
    }

    @Test
    public void fastagTest() {

        System.out.println("Executing FASTag test");

        Assert.assertTrue(false, "FASTag validation failed");
    }
}

