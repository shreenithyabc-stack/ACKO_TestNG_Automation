package com.acko.tests;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class TestNGDependencyDemo 
{
@Test
public void login()
{
	System.out.println("Login succesfull");
}
 @Test(dependsOnMethods="login")
public void vehcileSearh()
{
	 System.out.println("vehcile serach mneed to ben once lpogin is sucessfull");
}
}
