package com.coffeecart.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.coffeecart.utils.LoggerUtil;
import org.openqa.selenium.WebElement;

public class CheckoutPage extends BasePage {

    @FindBy(id = "name")
    private WebElement nameInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "submit-payment")
    private WebElement submitButton;

    @FindBy(css = ".snackbar")
    private WebElement successMessage;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        LoggerUtil.info(getClass(), "CheckoutPage initialized");
    }

    public void enterName(String name) {
        sendKeys(nameInput, name);
    }

    public void enterEmail(String email) {
        sendKeys(emailInput, email);
    }

    public void submitOrder() {
        LoggerUtil.info(CheckoutPage.class, "Submitting order");
        click(submitButton);
    }

    public boolean isSubmitButtonDisplayed() {
        return isElementDisplayed(submitButton);
    }

    public boolean isSuccessMessageDisplayed() {
        return isElementDisplayed(successMessage);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

     public void completeCheckout(String name, String email) {
        LoggerUtil.info(CheckoutPage.class, "Completing checkout for: " + name);
        enterName(name);
        enterEmail(email);
        submitOrder();
    }


}
