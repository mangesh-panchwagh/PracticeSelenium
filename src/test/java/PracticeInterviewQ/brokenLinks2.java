package PracticeInterviewQ;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Noteaffect.BaseTest;

public class brokenLinks2 extends BaseTest{

	public static void main(String[] args) {
		
		brokenLinks2 obj = new brokenLinks2();
		obj.setupBrowser("chrome", "https://www.eddymens.com/blog/page-with-broken-pages-for-testing-53049e870421/");
		obj.mximizeWindow();
		
		// Find all the links available in the web page
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total Links found : " + links.size());
		
		// Iterating each link and checking the response status
		for(WebElement link:links) {
			String url = link.getAttribute("href");
			//verifyLink(url);
			if(url!=null && !url.isEmpty()) {
				verifyLink(url);
			}else {
				System.out.println("Broken link: " + link.getText() + " - No href attribute or empty");
				
			}
		}
	}
	public static void verifyLink(String url) {
		
		try {
			
			URL link = new URL(url);
			HttpURLConnection httpURLConnection = (HttpURLConnection) link.openConnection();
			httpURLConnection.setConnectTimeout(3000); // Set connection timeout to 3 seconds
			httpURLConnection.connect();
			
			if(httpURLConnection.getResponseCode()==200) {
				//System.out.println(url + " : " + httpURLConnection.getResponseMessage());
			}else {
				System.out.println(url + " : " + httpURLConnection.getResponseMessage() + " : " + " is a broken link");
			}
		} catch (Exception e) {
			System.out.println(url +" : " + " is a broken link");
		}
	}
}
