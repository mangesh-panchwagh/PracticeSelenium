package Tests;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Test;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

// P28 - Extent reports integration with TestNG (using Annotations) | TestNG |

// Extent report integration with selenium, java and testing

public class BaseTest {
	
	public static WebDriver driver;
	public static ExtentReports extentReports;
	public static ExtentTest extentTest;
	
	
	
	@Parameters("browserName")
	@BeforeTest
	public void setup(ITestContext context, @Optional ("chrome")String browserName) {
//		WebDriverManager.chromedriver().setup();
//		driver = new ChromeDriver();
//		driver.manage().window().maximize();
		
		if(browserName.equalsIgnoreCase("chrome"))
			driver = new ChromeDriver();
		else if(browserName.equalsIgnoreCase("firefox"))
			driver = new FirefoxDriver();
		else if(browserName.equalsIgnoreCase("edge"))
			driver = new EdgeDriver();
		else {
			System.out.println("Valid browser was not provide. Hence quiting");
			System.exit(0);
		}
		driver.manage().window().maximize();
		Capabilities capabilities = ((RemoteWebDriver)driver).getCapabilities();
		String device = capabilities.getBrowserName() + " " + capabilities.getBrowserVersion();
		String author = context.getCurrentXmlTest().getParameter("author");
		
 		extentTest = extentReports.createTest(context.getName());
 		extentTest.assignAuthor(author);
 		extentTest.assignDevice(device);
	}
	
	@AfterTest
	public void tearDown() {
		//driver.quit();
	}
	
	public String captureScreenshot(String fileName) throws Exception {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
		File destFile = new File("./Screenshots/" + fileName);
		try {
			FileUtils.copyFile(sourceFile, destFile);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Screenshot saved successfully.");
		return destFile.getAbsolutePath();
	}
	
	@BeforeSuite
	public void initializeExtendReports() {
		ExtentSparkReporter sparkReporter_all = new ExtentSparkReporter("AllTests.html");
		sparkReporter_all.config().setReportName("All Test report");
		
		
		ExtentSparkReporter sparkReporter_failed = new ExtentSparkReporter("FailedTests.html");
		sparkReporter_failed.filter().statusFilter().as(new Status[] {Status.FAIL}).apply();
		//sparkReporter_failed.filter().statusFilter().as(null);
		sparkReporter_failed.config().setReportName("Failure report");
		
		extentReports = new ExtentReports();
		extentReports.attachReporter(sparkReporter_all,sparkReporter_failed);
		
		extentReports.setSystemInfo("OS", System.getProperty("os.name"));
		extentReports.setSystemInfo("Java Vesion", System.getProperty("java.version"));

	}
	
	@AfterSuite
	public void generateExtentReport() throws Exception {
		extentReports.flush();
		Desktop.getDesktop().browse(new File("AllTests.html").toURI());
		Desktop.getDesktop().browse(new File("FailedTests.html").toURI());
	}
	
	@AfterMethod
	public void checkStatus(Method m, ITestResult result) throws Exception {
		if(result.getStatus() == ITestResult.FAILURE) {
			String screenshotPath = null;
			screenshotPath = captureScreenshot(result.getTestContext().getName() + " " + result.getMethod().getMethodName()+".jpg");
			extentTest.addScreenCaptureFromPath(screenshotPath);
			extentTest.fail(result.getThrowable());
			extentTest.fail(m.getName() + " is failed");
			
		}else if(result.getStatus() == ITestResult.SUCCESS){
			extentTest.pass(m.getName() + " is passed");
		}
		//extentTest.assignCategory(m.getAnnotation(Test.class).groups());
		
		
	}
	
	public void implicitelyWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

}
