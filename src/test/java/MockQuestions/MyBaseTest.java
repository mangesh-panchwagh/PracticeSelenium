package MockQuestions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MyBaseTest {

	WebDriver driver;
	public void setupBrowser(String browser, String url) {
		
		if(browser.equalsIgnoreCase("chrome"))
			driver = new ChromeDriver();
		else if(browser.equalsIgnoreCase("firefox"))
			driver = new FirefoxDriver();
		else if(browser.equalsIgnoreCase("edge"))
			driver = new EdgeDriver();
		else
		{
			System.out.println("Valid url is not provided. Hence quiting.");
			System.exit(0);
		}
		
		if(url != null) 
			driver.get(url);
		else
			driver.get("about:blank");
	}
	
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}
	
	public void closeTab() {
		driver.close();
	}
	
	public void quiteTab() {
		driver.quit();
	}
	
	public void implicitelyWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
}
