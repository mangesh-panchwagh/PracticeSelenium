package PracticeInterviewQ;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Noteaffect.BaseTest;

public class DataProvider1 extends BaseTest{

	@DataProvider(name="loginData")
	public Object[][] getData(){
		
		return new Object[][] {
			
			{"user1","password1"},
			{"user2","password2"},
			{"user3","password3"}
		};
	}
	
	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password) {
		
		System.out.println("Logging with username : " + username + " and Password : " + password);
		
	}
	
	public static void main(String[] args) {
		
		DataProvider1 dp = new DataProvider1();
		dp.setupBrowser("chrome", "https://eademo.noteaffect.com/");
	}
	
}
