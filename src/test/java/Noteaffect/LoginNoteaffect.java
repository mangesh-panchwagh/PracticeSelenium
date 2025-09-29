package Noteaffect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginNoteaffect {

	WebDriver driver;
	
//	@FindBy(id="Email")
	WebElement email = driver.findElement(By.id("Email"));
	
	//@FindBy(id="Password")
	WebElement pass = driver.findElement(By.id("Password"));
	
	//@FindBy(tagName="button")
	WebElement loginBtn = driver.findElement(By.id("button"));
	
	public LoginNoteaffect(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void enteruserName(String username) {
		
		email.sendKeys(username);
	}
	
	public void enterPassword(String password) {
		
		pass.sendKeys(password);
	}
	
	public void enterLogin() {
		loginBtn.click();
	}
	
	public void loginNoteAffect(String username, String password) {
		enteruserName(username);
		enterPassword(password);
		enterLogin();
	}
}
