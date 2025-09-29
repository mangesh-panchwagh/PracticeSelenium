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

// P10 - Remove/Change the order of the tabs in Extent reports | Extent Reports |
/*
You can change the order of tabs and remove some of them. 
Removing means you add only those are required by you unadded tabs will not be visible
*/
public class Chapter10 {

	public static void main(String[] args) throws Exception {
		
		ExtentReports extentReports = new ExtentReports(); // Like Engine
		File file = new File("report.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file); // This is the reporter object
		sparkReporter.viewConfigurer().viewOrder().as(new ViewName[] {
				ViewName.DASHBOARD,
				ViewName.TEST,
				ViewName.EXCEPTION,
				ViewName.DEVICE,
				ViewName.CATEGORY
				
		}).apply();
		extentReports.attachReporter(sparkReporter);
		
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
		 .fail("This is a fail test");
		
		extentReports
		 .createTest("Test4","Test desc")
		 .assignAuthor("John")
		 .assignAuthor("Reebeca")
		 .assignCategory("Smoke")
		 .assignCategory("Regression")
		 .assignDevice("Chrome 129")
		 .assignDevice("Chrome 131")
		 .pass("This is a passed test");
		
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
		Desktop.getDesktop().browse(new File("report.html").toURI());
	}
}
