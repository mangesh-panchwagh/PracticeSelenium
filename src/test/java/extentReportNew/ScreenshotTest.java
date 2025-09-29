package extentReportNew;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.sun.org.apache.xml.internal.security.utils.Base64;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScreenshotTest {

	public static void main(String[] args) throws Exception {
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.w3schools.com/");
		Utils.captureScreenshot(driver, "Img.png");
		
		driver.findElement(By.xpath("//a[@id='navbtn_exercises']")).click();
		Utils.captureScreenshot(driver, "Img2.png");
		
//		TakesScreenshot ts = (TakesScreenshot)driver;
//		File file = ts.getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(file, new File("./Screenshots/Image1.png"));
		
//		String base64code = ts.getScreenshotAs(OutputType.BASE64);
//		byte[] byteArr = Base64.getDecoder().decode(base64code);
//		FileOutputStream fos = new FileOutputStream(new File("./Screenshots/Image2.jpg"));
		
//		byte[] byteArr = ts.getScreenshotAs(OutputType.BYTES);
//		FileOutputStream fos = new FileOutputStream(new File("./Screenshots/Image3.jpg"));
//		fos.write(byteArr);
//		fos.close();
		driver.quit();
	}
}
