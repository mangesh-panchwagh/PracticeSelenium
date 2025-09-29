package PracticeInterviewQ;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v124.network.model.ConnectionType;

import Noteaffect.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

// https://youtu.be/3liZaog-xXM?list=PLacgMXFs7kl8e8xIdMDQEi2c6eQnO1toK
public class brokenLinks extends BaseTest {

	public void allLinks() throws Exception, IOException {

		// WebDriverManager.chromedriver().setup();
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total Links found : " + links.size());

		// Check each link
		for (WebElement link : links) {
			String url = link.getAttribute("href");
			// Validate the url
			if (url != null && !url.isEmpty()) {
				verifyLink(url);
			} else {
				System.out.println("Broken link: " + link.getText() + " - No href attribute or empty");
			}
		}
	}

	private void verifyLink(String url) throws MalformedURLException, IOException {
		HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
		connection.setRequestMethod("HEAD");
		connection.connect();
		int responseCode = connection.getResponseCode();

		if (responseCode >= 400) {
			System.out.println("Broken Link : " + url + " -Response code: " + responseCode);
		} else {
			System.out.println("Valid Link : " + url + " -Response code: " + responseCode);
		}
	}

	public static void main(String[] args) throws IOException, Exception {

		brokenLinks obj = new brokenLinks();
		obj.setupBrowser("chrome", "https://www.eddymens.com/blog/page-with-broken-pages-for-testing-53049e870421");
		obj.mximizeWindow();
		obj.allLinks();
	}
}
