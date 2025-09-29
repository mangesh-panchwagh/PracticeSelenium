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
import com.aventstack.extentreports.reporter.configuration.ExtentSparkReporterConfig;
import com.aventstack.extentreports.reporter.configuration.Theme;

// P8 - Extent report configuration using Java, JSON and XML | Extent Reports |
/*
Change the theme
Change the report name
Change the document title
Change the date and time stamp format
apply CSS
Run the Javascript
*/
public class Chapter8 {

	public static void main(String[] args) throws Exception {
		
		ExtentReports extentReports = new ExtentReports(); // Like Engine
		File file = new File("report.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file); // This is the reporter object
//		ExtentSparkReporterConfig config = sparkReporter.config();
		
//		config.setTheme(Theme.DARK);
//		config.setReportName("Report name");
//		config.setDocumentTitle("Doc Title");
//		config.setTimeStampFormat("dd-MM-yyyy hh:mm:ss");
//		config.setCss(".badge-primary{background-color:#e92414}");
//		config.setJs("document.getElementsByClassName('logo')[0].style.display='none'");
		
		// For JSON File Load
		//sparkReporter.loadJSONConfig(new File("./src/test/resources/extent-reports-config.json"));
		
		// For XML File Load
		sparkReporter.loadXMLConfig(new File("./src/test/resources/extent-reports-config.xml"));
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
		 
		extentReports.flush();
		Desktop.getDesktop().browse(new File("report.html").toURI());
	}
}
