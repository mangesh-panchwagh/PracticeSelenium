package MockQuestions;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Noteaffect.BaseTest;
import Noteaffect.flipkart;

// Add a single item to cart and verify
public class AddToCard extends BaseTest{

	public void openItemToAddToCatd () throws Exception {
		// Locating the Main Menu (Parent element)
		WebElement mainMenu = driver.findElement(By.xpath("//img[@alt='Fashion']"));
		
		//Instantiating Actions class
		Actions actions = new Actions(driver);
		
		//Hovering on main menu
		actions.moveToElement(mainMenu).build().perform();
		
		// Locating the element from Sub Menu
		WebElement subMenu = driver.findElement(By.linkText("Men's Top Wear"));
		actions.moveToElement(subMenu);
		
		//build()- used to compile all the actions into a single step 
		actions.click().build().perform();
		
		List<WebElement> list_of_products  = driver.findElements(By.cssSelector(".wvIX4U"));
		
		System.out.println("Total products : " + list_of_products.size());
		 
		if (!list_of_products.isEmpty()) {
			list_of_products.get(10).click();
		}
		
		Set<String> AllWindowHandles = driver.getWindowHandles(); 
		
		for (String handles : AllWindowHandles) {
			System.out.println("handle : " + handles);
		}
		
		List<String> windowStrings = new ArrayList<>(AllWindowHandles);
		
		String reqWindow2 = windowStrings.get(1);
		driver.switchTo().window(reqWindow2);
		
		WebElement AddtoCartBtn = driver.findElement(By.xpath("//button[text()='Add to cart']"));
		boolean  isBtnisplayed = AddtoCartBtn.isDisplayed();
		System.out.println(isBtnisplayed);
		
		AddtoCartBtn.click();
		Thread.sleep(2000);
		WebElement checkItemCount = driver.findElement(By.xpath("//input[@type='text' and @class= 'p6sArZ']"));
		String itemCount = checkItemCount.getAttribute("value");
		System.out.println("Cart items : " + itemCount);
		
		if(Integer.parseInt(itemCount) == 1) {
			System.out.println("Single item added to cart");
		}else {
			System.out.println("Cart contains another number of items");
		}
		
	}

	
	public static void main(String[] args) throws Exception {
		
		flipkart fk = new flipkart();
		fk.setupBrowser("chrome","https://www.flipkart.com/");
		fk.mximizeWindow();
		fk.validatePageTitle();
		fk.urlValidation();
		
		AddToCard ac = new AddToCard();
		ac.openItemToAddToCatd();
	}
}
