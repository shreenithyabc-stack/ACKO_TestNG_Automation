package com.acko.tests;

import org.testng.annotations.Test;

public class TestNGParallelDemo {

    @Test
    public void loginTest() throws InterruptedException {
        System.out.println("Login Test Started: "
                + Thread.currentThread().getId());

        Thread.sleep(2000);

        System.out.println("Login Test Completed");
    }

    @Test
    public void vehicleTest() throws InterruptedException {
        System.out.println("Vehicle Test Started: "
                + Thread.currentThread().getId());

        Thread.sleep(2000);

        System.out.println("Vehicle Test Completed");
    }

    @Test
    public void fastagTest() throws InterruptedException {
        System.out.println("FASTag Test Started: "
                + Thread.currentThread().getId());

        Thread.sleep(2000);

        System.out.println("FASTag Test Completed");
    }
}