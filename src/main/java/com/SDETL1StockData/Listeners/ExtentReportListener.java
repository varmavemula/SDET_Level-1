package com.SDETL1StockData.Listeners;

import org.openqa.selenium.WebDriver;
import com.SDETL1StockData.Utils.ScreenshotUtil;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.*;

public class ExtentReportListener implements ITestListener {
    private static ExtentReports extent;
    private static ExtentTest extentTest;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    
    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    @Override
    public void onStart(ITestContext context) {
        ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/test.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @Override
    public void onTestStart(ITestResult result) {
        extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    	String screenshotPath = ScreenshotUtil.captureScreenshot(driver.get(), result.getMethod().getMethodName());
        test.get().pass("Test Passed").addScreenCaptureFromPath(screenshotPath);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshotPath = ScreenshotUtil.captureScreenshot(driver.get(), result.getMethod().getMethodName());
        test.get().fail(result.getThrowable()).addScreenCaptureFromPath(screenshotPath);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String screenshotPath = ScreenshotUtil.captureScreenshot(driver.get(), result.getMethod().getMethodName());
        test.get().skip("Test Skipped").addScreenCaptureFromPath(screenshotPath);
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}