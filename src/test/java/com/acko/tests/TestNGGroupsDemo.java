package com.acko.tests;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class TestNGGroupsDemo 
{
@Test(groups={"sanity"})
public void loginScript() {
System.out.println("Login script executed");	
}
@Test(groups={"sanity"})
public void homepage() {
System.out.println("home script executed");	
}
@Test(groups={"smoke", "Regression"})
public void fastagbalance() {
System.out.println("fastag script executed");	
}
}
