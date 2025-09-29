package PracticeInterviewQ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://example.com"); // Replace with your URL
            
            // Locate the element to right-click on
            WebElement elementToRightClick = driver.findElement(By.id("elementId"));

            // Perform right-click action
            Actions actions = new Actions(driver);
            actions.contextClick(elementToRightClick).perform();

            // Locate the context menu option to click (e.g., by XPath, ID, or CSS Selector)
            WebElement optionToSelect = driver.findElement(By.xpath("//span[text()='Option Name']"));
            optionToSelect.click();
        } finally {
            //driver.quit();
        }
    }
}

