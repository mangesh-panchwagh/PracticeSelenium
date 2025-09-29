package Noteaffect;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ActionsExNoteAffect extends BaseTest {

	public void loginNoteAffect(String username, String password) {
		
		WebElement email = driver.findElement(By.id("Email"));
		WebElement pass = driver.findElement(By.id("Password"));
		WebElement loginBtn = driver.findElement(By.tagName("button"));
		
		email.sendKeys(username);
		pass.sendKeys(password);
		loginBtn.click();
	}
	
	public void amazonExample() {
		
		WebElement navIcon = driver.findElement(By.xpath("//span[text()='Account & Lists']/span"));
		Actions act = new Actions(driver);
		act.moveToElement(navIcon).build().perform();
		
		driver.findElement(By.partialLinkText("Create a Wish List")).click();
	}
	
	public void MoveToElement() {
		
		// Moves the mouse to a specified element (e.g., to hover over it).
		
		WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//button[contains(text(),'Admin Tools')]")));
		
		WebElement element = driver.findElement(By.xpath("//button[contains(text(),'Admin Tools')]"));
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	public void clickElement() {
		
		// Clicks on an element.
		WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//button[contains(text(),'Admin Tools')]")));
		
		WebElement element = driver.findElement(By.xpath("//button[contains(text(),'Admin Tools')]"));
		Actions act = new Actions(driver);
		act.click(element).perform();
	}
	
	public void contextClick() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//button[contains(text(),'Admin Tools')]")));
		
		// Performs a right-click (context click) on an element.
		WebElement element = driver.findElement(By.xpath("//button[contains(text(),'Admin Tools')]"));
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}
	
	public void doubleClick() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//button[contains(text(),'Admin Tools')]")));
		
		// Performs a double-click on an element.
		WebElement element = driver.findElement(By.xpath("//button[contains(text(),'Admin Tools')]"));
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}
	public static void main(String[] args) throws Exception {
		
		ActionsExNoteAffect o = new ActionsExNoteAffect();
		//o.setupBrowser("chrome", "https://www.amazon.in/");
		//o.mximizeWindow();
		//o.amazonExample();
		
		o.setupBrowser("chrome","https://eventtest.noteaffect.com/Account/Login");
		o.mximizeWindow();
		o.loginNoteAffect("mangesh_panchwagh@vrhythmstechnologies.com", "Pass123!");
		//o.MoveToElement();
		//o.clickElement();
		//o.contextClick();
		o.doubleClick();
		
	}
}
