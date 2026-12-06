
package com.acko.tests;

import org.testng.annotations.Test;

import com.acko.base.BaseTest;
import com.acko.pages.VehiclePage;

public class VehicleTest extends BaseTest {

    @Test
    public void searchVehicleTest() {

        VehiclePage vehiclePage = new VehiclePage(driver);

        vehiclePage.searchVehicle("Hyundai i20");

        System.out.println("Vehicle search test executed");
    }
}
