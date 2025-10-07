package com.coffeecart.tests;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.coffeecart.data.TestDataProvider;
import com.coffeecart.managers.DriverManager;
import com.coffeecart.pages.CartPage;
import com.coffeecart.pages.CheckoutPage;
import com.coffeecart.pages.MenuPage;
import com.coffeecart.utils.ConfigReader;
import com.coffeecart.utils.LoggerUtil;
import com.coffeecart.utils.TestUtil;

public class CheckoutTests extends TestDataProvider{

    private MenuPage menuPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeClass
    @Parameters("browser")
    public void beforeClass(String browser) {
        LoggerUtil.info(MenuTests.class, "Setting up test class with browser: " + browser);
        DriverManager.setDriver(browser);
        ITestResult result = Reporter.getCurrentTestResult();
        result.setAttribute("browser", browser);
    }

    @BeforeMethod
    @Parameters("browser")
    public void setup(String browser) {
        DriverManager.getDriver(browser).get(ConfigReader.getUrl());
        menuPage = new MenuPage(DriverManager.getDriver(browser));
    }

    // @BeforeMethod
    // @Parameters("browser")
    // public void setup(String browser) {
    //     LoggerUtil.info(CheckoutTests.class, "Setting up checkout test with browser: " + browser);
    //     DriverManager.setDriver(browser);
    //     DriverManager.getDriver().get(ConfigReader.getUrl());
    //     menuPage = new MenuPage(DriverManager.getDriver());
    // }

    @Test(priority = 1, description = "Verify successful checkout process")
    public void testSuccessfulCheckout() {
        LoggerUtil.info(CheckoutTests.class, "Starting testSuccessfulCheckout");
        menuPage.addEspresso();
        cartPage = menuPage.openCart();
        checkoutPage = cartPage.proceedToCheckout();
        
        checkoutPage.completeCheckout("John Doe", "john@example.com");
        
        Assert.assertTrue(checkoutPage.isSuccessMessageDisplayed(), "Success message should be displayed");
        LoggerUtil.info(CheckoutTests.class, "testSuccessfulCheckout completed successfully");
    }

    @Test(priority = 2, description = "Verify checkout with valid customer data", dataProvider = "invalidCustomerData")
    public void testCheckoutWithInvalidData(String name, String email) {
        menuPage.addEspresso();
        cartPage = menuPage.openCart();
        checkoutPage = cartPage.proceedToCheckout();
        
        checkoutPage.enterName(name);
        checkoutPage.enterEmail(email);
        
        if (name.isEmpty() || email.isEmpty() || !email.contains("@")) {
            checkoutPage.submitOrder();
            Assert.assertTrue(checkoutPage.isSubmitButtonDisplayed(), "Submit button should be displayed for invalid data");
        }
    }

    @Test(priority = 3, description = "Verify checkout with multiple items")
    public void testCheckoutWithMultipleItems() {
        menuPage.addEspresso();
        menuPage.addCappuccino();
        menuPage.addMocha();
        
        cartPage = menuPage.openCart();
        checkoutPage = cartPage.proceedToCheckout();
        
        checkoutPage.completeCheckout("Jane Smith", "jane@example.com");
        
        Assert.assertTrue(checkoutPage.isSuccessMessageDisplayed(), "Success message should be displayed for multiple items");
    }

    @AfterMethod
    @Parameters("browser")
    public void clearCache(ITestResult result, String browser) {
        LoggerUtil.info(CheckoutTests.class, "clear cache & cookies: " + result.getName());
        if (result.getStatus() == ITestResult.FAILURE) {
            LoggerUtil.warn(CheckoutTests.class, "Test failed, capturing screenshot");
            TestUtil.captureScreenshot(result.getName(), browser);
        }
        DriverManager.clear();
    }

    @AfterClass
    public void tearDown() {
        LoggerUtil.info(CheckoutTests.class, "Tearing down test class");
        DriverManager.quitDriver();
    }

    // @AfterMethod
    // public void tearDown(ITestResult result) {
    //     LoggerUtil.info(CheckoutTests.class, "Tearing down checkout test: " + result.getName());
    //     if (result.getStatus() == ITestResult.FAILURE) {
    //         LoggerUtil.warn(CheckoutTests.class, "Checkout test failed, capturing screenshot");
    //         TestUtil.captureScreenshot(result.getName());
    //     }
    //     DriverManager.quitDriver();
    // }

}
