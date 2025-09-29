package extentReportNew;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
// P4 - Understand the log levels in extent reports | Extent Reports |
public class Chapter4 {

	public static void main(String[] args) throws Exception {
		ExtentReports extentReports = new ExtentReports();
		File file = new File("reportNew.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);		 
		//ExtentSparkReporter sparkReporter = new ExtentSparkReporter("E:\\Mangesh\\eclipse-workspace\\PracticeSelenium\\reportNew.html");
		extentReports.attachReporter(sparkReporter);
		
		/*
		ExtentTest test1 = extentReports.createTest("Test1");
		test1.pass("This is pass");
		*/
		// Use Method chaining
		extentReports
			.createTest("Test1")
			.log(Status.INFO, "info1")
			.log(Status.INFO, "info2")
			.log(Status.INFO, "info3")
			.log(Status.PASS, "pass")
			.log(Status.WARNING, "warning")
			.log(Status.WARNING, "warning")
			.log(Status.SKIP, "skip")
			.log(Status.FAIL, "fail")
			.log(Status.FAIL, "fail");
		
//		ORDER : 
//		FAIL
//		SKIP
//		WARNING
//		PASS
//		INFO
		// log events will decide test status
		// Don't use all the log messages.
		// when ever you want to fail test case, use fail status
		// when ever you want to skip test case, use skip status
		// when ever you want to show warning, use warning.
		// For all other use info, for loggin info. i.e user navigated, clicked etc.
		// If you add all the log events in any order ,you test always fail. So use log events 
		// that are actually needed for test.
		
		extentReports.flush();
		Desktop.getDesktop().browse(new File("reportNew.html").toURI());
	}
}
