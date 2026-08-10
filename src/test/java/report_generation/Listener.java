package report_generation;

import java.lang.reflect.Field;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import base.TestNGBase;
import utilities.ExtentReportUtility;

public class Listener implements ITestListener {
	
	ExtentTest test;
	ExtentReports extent = ExtentReportUtility.createExtentReports();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

	public void onTestStart(ITestResult result) { //onTestStart is used when the test case is invoked

		ITestListener.super.onTestStart(result);
		//test = extent.createTest(result.getMethod().getMethodName());
		// Get test method name
	    String methodName = result.getMethod().getMethodName();

	    // Get @Test description (can be null if not set)
	    String description = result.getMethod().getDescription();

	    // Fallback in case description is missing
	    if (description == null || description.isEmpty()) {
	        description = "No description provided.";
	    }

	    // Create test with name and description
	    test = extent.createTest(methodName, description);
		extentTest.set(test);

	}

	public void onTestSuccess(ITestResult result) {

		ITestListener.super.onTestSuccess(result);
		extentTest.get().log(Status.PASS, "Test Passed");

	}
	/*
	 * @Override public void onTestFailure(ITestResult result) { // Mark the test as
	 * failed in Extent extentTest.get().log(Status.FAIL, "Test Failed");
	 * 
	 * // Extract the Throwable (the exception or assertion error) Throwable
	 * throwable = result.getThrowable();
	 * 
	 * // Extract just the assertion message (or exception message) String
	 * errorMessage = (throwable != null) ? throwable.getMessage() :
	 * "No error message available";
	 * 
	 * // Log the message separately (for visibility)
	 * extentTest.get().log(Status.FAIL, "Assertion Error: " + errorMessage);
	 * 
	 * // Log the full stack trace (optional but useful) if (throwable != null) {
	 * extentTest.get().fail(throwable); }
	 * 
	 * // Optional: Add screenshot code here if needed }
	 */

	
	@Override
	public void onTestFailure(ITestResult result) {

	    extentTest.get().log(Status.FAIL, "Test Failed");
	    extentTest.get().fail(result.getThrowable());

	    WebDriver driver = null;

	    try {
	        // get current test object
	        Object testObject = result.getInstance();

	        // get driver from Base class (TestNGBase)
	        driver = (WebDriver) testObject.getClass()
	                .getSuperclass()
	                .getDeclaredField("driver")
	                .get(testObject);

	        // 🔹 here you can add screenshot to extent if you want

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public void onTestSkipped(ITestResult result) {
		ITestListener.super.onTestSkipped(result);
		if (extentTest.get() != null) {
			extentTest.get().log(Status.SKIP, "Test Skipped");
		}
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	public void onTestFailedWithTimeout(ITestResult result) {

		ITestListener.super.onTestFailedWithTimeout(result);
	}

	public void onStart(ITestContext context) {

		ITestListener.super.onStart(context);
	}

	public void onFinish(ITestContext context) { //performs after the entire test cases are executed

		ITestListener.super.onFinish(context);
		extent.flush(); //the information which are collected till now is pushed to the template, flush is used.
	}
	private WebDriver getDriverFromTestInstance(ITestResult result) {
	    Object testInstance = result.getInstance();
	    Class<?> clazz = testInstance.getClass();

	    while (clazz != null) {
	        try {
	            Field field = clazz.getDeclaredField("driver");
	            field.setAccessible(true);
	            return (WebDriver) field.get(testInstance);
	        } catch (NoSuchFieldException e) {
	            clazz = clazz.getSuperclass(); // move to parent
	        } catch (IllegalAccessException e) {
	            e.printStackTrace();
	            break;
	        }
	    }
	    return null;
	}
	
}
