package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utils.Screenshots;

public class TestListener implements ITestListener {
	
    public void onTestSuccess(ITestResult result) {
        System.out.println("Passed: " + result.getName());
    }
    public void onTestFailure(ITestResult result) {
    	Screenshots.captureScreenshot((WebDriver)result.getTestContext().getAttribute("driver"),result.getName());
        System.out.println("Failed: " + result.getName());
    }
}
