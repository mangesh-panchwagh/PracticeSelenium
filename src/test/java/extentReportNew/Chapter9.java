package extentReportNew;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.ExtentSparkReporterConfig;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

// P9 - Add the system/environment information to extent reports | Extent Reports |
public class Chapter9 {

	public static void main(String[] args) throws Exception {
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		Capabilities capabilities = ((RemoteWebDriver)driver).getCapabilities();
		
		ExtentReports extentReports = new ExtentReports();
		File file = new File("reportNew.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);		 
		//ExtentSparkReporter sparkReporter = new ExtentSparkReporter("E:\\Mangesh\\eclipse-workspace\\PracticeSelenium\\reportNew.html");
		
		ExtentSparkReporterConfig config = sparkReporter.config();
		
		config.setTheme(Theme.STANDARD);
		config.setReportName("Report Name");
		config.setDocumentTitle("Doc Title");
		config.setTimeStampFormat("dd-MM-yyyy hh:mm:ss");
		config.setCss(".badge-primary {background-color: #dc4719");
		config.setJs("document.getElementsByClassName(\"logo\")[0].style.display='none'");
		
		
		extentReports.setSystemInfo("OS", System.getProperty("os.name"));
		extentReports.setSystemInfo("Java version", System.getProperty("java.version"));
		extentReports.setSystemInfo("Browser", capabilities.getBrowserName() + " "+ capabilities.getBrowserVersion());
		extentReports.setSystemInfo("APP URL", "www.hyrtutorials.com");
		extentReports.setSystemInfo("Username", "mangesh013@gmail.com");
		extentReports.setSystemInfo("Password", "12345");
		
		
		
		// For JSON File Load
		//sparkReporter.loadJSONConfig(new File ("./src/test/resources/extent-reports-config.json"));
		
		// For XML File Load
		//sparkReporter.loadXMLConfig(new File("./src/test/resources/extent-reports-config.xml"));
		
		extentReports.attachReporter(sparkReporter);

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
		
		extentReports.flush();
		driver.quit();
		Desktop.getDesktop().browse(new File("reportNew.html").toURI());
	}
}
