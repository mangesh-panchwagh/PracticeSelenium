package Grid;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class SeleniumGrid {

	
	
	public static void main(String[] args) throws MalformedURLException {
		String browserName = "chrome";
		
		String huburl = "http://localhost:4444";
		
		
		DesiredCapabilities cap = new DesiredCapabilities();
		cap.setPlatform(Platform.WIN11);
		cap.setBrowserName(browserName);
		
		WebDriver driver = new RemoteWebDriver(new URL(huburl), cap);
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());
		driver.findElement(By.name("q")).sendKeys("Note Affect");
		
		
		//driver.quit();
	}
}
