package day46;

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

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;

	public void onStart(ITestContext context) {

		// Generate unique report name using date and time
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());

		String reportName = "TestReport_" + timeStamp + ".html";

		String reportPath = "H:\\Selenium Webdriver\\seleniumwebdriver\\Reports\\" + reportName;

		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

		// ExtentSparkReporter sparkReporter = new ExtentSparkReporter("H:\\Selenium
		// Webdriver\\seleniumwebdriver\\Reports\\myreport.html");
		sparkReporter.config().setTheme(Theme.DARK);
		sparkReporter.config().setDocumentTitle("Automation Test Report");
		sparkReporter.config().setReportName("Functional Test Results");
		// sparkReporter.config().setEncoding("utf-8");

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("OS", System.getProperty("os.name"));
		extent.setSystemInfo("Java Version", System.getProperty("java.version"));
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester Name", "Kiran");
		extent.setSystemInfo("Browser name", "Chrome");
	}

	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.PASS, "Test case passed is:" + result.getName());

	}

	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, "Test case failed is:" + result.getName());
		test.log(Status.FAIL, "Test case failed cause is:" + result.getThrowable());

	}

	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, "Test case skipped is:" + result.getName());

	}

	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
