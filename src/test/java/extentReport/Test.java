package extentReport;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test {

	public static void main(String[] args) {
		// get browser version
		/*
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		Capabilities capabilitis = ((RemoteWebDriver) driver).getCapabilities();
		System.out.println(capabilitis.getBrowserName());
		System.out.println(capabilitis.getBrowserVersion());
		driver.quit();
		*/
		//System.getProperties().list(System.out);
		
		System.out.println(System.getProperty("os.name"));
		System.out.println("Java " + System.getProperty("java.version"));
		
	}
}
