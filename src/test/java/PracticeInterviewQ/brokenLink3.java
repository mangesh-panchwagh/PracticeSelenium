package PracticeInterviewQ;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Noteaffect.BaseTest;

public class brokenLink3 extends BaseTest{

	public static void main(String[] args) {
		
		
		brokenLink3 b = new brokenLink3();
		b.setupBrowser("chrome", "https://eademo.noteaffect.com/");
		b.mximizeWindow();
		b.getAllLinks();
	}
	
	public void getAllLinks() {
		
		List<WebElement> links =  driver.findElements(By.tagName("a"));
		System.out.println("Total Link count : " + links.size());
		
		// Check each link
		for(WebElement link:links) {
			String url = link.getAttribute("href");
			// Validate URL
			if(url!=null && !url.isEmpty()) {
				verifyLink(url);
			}else {
				System.out.println("Broken Link : " + link.getText() + " - No href attribute or empty");
			}
		}
	}
	
	public void verifyLink(String url) {
		int responseCode=0;
		try {
			URL link = new URL(url);
			HttpURLConnection httpconnection = (HttpURLConnection) link.openConnection();
			//httpconnection.setConnectTimeout(3000);
			httpconnection.setRequestMethod("HEAD");
			httpconnection.connect();
			responseCode = httpconnection.getResponseCode();
			
			if(responseCode >= 400) {
				System.out.println("Broken Link : " + url +" : Response message : " + httpconnection.getResponseMessage());
			}else {
				System.out.println("Valid Link : " + url + " : message code : " + httpconnection.getResponseMessage());
			}
		} catch (Exception e) {
			System.out.println("Broken Link : "+ url  + " : is a broken link" );
		}
	}
}
