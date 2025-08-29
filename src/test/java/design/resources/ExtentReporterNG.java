package design.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	public static ExtentReports getReportObject()
	{
		String path = System.getProperty("user.dir")+"//reports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		// Now to set name of our generated report
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		// ExtentReports is used to driver all execution reports
		// It is responsible to create and consolidate all test execution
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		// Now to add tester name
		extent.setSystemInfo("Tester", "Aman Rawat");
		return extent;
	}

}
