
package com.blazedemo.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import com.blazedemo.base.BaseTest;
import com.blazedemo.utils.ScreenshotUtils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ISuite;
import org.testng.ISuiteListener;

import java.io.File;

public class TestListener implements ITestListener, ISuiteListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    @Override
    public void onStart(ISuite suite) {

        try {
            File reportDirectory = new File("reports");
            if (!reportDirectory.exists()) {
                reportDirectory.mkdirs();
            }

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(
                            "reports/ExtentReport.html");

            sparkReporter.config().setDocumentTitle(
                    "BlazeDemo Automation Report");

            sparkReporter.config().setReportName(
                    "BlazeDemo Test Execution Results");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project", "BlazeDemo Automation");
            extent.setSystemInfo("Framework", "Selenium + TestNG");
            extent.setSystemInfo("Language", "Java");
            extent.setSystemInfo("Build Tool", "Maven");

            System.out.println("Extent Report Initialized");

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to initialize Extent Report", e);
        }
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test = extent.createTest(
                result.getMethod().getMethodName());

        extentTest.set(test);

        test.info("Test execution started");

        System.out.println(
                "TEST STARTED: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        extentTest.get().pass(
                "Test case passed successfully");

        System.out.println(
                "TEST PASSED: " + result.getName());

        extentTest.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = extentTest.get();

        test.fail("Test case failed");
        test.fail(result.getThrowable());

        Object testClass = result.getInstance();

        if (testClass instanceof BaseTest) {

            BaseTest baseTest = (BaseTest) testClass;
            WebDriver driver = baseTest.getDriver();

            if (driver != null) {

                String screenshotPath =
                        ScreenshotUtils.takeScreenshot(
                                driver,
                                result.getName());

                if (screenshotPath != null) {
                    try {
                        test.addScreenCaptureFromPath(
                                screenshotPath);
                    } catch (Exception e) {
                        test.warning(
                                "Unable to attach screenshot: "
                                        + e.getMessage());
                    }
                }
            }
        }

        System.out.println(
                "TEST FAILED: " + result.getName());

        extentTest.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest test = extentTest.get();

        if (test != null) {
            test.skip("Test case skipped");

            if (result.getThrowable() != null) {
                test.skip(result.getThrowable());
            }

            extentTest.remove();
        }
    }

    @Override
    public void onFinish(ISuite suite) {

        if (extent != null) {
            extent.flush();
            System.out.println(
                    "Extent Report Generated Successfully");
        }
    }
}
