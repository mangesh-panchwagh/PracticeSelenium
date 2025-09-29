package extentReport;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Utils {

	public static void CaptureScreenshot(WebDriver driver, String fileName) throws Exception {

		// For capturing the screenshot we need path and driver instance
		TakesScreenshot ts = (TakesScreenshot)driver;
		File file = ts.getScreenshotAs(OutputType.FILE);	
		FileUtils.copyFile(file, new File ("./Screenshots/" + fileName));
	}
}
