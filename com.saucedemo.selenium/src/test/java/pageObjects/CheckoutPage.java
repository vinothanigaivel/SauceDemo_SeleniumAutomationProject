package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

	public CheckoutPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//a")
	public List<WebElement> allItemsInCheckoutOverview;

	@FindBy(xpath = "//input[@id='first-name']")
	public WebElement firstName;

	@FindBy(xpath = "//input[@id='last-name']")
	public WebElement lastName;

	@FindBy(xpath = "//input[@id='postal-code']")
	public WebElement postalCode;
	
	@FindBy(xpath = "//input[@id='continue']")
	public WebElement continueButton;
	
	@FindBy(xpath = "//span[@class='title']")
	public WebElement checkoutTitle;
	
	@FindBy(xpath = "//button[@id='finish']")
	public WebElement finishButton;
	
	@FindBy(xpath = "//div[@class='summary_subtotal_label']")
	public WebElement totalPrice;

	@FindBy(xpath = "//h2[@class='complete-header']")
	public WebElement ThankYouMessage;
	
	public int getItemCount() {
		return allItemsInCheckoutOverview.size();
	}

	public boolean checkItems(List<String> item_s) {
		boolean isFound = false;
		for (String item : item_s) {

			for (WebElement element : allItemsInCheckoutOverview) {

				if (element.getText().equals(item)) {
					isFound = true;
				}
			}
		}
		return isFound;
	}

	public boolean checkItem(String item) {
		boolean isFound = false;

		for (WebElement element : allItemsInCheckoutOverview) {
			if (element.getText().equals(item)) {
				isFound = true;
			}
		}
		return isFound;
	}

	public void enterFirstName(String string) {
		firstName.sendKeys(string);

	}

	public void enterLastName(String string) {
		lastName.sendKeys(string);

	}

	public void enterPostalCode(String string) {
		postalCode.sendKeys(string);
	}

	public void clickContinue() {
	
		continueButton.click();
		
	}

	public String getTotalPrice() {

		String priceText = totalPrice.getText();
		String numericValue = priceText.replace("Item total: $", "");
		return numericValue;
	}

	public void clickFinish() {
		finishButton.click();

	}

	public String getConfirmationMessage() {
		String message = ThankYouMessage.getText();
		return message;
	}

}
