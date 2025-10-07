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
import com.coffeecart.pages.MenuPage;
import com.coffeecart.utils.ConfigReader;
import com.coffeecart.utils.LoggerUtil;
import com.coffeecart.utils.TestUtil;

public class CartTests {
    private MenuPage menuPage;
    private CartPage cartPage;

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
        menuPage.itemPriceMap();
    }

    // @BeforeMethod
    // @Parameters("browser")
    // public void setup(String browser) {
    //     LoggerUtil.info(CartTests.class, "Setting up cart test with browser: " + browser);
    //     DriverManager.setDriver(browser);
    //     DriverManager.getDriver().get(ConfigReader.getUrl());
    //     menuPage = new MenuPage(DriverManager.getDriver());
    // }

    @Test(priority = 1, description = "Verify cart is empty initially")
    public void testEmptyCart() {
        LoggerUtil.info(CartTests.class, "Starting testEmptyCart");
        cartPage = menuPage.openCart();
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty initially");
        LoggerUtil.info(CartTests.class, "testEmptyCart completed successfully");
    }

    @Test(priority = 2, description = "Verify cart displays added items")
    public void testCartDisplaysItems() {
        menuPage.addEspresso();
        cartPage = menuPage.openCart();
        
        Assert.assertFalse(cartPage.isCartEmpty(), "Cart should not be empty");
        Assert.assertEquals(cartPage.getCartItemsCount(), 1, "Cart should contain 1 item");
        Assert.assertTrue(cartPage.isItemInCart("Espresso"), "Espresso should be in cart");
    }

    @Test(priority = 3, description = "Verify increasing item quantity")
    public void testIncreaseItemQuantity() {
        menuPage.addEspresso();
        cartPage = menuPage.openCart();
        
        String initialTotal = cartPage.getTotalAmount();
        cartPage.increaseEspressoQuantity();
        String newTotal = cartPage.getTotalAmount();
        
        Assert.assertNotEquals(initialTotal, newTotal, "Total should change after increasing quantity");
    }

    @Test(priority = 4, description = "Verify decreasing item quantity")
    public void testDecreaseItemQuantity() {
        menuPage.addEspresso();
        cartPage = menuPage.openCart();
        cartPage.increaseEspressoQuantity();
        
        String initialTotal = cartPage.getTotalAmount();
        cartPage.decreaseEspressoQuantity();
        String newTotal = cartPage.getTotalAmount();
        
        Assert.assertNotEquals(initialTotal, newTotal, "Total should change after decreasing quantity");
    }

    @Test(priority = 5, description = "Verify checkout button is enabled with items")
    public void testCheckoutButtonEnabled() {
        menuPage.addEspresso();
        cartPage = menuPage.openCart();
        
        Assert.assertTrue(cartPage.isCheckoutButtonEnabled(), "Checkout button should be enabled with items in cart");
    }

    @Test(priority = 6, description = "Verify total after espresso item increase")
    public void testTotalPriceAddedEspresso() {
        menuPage.addEspresso();
        cartPage = menuPage.openCart();
        double espressoPrice = 10.0;
        double initialTotal = Double.parseDouble(cartPage.getTotalAmount().replace("Total: $", ""));
        cartPage.increaseEspressoQuantity();
        double newTotal = Double.parseDouble(cartPage.getTotalAmount().replace("Total: $", ""));

        Assert.assertEquals(initialTotal + espressoPrice, newTotal, "Total is not matching after adding espresso to cart");
    }

    @Test(priority = 7, description = "Verify total after espresso item decrease")
    public void testTotalPriceReducedEspresso() {
        menuPage.addEspresso();
        menuPage.addEspresso();
        cartPage = menuPage.openCart();
        double espressoPrice = 10.0;
        double initialTotal = Double.parseDouble(cartPage.getTotalAmount().replace("Total: $", ""));
        cartPage.decreaseEspressoQuantity();
        double newTotal = Double.parseDouble(cartPage.getTotalAmount().replace("Total: $", ""));

        Assert.assertEquals(initialTotal - espressoPrice, newTotal, "Total is not matching after adding espresso to cart");
    }

    @Test(priority = 8, description = "Verify discounted mocha is present in cart")
    public void testTotalPriceAddedCoffee() {
        menuPage.addEspresso();
        menuPage.addMocha();
        menuPage.addAmericano();
        menuPage.acceptPromotion();
        cartPage = menuPage.openCart();

        Assert.assertTrue(cartPage.isItemInCart("(Discounted) Mocha"));

    }

    @Test(priority = 9, description = "Verify if delete is working")
    public void testDeleteItem() {
        menuPage.addEspresso();
        menuPage.addEspresso();
        menuPage.addMocha();
        cartPage = menuPage.openCart();
        cartPage.removeAllEspresso();

        Assert.assertFalse(cartPage.isItemInCart("Espresso"), "Cart should not contain Espresso");
    }

    @Test(priority = 10, description = "Verify if total price is same")
    public void testTotalAmount() {
        menuPage.addEspresso();
        menuPage.addEspresso();
        menuPage.addCappuccino();
        String expectedTotal = "$39.00";
        cartPage = menuPage.openCart();

        Assert.assertTrue(cartPage.getTotalAmount().contains(expectedTotal), "Total price is not same");
    }

    @AfterMethod
    @Parameters("browser")
    public void clearCache(ITestResult result, String browser) {
        LoggerUtil.info(CartTests.class, "clear cache & cookies: " + result.getName());
        if (result.getStatus() == ITestResult.FAILURE) {
            LoggerUtil.warn(CartTests.class, "Test failed, capturing screenshot");
            TestUtil.captureScreenshot(result.getName(), browser);
        }
        DriverManager.clear();
    }

    @AfterClass
    public void tearDown() {
        LoggerUtil.info(CartTests.class, "Tearing down test class");
        DriverManager.quitDriver();
    }

    // @AfterMethod
    // public void tearDown(ITestResult result) {
    //     LoggerUtil.info(CartTests.class, "Tearing down cart test: " + result.getName());
    //     if (result.getStatus() == ITestResult.FAILURE) {
    //         LoggerUtil.warn(CartTests.class, "Cart test failed, capturing screenshot");
    //         TestUtil.captureScreenshot(result.getName());
    //     }
    //     DriverManager.quitDriver();
    // }

}
