package com.acko.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MyTestListener.class)
public class ListenerTest {
	 @Test
	    public void loginTest() {

	        System.out.println("Executing login test");

	        Assert.assertTrue(true);
	    }

	    @Test
	    public void vehicleDetailsTest() {

	        System.out.println("Executing vehicle details test");

	        Assert.assertEquals("ACKO", "GOOGLE");
	    }

	    @Test(dependsOnMethods = "vehicleDetailsTest")
	    public void fastagTest() {

	        System.out.println("Executing FASTag test");

	        Assert.assertTrue(true);
	    }
}
