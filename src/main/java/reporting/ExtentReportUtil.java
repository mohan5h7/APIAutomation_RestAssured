package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportUtil {

	private static ExtentReports extent;

	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	private ExtentReportUtil() {
	}

	// Create Report
	public static void startReport() {

		if (extent == null) {

			ExtentSparkReporter spark = new ExtentSparkReporter("Reports/ExtentReport.html");

			extent = new ExtentReports();

			extent.attachReporter(spark);
		}
	}

	// Create Test
	public static void createTest(String testName) {

		ExtentTest extentTest = extent.createTest(testName);

		test.set(extentTest);
	}

	// Info Log
	public static void info(String message) {

		test.get().info(message);
	}

	// Pass Log
	public static void pass(String message) {

		test.get().pass(message);
	}

	// Fail Log
	public static void fail(String message) {

		test.get().fail(message);
	}

	// Save Report
	public static void flushReport() {

		extent.flush();
	}

	// Clear current thread
	public static void clearTest() {

		test.remove();
	}
}