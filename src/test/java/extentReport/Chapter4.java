package extentReport;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Author;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

// P4 - Understand the log levels in extent reports | Extent Reports |
// Fail, Skip, Warning, Pass, info

public class Chapter4 {

	public static void main(String[] args) throws Exception {
		
		ExtentReports extentReports = new ExtentReports(); // Like Engine
		File file = new File("report.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file); // This is the reporter object
		// When you create reporter object, you need to attach reporter to engine
		extentReports.attachReporter(sparkReporter);
		
		/*
		ExtentTest test1 = extentReports.createTest("Test 1");
		test1.pass("This is Pass");
		*/
		
		// Use Method chaining
		extentReports
		 .createTest("Test 1")
		 .log(Status.INFO, "INFO 1")
		 .log(Status.INFO, "INFO 2")
		 .log(Status.INFO, "INFO 3")
		 .log(Status.PASS, "PASS")
		 .log(Status.WARNING, "WARNING 1")
		 .log(Status.WARNING, "WARNING 2")
		 .log(Status.SKIP, "SKIP 1")
		 .log(Status.FAIL, "FAIL 1")
		 .log(Status.PASS, "PASS 2");

//		OEDER : 
//		FAIL
//		SKIP
//		WARNING
//		PASS
//		INFO
		
		extentReports.flush();
		Desktop.getDesktop().browse(new File("report.html").toURI());
	}
}
