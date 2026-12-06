
package com.acko.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryTestCases {

    static int count = 0;

    @Test(retryAnalyzer = RetryAnalyzerDemo.class)
    public void vehicleInsuranceTest() {

        count++;

        System.out.println("Execution count: " + count);

        if (count < 3) {
            Assert.fail("Temporary test failure");
        }

        Assert.assertTrue(true);
    }
}
