package extentReportNew;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Chapter3 {

	public static void main(String[] args) throws Exception {
		ExtentReports extentReports = new ExtentReports();
		File file = new File("reportNew.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
		
		//ExtentSparkReporter sparkReporter = new ExtentSparkReporter("E:\\Mangesh\\eclipse-workspace\\PracticeSelenium\\reportNew.html");
		extentReports.attachReporter(sparkReporter);
		
		ExtentTest test1 = extentReports.createTest("Test1");
		test1.pass("This is pass");
		
		ExtentTest test2 = extentReports.createTest("Test2");
		test2.log(Status.FAIL, "This is fail");
		
		//extentReports.createTest("Test3").log(Status.SKIP, "This is Skipeed");
		extentReports.createTest("Test3").warning("This is warning");
		
		
		extentReports.flush();
		Desktop.getDesktop().browse(new File("reportNew.html").toURI());
	}
}
