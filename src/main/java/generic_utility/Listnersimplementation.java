package generic_utility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Listnersimplementation implements ITestListener {
	javautility jutil = new javautility();
	String  datTimeStamp = jutil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");
	ExtentReports reports;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodname = result.getMethod().getMethodName();
		System.out.println(methodname+"on test start executed");
		//logging in the method name to the report.
		 test = reports.createTest(methodname);
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname = result.getMethod().getMethodName();
		System.out.println(methodname+"on test success executed");
		//logging in the method name status pass to the report
		test.log(Status.PASS, methodname+"--successfully executed");
		
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String MethodName = result.getMethod().getMethodName();
		System.out.println(MethodName+"-->On Test Failure Executed");
		
		//logging in to the method to display fail in the report
		
		test.log(Status.FAIL, MethodName+"--failed");
		test.log(Status.INFO, result.getThrowable());
		
		
		
		//creating screenshot if the test fails
		String screenshotName = MethodName+"--"+datTimeStamp;
		
		Selniumutility sutil = new Selniumutility();
		try {
			String path=sutil.WebpageScreenshot(BASECLASS.sdriver, screenshotName);
			//attaching the screenshot of the failed test to the report
			test.addScreenCaptureFromPath(path);
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodname = result.getMethod().getMethodName();
		System.out.println(methodname+"on test skipped executed");
		
		
		//logging in to the method to display skip in the report
		test.log(Status.SKIP, methodname+"testcase skipped");
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		String methodname = result.getMethod().getMethodName();
		System.out.println(methodname+"onTestFailedButWithinSuccessPercentage executed");
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		String methodname = result.getMethod().getMethodName();
		System.out.println(methodname+"onTestFailedWithTimeout executed");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("on  suite start  executed");
		
		
		//configure the extent report
		ExtentSparkReporter reporter= new ExtentSparkReporter(".\\ExtentReport\\report-"+datTimeStamp+".html");
		reporter.config().setDocumentTitle("Extent Report");
		reporter.config().setReportName("Vtiger Report");
		reporter.config().setTheme(Theme.DARK);
		
		
		//generate an empty report
		reports= new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("string url", "http://localhost:8888");
		reports.setSystemInfo("browser", "chrome");
		reports.setSystemInfo("paltform", "windows");
		reports.setSystemInfo("testengineer", "Vignesh");
		
	
		
		
		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("on suite finish executed");
		reports.flush();
	}
	
	
	
	

}
