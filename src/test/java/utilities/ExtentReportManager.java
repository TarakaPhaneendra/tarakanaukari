package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import basetest.BaseTest;

public class ExtentReportManager  implements ITestListener {
ExtentReports extent;
ExtentTest test;
ExtentSparkReporter sparkreporter;

@Override
public void onStart(ITestContext testcontext) {
	String timestamp = new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss").format(new Date());
	sparkreporter = new ExtentSparkReporter(".//reports//"+"Execution Report_"+timestamp+".html");
	sparkreporter.config().setDocumentTitle("Automation Execution Report");
	sparkreporter.config().setReportName("Regression Testing");
	sparkreporter.config().setTheme(Theme.STANDARD);
	
	extent = new ExtentReports();
	extent.attachReporter(sparkreporter);
	extent.setSystemInfo("Application Name", "Amazon");
	extent.setSystemInfo("Functionality", "Search");
	extent.setSystemInfo("username", System.getProperty("user.name"));
	extent.setSystemInfo("Browser", testcontext.getCurrentXmlTest().getParameter("browser"));
	extent.setSystemInfo("Groups",testcontext.getCurrentXmlTest().getIncludedGroups().toString());
}


@Override
public void onTestSuccess(ITestResult result) {
	test = extent.createTest(result.getTestClass().getName());
	test.assignCategory(result.getMethod().getGroups());
test.log(Status.PASS,result.getMethod().getMethodName()+"executed successfully");
}

@Override
public void onTestFailure(ITestResult result) {
	test = extent.createTest(result.getTestClass().getName());
	test.assignCategory(result.getMethod().getGroups());
	test.log(Status.FAIL, result.getTestName()+"executed failed");
	

	String imagePath = new BaseTest().captureScreen(result.getName());
	try {
		test.addScreenCaptureFromPath(imagePath);
	} catch (Exception e) {
		e.printStackTrace();
	}
}
@Override
public void onTestSkipped(ITestResult result) {
	test = extent.createTest(result.getTestClass().getName());
	test.assignCategory(result.getMethod().getGroups());
	test.log(Status.SKIP,result.getTestName()+"execution skipped");
	test.log(Status.INFO,result.getThrowable().getMessage());
}

@Override
public void onFinish(ITestContext context) {
	extent.flush();
}





}
