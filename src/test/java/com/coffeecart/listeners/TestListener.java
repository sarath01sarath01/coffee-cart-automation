package com.coffeecart.listeners;

import com.coffeecart.utils.LoggerUtil;
import com.coffeecart.utils.TestUtil;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

public class TestListener implements ITestListener {
    
    @Override
    public void onTestStart(ITestResult result) {
        LoggerUtil.info(TestListener.class, "Starting test: " + result.getName());
        System.out.println("Starting test: " + result.getName());
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        LoggerUtil.info(TestListener.class, "Test passed: " + result.getName());
        System.out.println("Test passed: " + result.getName());
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        LoggerUtil.error(TestListener.class, "Test failed: " + result.getName(), result.getThrowable());
        System.out.println("Test failed: " + result.getName());
        System.out.println("Failure reason: " + result.getThrowable().getMessage());
        
        String browser = (String) result.getAttribute("browser");
        String screenshotPath = TestUtil.captureScreenshot(result.getName(), browser);
        System.out.println("Screenshot captured: " + screenshotPath);
        
        // Set screenshot path in test result for reporting
        System.setProperty("org.uncommons.reportng.escape-output", "false");
        result.setAttribute("screenshotPath", screenshotPath);
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test skipped: " + result.getName());
    }
    
    @Override
    public void onStart(ITestContext context) {
        LoggerUtil.info(TestListener.class, "Starting test suite: " + context.getName());
        System.out.println("Starting test suite: " + context.getName());
    }
    
    @Override
    public void onFinish(ITestContext context) {
        String summary = String.format("Test suite finished: %s - Total: %d, Passed: %d, Failed: %d, Skipped: %d", 
            context.getName(), context.getAllTestMethods().length, 
            context.getPassedTests().size(), context.getFailedTests().size(), context.getSkippedTests().size());
        LoggerUtil.info(TestListener.class, summary);
        
        System.out.println("Finished test suite: " + context.getName());
        System.out.println("Total tests run: " + context.getAllTestMethods().length);
        System.out.println("Passed: " + context.getPassedTests().size());
        System.out.println("Failed: " + context.getFailedTests().size());
        System.out.println("Skipped: " + context.getSkippedTests().size());
    }
}