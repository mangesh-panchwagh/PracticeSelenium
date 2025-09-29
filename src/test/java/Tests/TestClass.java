package Tests;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

// P28 - Extent reports integration with TestNG (using Annotations) | TestNG |
// Extent report integration with selenium, java and testing

public class TestClass extends BaseTest{

	
	@Test(testName="TestGoogle", groups = {"smoke"})
	public void TestGoogle() throws Exception {
		driver.get("https://www.google.co.in/");
		extentTest.info("Nvaigated to URL ");
		BaseTest t = new BaseTest();
		driver.findElement(By.name("q")).sendKeys("Mumbai", Keys.ENTER);
		extentTest.info("Entered Text in search box");
		t.implicitelyWait();
		Thread.sleep(2000);
		String expectedTitle = "mumbai - Google Search";
		String actualTitle = driver.getTitle();
		
		assertEquals(actualTitle,expectedTitle,"Mismatch in the title.");
		extentTest.pass("Assertion is passed webpage title");
	}
	

	@Test(testName="TestFacebook", groups = {"smoke","regression"})
	public void TestFacebook() {
		driver.get("https://www.facebook.com/");
		extentTest.info("Nvaigated to URL ");
		BaseTest t = new BaseTest();
		t.implicitelyWait();
		driver.findElement(By.name("email")).sendKeys("HYR Tutorials", Keys.ENTER);
		extentTest.info("Entered Text in search box");
		String expectedTitle = "Facebook – log in or sign upp";
		String actualTitle = driver.getTitle();
		
		assertEquals(actualTitle,expectedTitle,"Mismatch in the titles");
		extentTest.pass("Assertion is passed webpage title");
	}
	/*
	@Test(testName = "TestOrangeHRM", groups = {"Sanity"})
	public void TestOrangeHRM() throws Exception{
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.findElement(By.id("txtUsername")).sendKeys("Admin");
		driver.findElement(By.id("txtPassword")).sendKeys("admin1234");
		driver.findElement(By.id("btnLogin")).click();
		Assert.assertTrue(driver.findElement(By.id("welcome")).isDisplayed());
	}
	*/
}
