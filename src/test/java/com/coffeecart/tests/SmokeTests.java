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

import com.coffeecart.managers.DriverManager;
import com.coffeecart.pages.CartPage;
import com.coffeecart.pages.CheckoutPage;
import com.coffeecart.pages.MenuPage;
import com.coffeecart.utils.ConfigReader;
import com.coffeecart.utils.LoggerUtil;
import com.coffeecart.utils.TestUtil;

public class SmokeTests {
    private MenuPage menuPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeClass
    @Parameters("browser")
    public void beforeClass(String browser) {
        LoggerUtil.info(SmokeTests.class, "Setting up test class with browser: " + browser);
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
    //     LoggerUtil.info(SmokeTests.class, "Setting up smoke test with browser: " + browser);
    //     DriverManager.setDriver(browser);
    //     DriverManager.getDriver().get(ConfigReader.getUrl());
    //     menuPage = new MenuPage(DriverManager.getDriver());
    // }

    @Test(priority = 1, description = "End-to-end smoke test: Add item and complete checkout")
    public void testEndToEndWorkflow() {
        LoggerUtil.info(SmokeTests.class, "Starting end-to-end smoke test");
        // Add item to cart
        menuPage.addEspresso();
        
        // Verify item in cart
        cartPage = menuPage.openCart();
        Assert.assertTrue(cartPage.isItemInCart("Espresso"), "Espresso should be in cart");
        
        // Proceed to checkout
        checkoutPage = cartPage.proceedToCheckout();
        
        // Complete checkout
        checkoutPage.completeCheckout("Test User", "test@example.com");
        Assert.assertTrue(checkoutPage.isSuccessMessageDisplayed(), "Success message should be displayed");
        LoggerUtil.info(SmokeTests.class, "End-to-end smoke test completed successfully");
    }

    @Test(priority = 2, description = "Verify application loads and basic functionality works")
    public void testBasicFunctionality() {
        // Verify menu loads
        Assert.assertTrue(menuPage.isMenuPageLoaded(), "Menu page should load");
        
        // Verify items can be added
        menuPage.addCappuccino();
        cartPage = menuPage.openCart();
        Assert.assertEquals(cartPage.getCartItemsCount(), 1, "One item should be in cart");
        
        // Verify checkout is accessible
        checkoutPage = cartPage.proceedToCheckout();
        Assert.assertTrue(checkoutPage.isSubmitButtonDisplayed(), "Submit button should be visible on checkout");
    }

    @AfterMethod
    @Parameters("browser")
    public void clearCache(ITestResult result, String browser) {
        LoggerUtil.info(SmokeTests.class, "clear cache & cookies: " + result.getName());
        if (result.getStatus() == ITestResult.FAILURE) {
            LoggerUtil.warn(SmokeTests.class, "Test failed, capturing screenshot");
            TestUtil.captureScreenshot(result.getName(), browser);

        }
        
        DriverManager.clear();
    }

    @AfterClass
    public void tearDown() {
        LoggerUtil.info(SmokeTests.class, "Tearing down test class");
        DriverManager.quitDriver();
    }

    // @AfterMethod
    // public void tearDown(ITestResult result) {
    //     LoggerUtil.info(SmokeTests.class, "Tearing down smoke test: " + result.getName());
    //     if (result.getStatus() == ITestResult.FAILURE) {
    //         LoggerUtil.warn(SmokeTests.class, "Smoke test failed, capturing screenshot");
    //     }
    //     DriverManager.quitDriver();
    // }
}
