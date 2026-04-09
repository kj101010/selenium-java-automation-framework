package com.qa.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;
import com.qa.utils.ExtentManager;
import com.qa.utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getInstance();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.fail("Test Failed");

        String testName = result.getName();

        Object testClass = result.getInstance();

        try {
            java.lang.reflect.Field driverField =
                    testClass.getClass().getSuperclass().getDeclaredField("driver");

            driverField.setAccessible(true);

            org.openqa.selenium.WebDriver driver =
                    (org.openqa.selenium.WebDriver) driverField.get(testClass);

            String path = ScreenshotUtil.captureScreenshot(driver, testName);

            test.addScreenCaptureFromPath(path);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
    }
}