package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
	// BasePage class to initialize WebDriver and PageFactory elements

	WebDriver driver;
	
	public BasePage(WebDriver driver) {
		
		// Initialize the WebDriver instance and PageFactory elements
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		
		
	}
}
