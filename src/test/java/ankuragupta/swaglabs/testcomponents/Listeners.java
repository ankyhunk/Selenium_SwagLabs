package ankuragupta.swaglabs.testcomponents;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class Listeners extends BaseTest implements ITestListener{
	ExtentReports extent = ExtentReporterNG.getReportObject();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	
	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		extentTest.set(extent.createTest(result.getMethod().getMethodName()));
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
		extentTest.get().fail(result.getThrowable());
		WebDriver failedDriver = ((BaseTest) result.getInstance()).driver;
		try {
			String name = result.getMethod().getMethodName() + "_" + System.currentTimeMillis();
			getScreenshot(name, failedDriver);
			extentTest.get().addScreenCaptureFromPath(name + ".png");
		}catch(Exception e) {
			extentTest.get().info("Screenshot not available");
		}
		extentTest.remove();
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// a test skipped because of a failed dependency never started, so it has no entry yet
		extentTest.get().log(Status.SKIP, "Test Skipped");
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
