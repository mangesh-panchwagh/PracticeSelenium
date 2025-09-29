package MockQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Noteaffect.BaseTest;

public class CSSSelector extends BaseTest{
	WebElement cssEmail;
	public void cssMethod() {
		
		
		//driver.findElement(By.cssSelector("input#Email"));
		//cssEmail = driver.findElement(By.cssSelector("input#Email.form-control"));
		//cssEmail = driver.findElement(By.cssSelector(("input[id=Email].form-control")));
		cssEmail = driver.findElement(By.cssSelector("input[id^=Ema]"));
		cssEmail.sendKeys("mangesh013@gmail.com");
		

	}
	
	public static void main(String[] args) {
		
		CSSSelector obj = new CSSSelector();
		obj.setupBrowser("chrome", "https://eventtest.noteaffect.com/");
		obj.mximizeWindow();
		obj.impiciteltWait();
		obj.cssMethod();
		
	}
}
