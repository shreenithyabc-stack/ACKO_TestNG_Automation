package com.acko.tests;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class eigthTestNGDependencyDemo {
	 @Test
	    public void login() {
	        System.out.println("1. Login successful");
	    }

	    @Test(dependsOnMethods = "login")
	    public void selectVehicle() {
	        System.out.println("2. Vehicle selected");
	    }

	    @Test(dependsOnMethods = "selectVehicle")
	    public void verifyVehicleDetails() {
	        System.out.println("3. Vehicle details verified");
	    }

	    @Test(dependsOnMethods = "verifyVehicleDetails")
	    public void proceedToQuote() {
	        System.out.println("4. Proceeded to quote");
	    }
}
