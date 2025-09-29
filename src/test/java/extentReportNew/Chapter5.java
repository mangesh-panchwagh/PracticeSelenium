package extentReportNew;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

// P5 - Log different types of information to the extent reports | Extent Reports |
public class Chapter5 {

	public static void main(String[] args) throws Exception {
		ExtentReports extentReports = new ExtentReports();
		File file = new File("reportNew.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);		 
		//ExtentSparkReporter sparkReporter = new ExtentSparkReporter("E:\\Mangesh\\eclipse-workspace\\PracticeSelenium\\reportNew.html");
		extentReports.attachReporter(sparkReporter);
		
		/*
		ExtentTest test1 = extentReports.createTest("Test1");
		test1.pass("This is pass");
		*/
		
		// Log text based information
		// Use Method chaining
		extentReports
			.createTest("Text Based Test")
			.log(Status.INFO, "INFO 1")
			.log(Status.INFO, "<b>INFO 2</b>")
			.log(Status.INFO, "<i>INFO 3</i>")
			.log(Status.INFO, "<i><b>INFO 4</b></i>");
		
		// https://www.json.org/example.html
		
		// Log xml and JSON format data
		String xmlData = "<menu id=\"file\" value=\"File\">\r\n"
				+ "  <popup>\r\n"
				+ "    <menuitem value=\"New\" onclick=\"CreateNewDoc()\" />\r\n"
				+ "    <menuitem value=\"Open\" onclick=\"OpenDoc()\" />\r\n"
				+ "    <menuitem value=\"Close\" onclick=\"CloseDoc()\" />\r\n"
				+ "  </popup>\r\n"
				+ "</menu>";
		
		String jsonData = "{\"menu\": {\r\n"
				+ "  \"id\": \"file\",\r\n"
				+ "  \"value\": \"File\",\r\n"
				+ "  \"popup\": {\r\n"
				+ "    \"menuitem\": [\r\n"
				+ "      {\"value\": \"New\", \"onclick\": \"CreateNewDoc()\"},\r\n"
				+ "      {\"value\": \"Open\", \"onclick\": \"OpenDoc()\"},\r\n"
				+ "      {\"value\": \"Close\", \"onclick\": \"CloseDoc()\"}\r\n"
				+ "    ]\r\n"
				+ "  }\r\n"
				+ "}}";
		
		// This will not show xml data and will not shows json data in not stringified format
		// uncomment this to see unformated data
		/*
		extentReports.createTest("XML based Test")
			.log(Status.INFO, xmlData);
		
		extentReports.createTest("JSON based Test")
			.log(Status.INFO, jsonData);
		*/
		
		extentReports
		.createTest("XML based Test")
		.info(MarkupHelper.createCodeBlock(xmlData, CodeLanguage.XML));
	
		extentReports
		.createTest("JSON based Test")
		.log(Status.INFO, MarkupHelper.createCodeBlock(jsonData, CodeLanguage.JSON));
		
		// Log Collection data, List, Set Map
		
		List<String> listData = new ArrayList<>();
		listData.add("Yadagiri");
		listData.add("Jeevan");
		listData.add("Raj");
		
		Map<Integer, String> mapData = new HashMap<>();
		mapData.put(101, "Yadagiri");
		mapData.put(102, "Jeevan");
		mapData.put(103, "Raj");
		
		Set<Integer> setData = mapData.keySet();
		
		extentReports
		.createTest("List Based Test")
		.log(Status.INFO, MarkupHelper.createOrderedList(listData))
		.info(MarkupHelper.createUnorderedList(listData));
		
		extentReports
		.createTest("Map Based Test")
		.log(Status.INFO, MarkupHelper.createOrderedList(mapData))
		.info(MarkupHelper.createUnorderedList(mapData));

		extentReports
		.createTest("Set Based Test")
		.log(Status.INFO, MarkupHelper.createOrderedList(setData))
		.info(MarkupHelper.createUnorderedList(setData));
		
		// Log the Highlight any message
		extentReports
		.createTest("Highlight Log Test")
		.info("This is not a highlighted message")
		.info(MarkupHelper.createLabel("This is a highlighted message", ExtentColor.RED));
		
		// Log the Exception
		
		try {
			int i = 5/0;
		} catch (Exception e) {
			extentReports
			.createTest("Exception Test1")
			.fail(e);
		}
		
		Throwable t= new RuntimeException("This is a custom exception");
		extentReports
		.createTest("Exception Test2")
		.fail(t);
		
		extentReports
		.createTest("Exception Test3")
		.fail(t);
		
		extentReports.flush();
		Desktop.getDesktop().browse(new File("reportNew.html").toURI());
	}
}
