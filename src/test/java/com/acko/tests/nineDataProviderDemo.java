package com.acko.tests;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class nineDataProviderDemo 
{
	@DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][] 
        		{
            {"user1", "pass123"},
            {"user2", "pass456"},
            {"user3", "pass789"}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        System.out.println("Login test executed");
        System.out.println("-------------------");
    }
}
