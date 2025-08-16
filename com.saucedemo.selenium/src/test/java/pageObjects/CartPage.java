package pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

	public CartPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//button[@name='checkout']")
	WebElement checkout;

	@FindBy(xpath = "//div[@class='inventory_item_name']")
	List<WebElement> itemsInCart;

	@FindBy(xpath = "//div[@class='inventory_item_price']")
	List<WebElement> itemPrice_s;

	public List<String> getCartItems() {

		List<String> cartItems = new ArrayList<>();

		for (WebElement itemInCart : itemsInCart) {
			cartItems.add(itemInCart.getText());
		}
		return cartItems;
	}

	public int getCartItemCount() {
		int count = itemsInCart.size();
		return count;
	}

	public String getTotalPrice() {
		String priceText = "";
		double totalPrice = 0;
		String formattedSum = "";

		for (WebElement itemPrice : itemPrice_s) {
			priceText = itemPrice.getText();
			String numericValue = priceText.replace("$", "");
			totalPrice = totalPrice + Double.parseDouble(numericValue);
		}

		formattedSum = String.format("%.2f", totalPrice);
		return formattedSum;
	}

	public void clickCheckout() {
		checkout.click();
	}
}
