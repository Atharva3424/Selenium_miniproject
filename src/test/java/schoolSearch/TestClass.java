package schoolSearch;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClass {
	WebDriver driver;
	SchoolSearchPageFactory searchPage;

	// Setup browser and navigate to the application URL
	@BeforeMethod
	public void setup() {
		String browser = "chrome";
		
		if (browser.equalsIgnoreCase("chrome")) 
		{
			driver = new ChromeDriver();
		} 
		else if (browser.equalsIgnoreCase("edge")) 
		{
			driver = new EdgeDriver();
		} else 
		{
			throw new RuntimeException("Browser not supported");
		}
		
		driver.manage().window().maximize();
		driver.get("https://www.schooldekho.org/");
		searchPage = new SchoolSearchPageFactory(driver);
	}

	// Main test execution for search and filter logic
	@Test
	public void testSearchAndFilterFunctionality() {
		// Step 1: Perform search
		searchPage.searchForCity("Chennai");
		System.out.println("Search performed for Pune");

		// Step 2: Apply filters
		searchPage.applyFilters();
		System.out.println("Filters applied successfully");

		// Step 3: Get and print school names
		List<String> schools = searchPage.getSchoolNames();

		System.out.println("\nSchools Found:");
		System.out.println("----------------------------------");
		for (int i = 0; i < schools.size(); i++) {
			System.out.println((i + 1) + ". " + schools.get(i));
		}
		System.out.println("----------------------------------");

		// Step 4: Verify that results are displayed
		Assert.assertTrue(schools.size() > 0, "No schools found!");
	}

	// Close the browser session after the test
	@AfterMethod
	public void teardown() {
		if (driver != null) {
			driver.quit();
		}
	}
}




































//package schoolSearch;
//
//import java.util.List;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//
//public class TestClass {
//	WebDriver driver;
//	SchoolSearchPageFactory searchPage;
//
//	@BeforeMethod
//	public void setup() {
//
//    	String browser = "chrome";
//   	 
//		 if (browser.equalsIgnoreCase("chrome"))
//		 {
//
//			driver = new ChromeDriver();
//
//		 }
//		 else if (browser.equalsIgnoreCase("edge"))
//		 {
//			 driver = new EdgeDriver();
//		 }
//		 else
//		 {
//			throw new  RuntimeException("Invalid");
//		 }
//		 
//		 
//		driver.manage().window().maximize();
//		driver.get("https://www.schooldekho.org/");
//		searchPage = new SchoolSearchPageFactory(driver);
//	}
//
//	@Test
//	public void testSearchAndFilterFunctionality() {
//		// Step 1: Search
//		searchPage.searchForCity("Pune");
//		System.out.println("Search performed for Pune");
//
//		// Step 2: Apply Filters
//		searchPage.applyFilters();
//		System.out.println("Filters applied: CBSE and No Limit Location");
//
//		// Step 3: Extract and Print Results
//		List<String> schools = searchPage.getSchoolNames();
//
//		System.out.println("\nSchools Found:");
//		System.out.println("----------------------------------");
//		for (int i = 0; i < schools.size(); i++) {
//			System.out.println((i + 1) + ". " + schools.get(i));
//		}
//		System.out.println("----------------------------------");
//
//		// Step 4: Assertion
//		Assert.assertTrue(schools.size() > 0, "Expected at least one school to be found!");
//	}
//
//	@AfterMethod
//	public void teardown() {
//		if (driver != null) {
//			driver.quit();
//		}
//	}
//}