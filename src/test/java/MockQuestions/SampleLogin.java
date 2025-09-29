package MockQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleLogin extends MyBaseTest {

	
	public void login() {
		WebElement email = driver.findElement(By.cssSelector(".form-control#Email"));
		WebElement pass = driver.findElement(By.cssSelector(".form-control#Password"));
		WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
		
		email.sendKeys("mangesh013@gmail.com");
		pass.sendKeys("Pass123!");
		loginBtn.click();
	}
	
	public static void main(String[] args) {
			
		SampleLogin obj = new SampleLogin();
		obj.setupBrowser("chrome", "https://eventtest.noteaffect.com/");
		obj.maximizeWindow();
		obj.implicitelyWait();
		obj.login();
		
		
		/*
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://eventtest.noteaffect.com/");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input[id=Email]")).sendKeys("mangesh013@gmail.com");
		driver.findElement(By.cssSelector(".form-control#Password")).sendKeys("Pass123!");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		*/
	}
}
