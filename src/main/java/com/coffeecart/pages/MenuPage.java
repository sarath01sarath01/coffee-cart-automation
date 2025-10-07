package com.coffeecart.pages;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.coffeecart.utils.LoggerUtil;
import java.util.Map;
public class MenuPage extends BasePage {

    @FindBy(css = "[data-test='Espresso']")
    private WebElement espressoItem;

    @FindBy(css = "[data-test='Espresso_Macchiato']")
    private WebElement espressoMacchiatoItem;

    @FindBy(css = "[data-test='Cappuccino']")
    private WebElement cappuccinoItem;

    @FindBy(css = "[data-test='Mocha']")
    private WebElement mochaItem;
    
    @FindBy(css = "[data-test='Flat_White']")
    private WebElement flatWhiteItem;
    
    @FindBy(css = "[data-test='Americano']")
    private WebElement americanoItem;

    @FindBy(css = "[data-test='Cafe_Latte']")
    private WebElement cafeLatteItem;

    @FindBy(css = "[data-test='Espresso_Con Panna']")
    private WebElement espressoConPannaItem;

    @FindBy(css = "[data-test='Cafe_Breve']")
    private WebElement cafeBreveItem;

    @FindBy(css = "a[aria-label='Cart page']")
    private WebElement cartButton;

    @FindBy(css = ".cup")
    private List<WebElement> coffeeItems;

    @FindBy(xpath = "//h4")
    private List<WebElement> coffeeItemsNamesAndPrices;
    
    @FindBy(css = ".pay")
    private WebElement totalButton;

    @FindBy(css = ".promo")
    private WebElement promoElement;

    @FindBy(css = ".yes")
    private WebElement yesButton;

    private static Map<String, String> coffeeItemsMap;

    public MenuPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        coffeeItemsMap = new HashMap<>();
        LoggerUtil.info(getClass(), "MenuPage initialized");
    }

    public void addEspresso() {
        LoggerUtil.info(getClass(), "Adding Espresso to the cart");
        click(espressoItem);
    }

    public void addEspressoMacchiato() {
        LoggerUtil.info(getClass(), "Adding Espresso Macchiato to the cart");
        click(espressoMacchiatoItem);
    }

    public void addCappuccino() {
        LoggerUtil.info(getClass(), "Adding Cappuccino to the cart");
        click(cappuccinoItem);
    }

    public void addMocha() {
        LoggerUtil.info(getClass(), "Adding Mocha to the cart");
        click(mochaItem);
    }

    public void addFlatWhite() {
        LoggerUtil.info(getClass(), "Adding Flat White to the cart");
        click(flatWhiteItem);
    }

    public void addAmericano() {
        LoggerUtil.info(getClass(), "Adding Americano to the cart");
        click(americanoItem);
    }

    public void addCafeLatte() {
        LoggerUtil.info(getClass(), "Adding Cafe Latte to the cart");
        click(cafeLatteItem);
    }

    public void addEspressoConPanna() {
        LoggerUtil.info(getClass(), "Adding Espresso Con Panna to the cart");
        click(espressoConPannaItem);
    }

    public void addCafeBreve() {
        LoggerUtil.info(getClass(), "Adding Cafe Breve to the cart");
        click(cafeBreveItem);
    }

    public void acceptPromotion() {
        LoggerUtil.info(getClass(), "Accepting promotion");
        click(yesButton);
    }

    public int getCoffeeItemsCount() {
        return coffeeItems.size();
    }

    public String getTotalAmount() {
        return getText(totalButton);
    }

    public CartPage openCart() {
        LoggerUtil.info(MenuPage.class, "Opening cart");
        click(cartButton);
        return new CartPage(driver);
    }

    public boolean isMenuPageLoaded() {
        boolean isLoaded = isElementDisplayed(espressoItem);
        LoggerUtil.info(getClass(), "Menu page loaded:: " + isLoaded);
        return isLoaded;
    }

    public boolean isItemOnPage(String item) {
        for(WebElement coffeeItem : coffeeItems) {
            if(coffeeItem.findElement(By.cssSelector(".cup-body")).getAttribute("aria-label").equals(item)) {
                return true;
            }
        }
        return false;
    }

    public void itemPriceMap() {
        for(WebElement coffeeItem : coffeeItemsNamesAndPrices) {
            String itemName = coffeeItem.getText().split("\n")[0].trim();
            String itemPrice = coffeeItem.findElement(By.tagName("small")).getText().replaceAll(".00", "").replaceAll("\\$", "");
            coffeeItemsMap.put(itemName, itemPrice);
        }
    }

    public boolean isItemPriceCorrect(String item, double price) {
        String itemPrice = coffeeItemsMap.get(item);
        return itemPrice.equals(String.valueOf(price).replace(".0", ""));
    }

    public boolean isPromotionDisplayed() {
        return isElementDisplayed(promoElement);
    }




}
