package listeners;



import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


import reporting.ExtentReportUtil;
import reporting.LoggerUtilies;
 

public class TestListener implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {

		LoggerUtilies.info("Test Started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		LoggerUtilies.info("Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {

		LoggerUtilies.error("Test Failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		LoggerUtilies.info("Test Skipped");
	}

	@Override
	public void onFinish(ITestContext context) {

		ExtentReportUtil.flushReport();

		LoggerUtilies.info("Test Execution Completed");
	}

	
	
}