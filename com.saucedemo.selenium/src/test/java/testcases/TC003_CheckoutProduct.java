package testcases;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.InventoryPage;
import pageObjects.LoginPage;
import utilities.TestDataUtil;

public class TC003_CheckoutProduct extends BaseTest {

	@Test(dataProvider = "loginData", dataProviderClass = TestDataUtil.class)
	public void checkProduct(String Username, String Password) {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUsername(Username);
		loginPage.enterPassword(Password);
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
		logger.info("Checking total price in cart");
		String cartPrice = cartPage.getTotalPrice();

		cartPage.clickCheckout();

		logger.info("Filling chekcout form with valid data");

		CheckoutPage checkoutPage = new CheckoutPage(driver);
		checkoutPage.enterFirstName("John");
		checkoutPage.enterLastName("Doe");
		checkoutPage.enterPostalCode("12345");
		checkoutPage.clickContinue();

		logger.info("Checkout form filled successfully");

		checkoutPage.checkoutTitle.isDisplayed();

		checkoutPage.checkItem("Sauce Labs Backpack");
		checkoutPage.checkItem("Sauce Labs Bike Light");

		logger.info("Checking price in checkout page");
		String checkoutTotalPrice = checkoutPage.getTotalPrice();
		if (!checkoutTotalPrice.equals(cartPrice)) {
			Assert.fail("Total price mismatch: Cart Price = " + cartPrice + ", Checkout Price = " + checkoutTotalPrice);
		} else {
			logger.info("Total price matches: " + checkoutTotalPrice);
		}

		logger.info("Product checked successfully");
		checkoutPage.clickFinish();
		logger.info("Checkout completed successfully");

		String confirmationMessage = checkoutPage.getConfirmationMessage();
		Assert.assertEquals(confirmationMessage, "Thank you for your order!");

	}
}
