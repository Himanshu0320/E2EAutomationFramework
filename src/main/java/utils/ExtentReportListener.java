package utils;

import base.BasePage;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        String reportPath = System.getProperty("user.dir") + "/reports/OpenCartExtentReport.html";
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

        // Optional: Customizing report look and feel
        sparkReporter.config().setDocumentTitle("OpenCart Automation Test Report");
        sparkReporter.config().setReportName("OpenCart Functional Testing");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Project", "OpenCart Automation Framework");
        extent.setSystemInfo("Tester", "Manish Chaudhary");
        extent.setSystemInfo("Framework", "Hybrid Framework - Hardcoded Core");
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test Passed Successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // 1. Log the failure and the exception stack trace
        test.get().fail("Test Failed: " + result.getName());
        test.get().fail(result.getThrowable());

        // 2. Capture and attach screenshot dynamically
        try {
            
            WebDriver driver = BasePage.getDriver(); 
            
            if (driver != null) {
                String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                // Attaching as Base64 means the screenshot is embedded directly into the HTML file (no broken image paths!)
                test.get().addScreenCaptureFromBase64String(base64Screenshot, "Failure_Screenshot");
            }
        } catch (Exception e) {
            test.get().warning("Failed to attach screenshot on failure: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("Test Skipped");
        if (result.getThrowable() != null) {
            test.get().skip(result.getThrowable());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }
}