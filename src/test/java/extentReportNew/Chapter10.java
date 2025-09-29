package extentReportNew;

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
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.ViewName;

import io.opentelemetry.sdk.metrics.View;

// P10 - Remove/Change the order of the tabs in Extent reports | Extent Reports |
public class Chapter10 {

	public static void main(String[] args) throws Exception {
		ExtentReports extentReports = new ExtentReports();
		File file = new File("reportNew.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);	
		
		extentReports.attachReporter(sparkReporter);
		
		sparkReporter.viewConfigurer().viewOrder().as(new ViewName[] {
				
				ViewName.DASHBOARD,
				ViewName.TEST,
				ViewName.EXCEPTION,
				ViewName.DEVICE,
				ViewName.CATEGORY
				
				
		}).apply();
		
		extentReports
		.createTest("Test1","Test desc")
		.assignAuthor("Mangesh")
		.assignCategory("Smoke")
		.assignDevice("Chrome")
		.pass("Tihs is a pass test");
		
		extentReports
		.createTest("Test2","Test desc")
		.assignAuthor("John")
		.assignCategory("Sanity")
		.assignDevice("Edge")
		.fail("Tihs is a fail test");
		
		extentReports
		 .createTest("Test3","Test desc")
		 .assignAuthor("Mangesh")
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
		
		Throwable t= new RuntimeException("This is a custom exception");
		extentReports
		.createTest("Exception Test2")
		.fail(t);
		
		extentReports.flush();
		Desktop.getDesktop().browse(new File("reportNew.html").toURI());
	}
}
