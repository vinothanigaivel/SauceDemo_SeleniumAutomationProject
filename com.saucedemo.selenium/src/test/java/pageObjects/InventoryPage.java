package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InventoryPage extends BasePage {

	public InventoryPage(WebDriver driver) {
		super(driver);
	}


	@FindBy(xpath = "//div[@data-test='inventory-item-name']")
	public List<WebElement> items;

	@FindBy(xpath = "//a[@data-test='shopping-cart-link']")
	public WebElement shoppingCartLink;
	



	public void addItemByName(String itemName) {
		for (WebElement item : items) {
			String item_ = item.getText();
			if (item_.equals(itemName)) {
				driver.findElement(
						By.xpath("//div[normalize-space()='" + item_ + "']/../../..//button[text()='Add to cart']"))
						.click();
			}
		}
	}

	public void clickShoppingCartLink() {

		if (shoppingCartLink.isDisplayed()) {
			shoppingCartLink.click();
		}
	}
}
