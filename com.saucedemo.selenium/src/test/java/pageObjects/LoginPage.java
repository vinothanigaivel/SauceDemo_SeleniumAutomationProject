package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='user-name']")
	WebElement username_;

	@FindBy(xpath = "//input[@id='password']")
	WebElement password_;
	
	@FindBy(xpath = "//input[@id='login-button']")
	WebElement loginButton;

	public void enterUsername(String username) {
		username_.sendKeys(username);
	}

	public void enterPassword(String password) {
		password_.sendKeys(password);
	}
	
	public void clickLoginButton() {
		loginButton.click();
	}
}
