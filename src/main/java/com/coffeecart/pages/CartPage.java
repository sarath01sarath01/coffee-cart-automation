package com.coffeecart.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.coffeecart.utils.LoggerUtil;
import java.util.List;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage{

    @FindBy(xpath = "(//ul)[3]/li[@class='list-item']")
    private List<WebElement> cartItems;

    @FindBy(css = ".pay")
    private WebElement totalButton;

    @FindBy(css = "[data-test='checkout']")
    private WebElement checkoutButton;

    @FindBy(xpath = "(//ul)[3]/li[@class='list-item']/div[1]")
    private List<WebElement> itemNames;

    @FindBy(xpath = "(//ul)[3]//span[@class='unit-desc']")
    private List<WebElement> itemPrices;

    @FindBy(xpath = "(//ul)[3]//button[@aria-label='Add one Espresso']")
    private WebElement addEspressoButton;
    
    @FindBy(xpath = "(//ul)[3]//button[@aria-label='Remove one Espresso']")
    private WebElement removeEspressoButton;

    @FindBy(xpath = "//p[contains(text(), 'No coffee')]")
    private WebElement emptyCartMessage;

    @FindBy(css = "a[aria-label='Menu page']")
    private WebElement menuLink;

    @FindBy(xpath = "//button[@aria-label='Remove all Espresso']")
    private WebElement removeAllEspressoButton;


    public CartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        LoggerUtil.info(getClass(), "CartPage initialized");
    }

    public int getCartItemsCount() {
        return cartItems.size();
    }

    public boolean isItemInCart(String itemName) {
        return itemNames.stream()
                .anyMatch(element -> getText(element).contains(itemName));
    }

    public String getTotalAmount() {
        return getText(totalButton);
    }

    public boolean isCartEmpty() {
        return isElementDisplayed(emptyCartMessage);
    }

    public MenuPage goBackToMenu() {
        click(menuLink);
        return new MenuPage(driver);
    }

    public boolean isCheckoutButtonEnabled() {
        return checkoutButton.isEnabled();
    }

    public void increaseEspressoQuantity() {
        LoggerUtil.info(getClass(), "Increasing Espresso quantity");
        click(addEspressoButton);
    }

    public void decreaseEspressoQuantity() {
        LoggerUtil.info(getClass(), "Decreasing Espresso quantity");
        click(removeEspressoButton);
    }

    public void removeAllEspresso() {
        LoggerUtil.info(getClass(), "Removing all Espresso");
        click(removeAllEspressoButton);
    }

    public CheckoutPage proceedToCheckout() {
        LoggerUtil.info(getClass(), "Proceeding to checkout");
        click(checkoutButton);
        return new CheckoutPage(driver);
    }

}
