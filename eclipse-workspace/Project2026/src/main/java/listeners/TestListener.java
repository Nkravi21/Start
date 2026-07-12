package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import reports.ExtentManager;

import utilities.ScreenshotUtils;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {

        ExtentManager.getExtentReport();

    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentManager.getExtentReport()
                .createTest(result.getMethod().getMethodName());

    }

    @Override
    public void onTestSuccess(ITestResult result) {

        String path =
                ScreenshotUtils.captureScreenshot(result.getName());

        ExtentManager.getExtentReport()
                .createTest(result.getMethod().getMethodName())
                .log(Status.PASS, "Test Passed",
                        MediaEntityBuilder
                                .createScreenCaptureFromPath(path)
                                .build());

    }

    @Override
    public void onTestFailure(ITestResult result) {

        String path =
                ScreenshotUtils.captureScreenshot(result.getName());

        ExtentManager.getExtentReport()
                .createTest(result.getMethod().getMethodName())
                .fail(result.getThrowable(),
                        MediaEntityBuilder
                                .createScreenCaptureFromPath(path)
                                .build());

    }

    @Override
    public void onTestSkipped(ITestResult result) {

        String path =
                ScreenshotUtils.captureScreenshot(result.getName());

        ExtentManager.getExtentReport()
                .createTest(result.getMethod().getMethodName())
                .skip("Test Skipped",
                        MediaEntityBuilder
                                .createScreenCaptureFromPath(path)
                                .build());

    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentManager.getExtentReport().flush();

    }

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

}