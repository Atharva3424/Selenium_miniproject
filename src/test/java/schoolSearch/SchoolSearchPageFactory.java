package schoolSearch;

import java.time.Duration;
import java.util.ArrayList; 
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SchoolSearchPageFactory {
	WebDriver driver;
	WebDriverWait wait;

	// --- Web Elements ---
	
	@FindBy(xpath = "//*[contains(@onclick, 'ShowSearchBar()')]")
	private WebElement searchTrigger;

	@FindBy(id = "headerSearchInputa")
	private WebElement searchInput;

	@FindBy(xpath = "//label[@for='board-SDB2021004-1']")
	private WebElement cbseFilter;

	@FindBy(id = "radio4-label")
	private WebElement noLimitFilter;

	@FindBy(css = ".school-name, h3, .title")
	private List<WebElement> schoolResults;

	// Constructor to initialize driver and page elements
	public SchoolSearchPageFactory(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}

	// --- Action Methods ---

	// Handles the search process for a city
	public void searchForCity(String city) {
		wait.until(ExpectedConditions.elementToBeClickable(searchTrigger)).click();
		wait.until(ExpectedConditions.visibilityOf(searchInput));
		searchInput.clear();
		searchInput.sendKeys(city + Keys.ENTER);
		wait.until(ExpectedConditions.urlContains("search"));
	}

	// Selects specific filters and waits for the results to load
	public void applyFilters() {
		scrollToAndClick(cbseFilter);
		scrollToAndClick(noLimitFilter);
		
		// Dynamic wait: proceeds as soon as the results are visible
		wait.until(ExpectedConditions.visibilityOfAllElements(schoolResults));
	}

	// Extracts the text from the list of school elements
	public List<String> getSchoolNames() {
		List<String> names = new ArrayList<>();
		
		for (WebElement element : schoolResults) {
			String text = element.getText().trim();
			
			// Only add the name if it is not blank
			if (!text.isEmpty()) {
				names.add(text);
			}
		}
		return names;
	}

	// Helper method to scroll to an element and click it using JavaScript
	private void scrollToAndClick(WebElement element) {
		// Ensure the element is present and visible
		wait.until(ExpectedConditions.visibilityOf(element));
		
		// Scroll the element into the center of the viewport
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
		
		// Perform the click directly via JavaScript
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}
}















































//package schoolSearch;
//
//import java.time.Duration;
//import java.util.ArrayList; 
//import java.util.List;
//
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class SchoolSearchPageFactory {
//	WebDriver driver;
//	WebDriverWait wait;
//
//	// --- Web Elements ---
//	
//	@FindBy(xpath = "//*[contains(@onclick, 'ShowSearchBar()')]")
//	private WebElement searchTrigger;
//
//	@FindBy(id = "headerSearchInputa")
//	private WebElement searchInput;
//
//	@FindBy(xpath = "//label[@for='board-SDB2021004-1']")
//	private WebElement cbseFilter;
//
//	@FindBy(id = "radio4-label")
//	private WebElement noLimitFilter;
//
//	@FindBy(css = ".school-name, h3, .title")
//	private List<WebElement> schoolResults;
//
//	// Constructor to initialize driver and page elements
//	public SchoolSearchPageFactory(WebDriver driver) {
//		this.driver = driver;
//		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		PageFactory.initElements(driver, this);
//	}
//
//	// --- Action Methods ---
//
//	// Handles the search process for a city
//	public void searchForCity(String city) {
//		wait.until(ExpectedConditions.elementToBeClickable(searchTrigger)).click();
//		wait.until(ExpectedConditions.visibilityOf(searchInput));
//		searchInput.clear();
//		searchInput.sendKeys(city + Keys.ENTER);
//		wait.until(ExpectedConditions.urlContains("search"));
//	}
//
//	// Selects specific filters and waits for the results to load
//	public void applyFilters() {
//		scrollToAndClick(cbseFilter);
//		scrollToAndClick(noLimitFilter);
//		
//		// Wait for the school result elements to be visible on the page
//		wait.until(ExpectedConditions.visibilityOfAllElements(schoolResults));
//	}
//
//	// Extracts the text from the list of school elements
//	public List<String> getSchoolNames() {
//		List<String> names = new ArrayList<>();
//		
//		for (WebElement element : schoolResults) {
//			String text = element.getText().trim();
//			
//			// Only add the name if it is not blank
//			if (!text.isEmpty()) {
//				names.add(text);
//			}
//		}
//		return names;
//	}
//
//	// Helper method to scroll to an element and click it using JavaScript
//	private void scrollToAndClick(WebElement element) {
//		wait.until(ExpectedConditions.visibilityOf(element));
//		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
//		
//		// Brief pause for scroll stability
//		try { Thread.sleep(500); } catch (InterruptedException e) {}
//		
//		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
//	}
//}






















//package schoolSearch;
//
//import java.time.Duration;
//import java.util.ArrayList; // Added this import
//import java.util.List;
//
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class SchoolSearchPageFactory {
//	WebDriver driver;
//	WebDriverWait wait;
//
//	// --- Elements ---
//	@FindBy(xpath = "//*[contains(@onclick, 'ShowSearchBar()')]")
//	private WebElement searchTrigger;
//
//	@FindBy(id = "headerSearchInputa")
//	private WebElement searchInput;
//
//	@FindBy(xpath = "//label[@for='board-SDB2021004-1']")
//	private WebElement cbseFilter;
//
//	@FindBy(id = "radio4-label")
//	private WebElement noLimitFilter;
//
//	@FindBy(css = ".school-name, h3, .title")
//	private List<WebElement> schoolResults;
//
//	public SchoolSearchPageFactory(WebDriver driver) {
//		this.driver = driver;
//		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		PageFactory.initElements(driver, this);
//	}
//
//	// --- Actions ---
//	public void searchForCity(String city) {
//		wait.until(ExpectedConditions.elementToBeClickable(searchTrigger)).click();
//		wait.until(ExpectedConditions.visibilityOf(searchInput));
//		searchInput.clear();
//		searchInput.sendKeys(city + Keys.ENTER);
//		wait.until(ExpectedConditions.urlContains("search"));
//	}
//
//	public void applyFilters() {
//		scrollToAndClick(cbseFilter);
//		scrollToAndClick(noLimitFilter);
//		try { Thread.sleep(3000); } catch (InterruptedException e) {}
//	}
//
//	// --- Simplified Implementation ---
//	public List<String> getSchoolNames() {
//		List<String> names = new ArrayList<>();
//		
//		for (WebElement element : schoolResults) {
//			String text = element.getText().trim();
//			
//			// Only add to list if the text is not empty
//			if (!text.isEmpty()) {
//				names.add(text);
//			}
//		}
//		
//		return names;
//	}
//
//	private void scrollToAndClick(WebElement element) {
//		wait.until(ExpectedConditions.visibilityOf(element));
//		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
//		try { Thread.sleep(500); } catch (InterruptedException e) {}
//		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
//	}
//}