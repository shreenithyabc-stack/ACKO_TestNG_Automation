package com.acko.tests;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class SixTestNGPriorityDemo 
{
@Test(priority=1)
public void verifyPayment() {
    System.out.println("3. Verify payment");
    }
@Test(priority = 1)
public void login() {
    System.out.println("1. Login");
}

@Test(priority = 2)
public void selectVehicle() {
    System.out.println("2. Select vehicle");
}
}