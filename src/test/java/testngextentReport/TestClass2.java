package testngextentReport;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;



public class TestClass2 extends BaseTest2{

	@Test(testName="TestGoogle", groups = {"smoke"})
	public void TestGoogle() throws Exception {
		driver.get("https://www.google.co.in/");
		extentTest.info("Nvaigated to URL ");
		BaseTest2 t = new BaseTest2();
		driver.findElement(By.name("q")).sendKeys("Pune", Keys.ENTER);
		extentTest.info("Entered Text in search box");
		t.implicitelyWait();
		Thread.sleep(2000);
		String expectedTitle = "Pune - Google Search";
		String actualTitle = driver.getTitle();
		
		assertEquals(actualTitle,expectedTitle,"Mismatch in the title.");
		extentTest.pass("Assertion is passed webpage title");
	}
	/*
	@Test(testName="TestFacebook", groups = {"smoke","regression"})
	public void TestFacebook() {
		driver.get("https://www.facebook.com/");
		extentTest.info("Nvaigated to URL ");
		BaseTest2 t = new BaseTest2();
		t.implicitelyWait();
		driver.findElement(By.name("email")).sendKeys("HYR Tutorials", Keys.ENTER);
		extentTest.info("Entered Text in search box");
		String expectedTitle = "Facebook – log in or sign upp";
		String actualTitle = driver.getTitle();
		
		assertEquals(actualTitle,expectedTitle,"Mismatch in the titles");
		extentTest.pass("Assertion is passed webpage title");
	}
	*/
	
}
