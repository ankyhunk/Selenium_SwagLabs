package TestComponents;

import java.util.concurrent.atomic.AtomicInteger;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ankuragupta.swaglabs.data.PurchaseOrder;
import ankuragupta.swaglabs.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener{
	ExtentReports extent = ExtentReporterNG.getReportObject();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	AtomicInteger screenshotCount = new AtomicInteger();

	// e.g. "submitOrder - Sauce Labs Backpack"
	private String getTestName(ITestResult result) {
		String name = result.getMethod().getMethodName();
		for (Object parameter : result.getParameters()) {
			if (parameter instanceof PurchaseOrder) {
				name += " - " + String.join(", ", ((PurchaseOrder) parameter).getProductName());
			}
		}
		return name;
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		extentTest.set(extent.createTest(getTestName(result)));
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		extentTest.get().log(Status.PASS, "Test Passed");
		extentTest.remove();
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		// a test that could not start (e.g. missing data provider) has no entry or browser yet
		boolean started = extentTest.get() != null;
		if (!started) {
			onTestStart(result);
		}
		extentTest.get().fail(result.getThrowable());
		if (started) {
			try {
				WebDriver failedDriver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
						.get(result.getInstance());
				// the number keeps every failure's screenshot separate
				String fileName = getTestName(result).replaceAll("[^a-zA-Z0-9]+", "_") + "_" + screenshotCount.incrementAndGet();
				getScreenshot(fileName, failedDriver);
				extentTest.get().addScreenCaptureFromPath(fileName + ".png", getTestName(result));
			} catch (Exception e) {
				// a screenshot problem must never stop the run
				extentTest.get().info("Screenshot not available");
			}
		}
		extentTest.remove();
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// a test skipped because of a failed dependency never started, so it has no entry yet
		if (extentTest.get() == null) {
			onTestStart(result);
		}
		if (result.getThrowable() != null) {
			extentTest.get().skip(result.getThrowable());
		} else {
			extentTest.get().log(Status.SKIP, "Test Skipped");
		}
		extentTest.remove();
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		extent.flush();
	}

}
