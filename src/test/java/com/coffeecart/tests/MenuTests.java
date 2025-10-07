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
import com.coffeecart.pages.MenuPage;
import com.coffeecart.utils.ConfigReader;
import com.coffeecart.utils.LoggerUtil;
import com.coffeecart.utils.TestUtil;

public class MenuTests extends TestDataProvider{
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
    //     LoggerUtil.info(MenuTests.class, "Setting up test with browser: " + browser);
    //     DriverManager.setDriver(browser);
    //     DriverManager.getDriver().get(ConfigReader.getUrl());
    //     menuPage = new MenuPage(DriverManager.getDriver());
    //     menuPage.itemPriceMap();
    // }

    @Test(priority = 1, description = "Verify menu page loads correctly")
    public void testMenuPageLoads() {
        LoggerUtil.info(getClass(), "Verifying menu page loads");
        Assert.assertTrue(menuPage.isMenuPageLoaded(), "Menu page did not load correctly");
    }

    @Test(priority = 2, description = "Verify coffee items are displayed")
    public void testCoffeeItemsDisplay() {
        int itemCount = menuPage.getCoffeeItemsCount();
        Assert.assertTrue(itemCount > 0, "No coffee items found on menu");
        Assert.assertEquals(itemCount, 9, "Expected 9 coffee items");
    }

    @Test(priority = 3, description = "Verify adding Espresso to cart")
    public void testAddEspressoToCart() {
        menuPage.addEspresso();
        cartPage = menuPage.openCart();
        // Assert.assertEquals(cartPage.getCartItemsCount(), 1, "Espresso was not added to cart");
        Assert.assertTrue(cartPage.isItemInCart("Espresso"), "Espresso not found in cart");
    }

    @Test(priority = 4, description = "Verify adding Cappuccino to cart")
    public void testAddCappuccinoToCart() {
        menuPage.addCappuccino();
        cartPage = menuPage.openCart();
        Assert.assertTrue(cartPage.isItemInCart("Cappuccino"), "Cappuccino not found in cart");
    }

    @Test(priority = 5, description = "Verify adding multiple items to cart")
    public void testAddMultipleItemsToCart() {
        menuPage.addEspresso();
        menuPage.addCappuccino();
        menuPage.addMocha();
        
        cartPage = menuPage.openCart();
        Assert.assertEquals(cartPage.getCartItemsCount(), 3, "Not all items were added to cart");
        Assert.assertTrue(cartPage.isItemInCart("Espresso"), "Espresso not found in cart");
        Assert.assertTrue(cartPage.isItemInCart("Cappuccino"), "Cappuccino not found in cart");
        Assert.assertTrue(cartPage.isItemInCart("Mocha"), "Mocha not found in cart");
    }

    @Test(priority = 6, description = "Verify all items present in page", dataProvider = "coffeeItems")
    public void testAllItemsPresent(String item, double price) {
        Assert.assertTrue(menuPage.isItemOnPage(item), item + " not found in menu");
    }

    @Test(priority = 7, description = "Verify all items prices in page", dataProvider = "coffeeItems")
    public void testAllItemsPrices(String item, double price) {
        Assert.assertTrue(menuPage.isItemPriceCorrect(item, price), item + " price is not correct");
    }

    @Test(priority = 8, description = "Verify if total price is same")
    public void testTotalAmount() {
        menuPage.addEspresso();
        menuPage.addEspresso();
        menuPage.addCappuccino();
        String expectedTotal = "$39.00";

        Assert.assertTrue(menuPage.getTotalAmount().contains(expectedTotal), "Total price is not same");
    }

    @Test(priority = 9, description = "Verify if promotion opens on selecting 3 items")
    public void testPromotionOpens() {
        menuPage.addEspresso();
        menuPage.addEspresso();
        menuPage.addCappuccino();

        Assert.assertTrue(menuPage.isPromotionDisplayed(), "Promotion is not open");
    }

    @Test(priority = 10, description = "Verify if mocha is added to cart at a discounted price")
    public void testMochaAddedAtDiscount() {
        
        double beforePromotionPrice = 39.0;
        double mochaPrice = 8.0;
        double mochaDiscountPercantage = 50.0;
        double discountedMochaPrice = mochaPrice * mochaDiscountPercantage / 100.0;
        double totalPrice = beforePromotionPrice + discountedMochaPrice;
        
        menuPage.addEspresso();
        menuPage.addEspresso();
        menuPage.addCappuccino();
        menuPage.acceptPromotion();
        
        Assert.assertTrue(menuPage.getTotalAmount().contains(String.valueOf(totalPrice)), "Total price is not same");
    }

    @AfterMethod
    @Parameters("browser")
    public void clearCache(ITestResult result, String browser) {
        LoggerUtil.info(MenuTests.class, "clear cache & cookies: " + result.getName());
        if (result.getStatus() == ITestResult.FAILURE) {
            LoggerUtil.warn(MenuTests.class, "Test failed, capturing screenshot");
            TestUtil.captureScreenshot(result.getName(), browser);
        }
        
        DriverManager.clear();
    }

    @AfterClass
    public void tearDown() {
        LoggerUtil.info(MenuTests.class, "Tearing down test class");
        DriverManager.quitDriver();
    }

    // @AfterMethod
    // public void tearDown(ITestResult result) {
    //     LoggerUtil.info(MenuTests.class, "Tearing down test: " + result.getName());
    //     if (result.getStatus() == ITestResult.FAILURE) {
    //         LoggerUtil.warn(MenuTests.class, "Test failed, capturing screenshot");
    //         TestUtil.captureScreenshot(result.getName());
    //     }
    //     DriverManager.quitDriver();
    // }

}
