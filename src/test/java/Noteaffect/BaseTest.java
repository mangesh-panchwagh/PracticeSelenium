package Noteaffect;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class BaseTest {

	public static WebDriver driver;
	
	ChromeOptions options = new ChromeOptions();
	FirefoxOptions optionsfx = new FirefoxOptions();
	EdgeOptions optoinsed = new EdgeOptions();
	
	
	public void setupBrowser(String browser, String url) {
	//	options.addArguments("--headless");
		if(browser.equalsIgnoreCase("chrome"))
			driver = new ChromeDriver();
		else if(browser.equalsIgnoreCase("firefox"))
			driver = new FirefoxDriver();
		else if(browser.equalsIgnoreCase("edge"))
			driver = new EdgeDriver();
		else {
			System.out.println("Valid browser was not provided. Hence quiting.");
			System.exit(0);
		}
		
		if(url!="") {
			driver.get(url);
		}else {
			driver.get("about:blank");
		}
	}
	
	public void mximizeWindow() {
		driver.manage().window().maximize();
	}
	
	public void impiciteltWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	public void closeTab() {
		driver.close();
	}
	
	public void quitTab() {
		driver.quit();
	}
	
	public WebDriver getBrowserDriver() {
		return driver;
	}
	
}
