package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import reporting.LoggerUtilies;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int count = 0;

    private int maxRetry = 2;

    @Override
    public boolean retry(ITestResult result) {

        if (count < maxRetry) 
        {

            count++;

            LoggerUtilies.info("Retry: " + count + " | " + result.getName());
             
            return true;
        }

        return false;
    }
}