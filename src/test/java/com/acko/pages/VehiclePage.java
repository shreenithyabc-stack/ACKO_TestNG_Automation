
package com.acko.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class VehiclePage {

    WebDriver driver;

    By searchBox = By.name("q");

    public VehiclePage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchVehicle(String vehicleName) {
        driver.findElement(searchBox).sendKeys(vehicleName);
        driver.findElement(searchBox).submit();
    }
}
