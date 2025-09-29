package Noteaffect;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class flipkart extends BaseTest{


	
	@Test
	public void validatePageTitle() {
		
		String expectedTitle = "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
		String actulTitle= driver.getTitle();
		
		
		Reporter.log("expectedTitle Page Title : " + expectedTitle);
		Reporter.log("actulTitle Page Title : " + actulTitle);
		
		System.out.println("expectedTitle Page Title : " + expectedTitle);
		System.out.println("actulTitle Page Title : " + actulTitle);
		
		assertTrue(actulTitle.equals(expectedTitle),"Mismatch in the page title");
	}
	
	@Test
    public void urlValidation() {
		
		String expectedResult = "https://www.flipkart.com/";
		String actualResult = driver.getCurrentUrl();
		
		Reporter.log("Expected Result URL : " + expectedResult);
		Reporter.log("Actual Result URL : " + actualResult);
		
		System.out.println("Expected Result URL : " + expectedResult);
		System.out.println("Actual Result URL : " + actualResult);
		
		assertTrue(actualResult.equals(expectedResult),"Mismatch in the page title");
	}
    
    public void serchTV() {
    	
    	WebElement serchBox = driver.findElement(By.name("q"));
    	serchBox.click();
    	serchBox.sendKeys("TV");
    	serchBox.submit();
    }
    
    //Check if search Results is displayed-VALIDATION 1
    
    public void checkSearchResultsIsDisplayed() {
    	
    	WebElement txtbx_search_result_text = driver.findElement(By.xpath("//span[contains(text(),'Showing 1 – 24 of 1,229 results for \"')]"));
		//Assert.assertEquals(txtbx_search_result_text.isDisplayed(), true);
    	assertTrue(txtbx_search_result_text.isDisplayed());
    }
    public void storeInHashMap() {
    	
    	 HashMap<String, Integer> hs = new HashMap();
    	 List<WebElement> list_of_products  = driver.findElements(By.cssSelector(".KzDlHZ"));
    	 
    	 
    	 List<WebElement> list_of_products_price  = driver.findElements(By.xpath("//div[@class=\"Nx9bqj _4b5DiR\"]"));
    	 
    	 System.out.println("Total products : " + list_of_products .size());
    	/* for(int i =0;i<productName.size();i++) {
    		 System.out.println(productName.get(i).getText());
    		 System.out.println("==================");
    	 }
    	 */
    	 System.out.println("===================================================");
    	 System.out.println("Total products prices : " + list_of_products_price .size());
    	 /*
    	 for(int i =0;i<productPrice.size();i++) {
    		 System.out.println(productPrice.get(i).getText());
    		 System.out.println("==================");
    	 }
    	 */
    	 String product_name;
 		String product_price;
 		int int_product_price;
    	 HashMap<Integer, String> map_final_products = new HashMap<Integer,String>();
    	 for(int i =0;i<list_of_products .size();i++) {
    		 product_name = list_of_products.get(i).getText();
    		 product_price = list_of_products_price .get(i).getText();
    		//Replace anything will space other than numbers
    		 product_price = product_price.replaceAll("[^0-9]", "");
    		 int_product_price = Integer.parseInt(product_price);
    		 map_final_products.put(int_product_price,product_name);
    	 }
    	 
    	//Get all the keys from Hash Map
 		Set<Integer> allkeys = map_final_products.keySet();
 		ArrayList<Integer> array_list_values_product_prices = new ArrayList<Integer>(allkeys);
 		
 		Collections.sort(array_list_values_product_prices);
 		
 		//Highest Product is
 		int high_price = array_list_values_product_prices.get(array_list_values_product_prices.size()-1);
 				
 		//Low price is
 		int low_price = array_list_values_product_prices.get(0);
 		
 		Reporter.log("High Product Price is: " + high_price + " Product name is: " + map_final_products.get(high_price),true);
		Reporter.log("Low Product Price is: " + low_price + " Product name is: " + map_final_products.get(low_price),true);
		

		//Get List of All values from Hash Map. Right now we do not need it so commenting
		Collection<String> allValues = map_final_products.values();
		ArrayList<String> array_list_values_product_names = new ArrayList<String>(allValues);
    }
    
    
	public static void main(String[] args) {
		
		flipkart fk = new flipkart();
		fk.setupBrowser("chrome","https://www.flipkart.com/");
		fk.mximizeWindow();
		fk.validatePageTitle();
		fk.urlValidation();
		fk.impiciteltWait();
		fk.serchTV();
		
		fk.storeInHashMap();
		//fk.checkSearchResultsIsDisplayed();
	}
	
}
