package com.acko.tests;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class SevenTestNGInvocationDemo {


    @Test(invocationCount = 3)
    public void verifyLogin() {
        System.out.println("Login test executed");
    }

    @Test(invocationCount = 2)
    public void verifyVehicleDetails() {
        System.out.println("Vehicle details verified");
    }

}
