package testcases;

import java.util.List;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import base.BaseTest;
import pageObjects.CartPage;
import pageObjects.InventoryPage;
import pageObjects.LoginPage;
import utilities.TestDataUtil;

public class TC002_AddToCart extends BaseTest {

	@Test(dataProvider = "loginData", dataProviderClass = TestDataUtil.class)
	public void addToCart(String username, String password, ITestContext context) {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
		loginPage.clickLoginButton();
		logger.info("User logged in successfully");
		
		InventoryPage inventoryPage = new InventoryPage(driver);
		inventoryPage.addItemByName("Sauce Labs Backpack");
		inventoryPage.addItemByName("Sauce Labs Bike Light");
		logger.info("Items added to cart successfully");
		
		inventoryPage.clickShoppingCartLink();
		
		CartPage cartPage = new CartPage(driver);
		List<String> cartItems = cartPage.getCartItems();
		for (String item : cartItems) {
			if (!item.equals("Sauce Labs Backpack") && !item.equals("Sauce Labs Bike Light")) {
				Assert.fail("Item not found in cart: " + item);
			} else {
				logger.info("Item found in cart: " + item);
			}
		}
	}	

}
