package testcases;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import base.BaseTest;
import pageObjects.InventoryPage;
import pageObjects.LoginPage;
import utilities.TestDataUtil;

public class TC001_LoginApplication extends BaseTest {

	@Test(dataProvider = "loginData", dataProviderClass = TestDataUtil.class)
	public void login(String username, String password, ITestContext context) {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
		loginPage.clickLoginButton();

		InventoryPage inventoryPage = new InventoryPage(driver);
		if (inventoryPage.shoppingCartLink.isDisplayed()) {
			Assert.assertTrue(true, "Login successful with username: " + username);
		} else {
			Assert.fail("Login failed with username: " + username);
		}
	}

}
