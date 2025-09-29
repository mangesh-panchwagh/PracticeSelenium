package Noteaffect;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class DropDown extends BaseTest{
	
	public void loginNoteAffect(String username, String password) {
		
		WebElement email = driver.findElement(By.id("Email"));
		WebElement pass = driver.findElement(By.id("Password"));
		WebElement loginBtn = driver.findElement(By.tagName("button"));
		
		email.sendKeys(username);
		pass.sendKeys(password);
		loginBtn.click();
	}
	
	public void verifyLogin() {
		
		WebElement pageHeading = driver.findElement(By.xpath("//h1[contains(text(),'Event Management')]"));
		
		WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//h1[contains(text(),'Event Management')]")));
		
		String expectedHeading = "Event Management";
		String actualHeading = pageHeading.getText();
		System.out.println("actualHeading : " + actualHeading);
		Assert.assertEquals(expectedHeading, actualHeading);
		
	}
	
	public void ClickAdminTools() {
		WebElement AdminTools = driver.findElement(By.xpath("//button[contains(text(),'Admin Tools')]"));
		AdminTools.click();
	}
	
	public void ClickDepartments() {
		
		WebElement Departments = driver.findElement(By.xpath("//*[@id=\"nav-menu-instructor-admin\"]/ul[1]/div[2]/ul/li[1]/a/span"));
		Departments.click();
	}
	
	public void verifyDepartmentPage() {
		WebElement DepartmentsPage = driver.findElement(By.xpath("//h3[contains(text(),'Departments')]"));
		
		String expectedHeading = "Departments";
		String actualHeading = DepartmentsPage.getText();
		System.out.println("actualHeading : " + actualHeading);
		Assert.assertEquals(expectedHeading, actualHeading);
		
	}
	
	public void ClickDept() {
		
		WebElement deptName = driver.findElement(By.linkText("Edit Presentation Testing"));
	
		WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.linkText("Edit Presentation Testing")));
		
		deptName.click();
	}
	public static void main(String[] args) {
		
		DropDown obj = new DropDown();
		obj.setupBrowser("chrome","https://eventtest.noteaffect.com/Account/Login");
		obj.mximizeWindow();
		obj.loginNoteAffect("mangesh_panchwagh@vrhythmstechnologies.com", "Pass123!");
		obj.impiciteltWait();
		obj.verifyLogin();
		obj.ClickAdminTools();
		obj.ClickDepartments();
		obj.verifyDepartmentPage();
		obj.ClickDept();
	}
}
