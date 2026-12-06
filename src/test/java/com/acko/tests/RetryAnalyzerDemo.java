
package com.acko.tests;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerDemo implements IRetryAnalyzer {

    int retryCount = 0;
    int maxRetryCount = 2;

    @Override
    public boolean retry(ITestResult result) {

        if (retryCount < maxRetryCount) {

            retryCount++;

            System.out.println(
                "Retrying test: " + result.getName()
                + " | Retry attempt: " + retryCount
            );

            return true;
        }

        return false;
    }
}
