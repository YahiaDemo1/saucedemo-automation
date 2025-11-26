package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");

        // Verify redirection to inventory
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "User was not redirected to inventory page.");

        // Verify Product Header
        Assert.assertEquals(inventoryPage.getProductHeaderText(), "Products", "Product header text is incorrect.");

        // Verify Cart Icon
        Assert.assertTrue(inventoryPage.isCartIconDisplayed(), "Cart icon is not displayed.");
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalid_user", "secret_sauce");

        // Verify error message
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message was not displayed.");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"),
                "Incorrect error message.");
    }

    @Test(priority = 3)
    public void testLockedOutUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");

        // Verify error message
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message was not displayed.");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Incorrect error message for locked out user.");
    }
}
