package extentReport;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.model.Author;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.ViewName;

// P11 - Generate the extent report for only failed or skipped or passed tests | Extent Reports |
/*
You can generate multiple reports with each type of test case
To generate any report what we are using, we are using spark reporter.
Every sparkReporter instance will going to generate one report for you  
I want to create multiple instances of  sparkReporter.
So for every report generation we are going to create one spark reporter instance.
So If you want multiple reports, you need to initialize ,multiple sparkReporter instances.
 # Apply status based on status filter
 #. We need to open all reports
*/
public class Chapter11 {

	public static void main(String[] args) throws Exception {
		
		ExtentReports extentReports = new ExtentReports(); // Like Engine
		File file = new File("report.html");
		ExtentSparkReporter sparkReporter_all = new ExtentSparkReporter("AllTests.html");
		
		ExtentSparkReporter sparkReporter_failed = new ExtentSparkReporter("FailedTests.html");
		// Filter test case while generation of report itself.
		sparkReporter_failed.filter().statusFilter().as(new Status[] {Status.FAIL}).apply();
		
		ExtentSparkReporter sparkReporter_skipAndWarning = new ExtentSparkReporter("SkipAndWarningTests.html");
		sparkReporter_skipAndWarning.filter().statusFilter().as(new Status[] {
				Status.SKIP,
				Status.WARNING
		}).apply();
		
		extentReports.attachReporter(sparkReporter_all,sparkReporter_failed,sparkReporter_skipAndWarning);
		
		extentReports
		 .createTest("Test1","Test desc")
		 .assignAuthor("Mangesh")
		 .assignCategory("Smoke")
		 .assignDevice("Chrome 131")
		 .pass("This is a pass test");
		
		extentReports
		 .createTest("Test2","Test desc")
		 .assignAuthor("John")
		 .assignCategory("Sanity")
		 .assignDevice("Edge 131")
		 .fail("This is a fail test");
		
		extentReports
		 .createTest("Test3","Test desc")
		 .assignDevice("Firefox 131")
		 .assignCategory("Regression")
		 .skip("This is a skipped test");
		
		extentReports
		 .createTest("Test4","Test desc")
		 .assignAuthor("John")
		 .assignAuthor("Reebeca")
		 .assignCategory("Smoke")
		 .assignCategory("Regression")
		 .assignDevice("Chrome 129")
		 .assignDevice("Chrome 131")
		 .warning("This is a warning test");
		
		extentReports
		 .createTest("Test5","Test desc")
		 .assignAuthor("John","Mangesh","Jeevan")
		 .assignCategory("Smoke","Regression","Sanity")
		 .assignDevice("Chrome 129","Chrome 131","Firefox 120")
		 .pass("This is a passed test");
		
		extentReports
		 .createTest("Test6","Test desc")
		 .assignAuthor(new String []{"John","Reebeca","Jeevan"})
		 .assignCategory(new String []{"Smoke","Sanity"})
		 .assignDevice(new String []{"Chrome 129","Chrome 131","Firefox 120"})
		 .pass("This is a passed test");
		 
		Throwable t = new RuntimeException("This is a custom exception");
		extentReports
		.createTest("Exception Test2")
		.fail(t);
		
		extentReports.flush();
		Desktop.getDesktop().browse(new File("AllTests.html").toURI());
		Desktop.getDesktop().browse(new File("FailedTests.html").toURI());
		Desktop.getDesktop().browse(new File("SkipAndWarningTests.html").toURI());
	}
}
