package extentReportNew;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

// P6 - Attach screenshots to the extent reports | Extent Reports |

public class Chapter6 {

	static WebDriver driver;
	public static void main(String[] args) throws Exception {
		ExtentReports extentReports = new ExtentReports();
		File file = new File("reportNew.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);		 
		extentReports.attachReporter(sparkReporter);

		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		String base64Code = captureScreenshot();
		String path = captureScreenshot("Google.jpg");
		
		// Test Level screenshot
	
		extentReports
		.createTest("Screenshot Test 1","This is for attaching the screenshot to the test at test level")
		.info("This is info msg")
		.addScreenCaptureFromBase64String(base64Code);
		
		extentReports
		.createTest("Screenshot Test 2","This is for attaching the screenshot to the test at test level")
		.info("This is info msg")
		.addScreenCaptureFromBase64String(base64Code,"Google homepage");
		
		extentReports
		.createTest("Screenshot Test 3","This is for attaching the screenshot to the test at test level")
		.info("This is info msg")
		.addScreenCaptureFromBase64String(base64Code,"Google homepage 1")
		.addScreenCaptureFromBase64String(base64Code,"Google homepage 2 ")
		.addScreenCaptureFromBase64String(base64Code,"Google homepage 3 ")
		.addScreenCaptureFromBase64String(base64Code,"Google homepage 4");
		
		
		extentReports
		.createTest("Screenshot Test 4","This is for attaching the screenshot to the test at test level")
		.info("This is info msg")
		.addScreenCaptureFromPath(path);
		
		extentReports
		.createTest("Screenshot Test 5","This is for attaching the screenshot to the test at test level")
		.info("This is info msg")
		.addScreenCaptureFromPath(path,"Google homepage");
		
		extentReports.createTest("Screenshot Test 6","This is for attaching the screenshot to the test at test level")
		.info("This is info msg")
		.addScreenCaptureFromPath(path,"Google homepage 1")
		.addScreenCaptureFromPath(path,"Google homepage 2")
		.addScreenCaptureFromPath(path,"Google homepage 3")
		.addScreenCaptureFromPath(path,"Google homepage 4")
		.addScreenCaptureFromPath(path,"Google homepage 5");
		
		// Log Level Screenshot (For every log event we can attach screenshot)
		extentReports.createTest("Screenshot Test 7", "This is for attaching the screenshot to the test at Log level")
		.info("This is a info msg")
		.fail(MediaEntityBuilder.createScreenCaptureFromBase64String(base64Code).build())
		.fail(MediaEntityBuilder.createScreenCaptureFromBase64String(base64Code,"Google homepage").build());
		
		extentReports.createTest("Screenshot Test 8", "This is for attaching the screenshot to the test at Log level")
		.info("This is a info msg")
		.fail(MediaEntityBuilder.createScreenCaptureFromPath(path).build())
		.fail(MediaEntityBuilder.createScreenCaptureFromPath(path,"Google homepage").build());
		
		extentReports.createTest("Screenshot Test 9", "This is for attaching the screenshot to the test at Log level")
		.info("This is a info msg")
		.fail("This is a info msg", MediaEntityBuilder.createScreenCaptureFromBase64String(base64Code).build())
		.fail("This is a info msg", MediaEntityBuilder.createScreenCaptureFromBase64String(base64Code,"Google homepage").build());
		
		extentReports.createTest("Screenshot Test 10", "This is for attaching the screenshot to the test at Log level")
		.info("This is a info msg")
		.fail("This is a info msg", MediaEntityBuilder.createScreenCaptureFromPath(path).build())
		.fail("This is a info msg", MediaEntityBuilder.createScreenCaptureFromPath(path,"Google homepage").build());
		
		
		Throwable t = new Throwable("This is a throwable exception");
		extentReports.createTest("Screenshot Test 11", "This is for attaching the screenshot to the test at Log level")
		.info("This is a info msg")
		.fail(t, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Code).build())
		.fail(t, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Code,"Google homepage").build());
		
		extentReports.createTest("Screenshot Test 12", "This is for attaching the screenshot to the test at Log level")
		.info("This is a info msg")
		.fail(t, MediaEntityBuilder.createScreenCaptureFromPath(path).build())
		.fail(t, MediaEntityBuilder.createScreenCaptureFromPath(path,"Google homepage").build());
		
		extentReports.flush();
		driver.close();
		Desktop.getDesktop().browse(new File("reportNew.html").toURI());
	}
	
	// Capturing screenshot storing in base64 and returning to the method. Not storing screenshot here
	public static String captureScreenshot() {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		String base64Code = ts.getScreenshotAs(OutputType.BASE64);
		System.out.println("Screenshot saved successfully.");
		return base64Code;
	}

	// Capture screenshot and store into local machine and return path 
	public static String captureScreenshot(String fileName) {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
		File destFile = new File("./Screenshots/" + fileName);
		try {
			FileUtils.copyFile(sourceFile, destFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Screenshot saved successfully.");
		return destFile.getAbsolutePath();
	}
	
	
} 
