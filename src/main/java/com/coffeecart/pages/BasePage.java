package com.coffeecart.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.coffeecart.utils.ConfigReader;
import com.coffeecart.utils.LoggerUtil;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    protected void click(WebElement element) {
        LoggerUtil.info(getClass(), "Clicking element:: " + element.toString());
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void sendKeys(WebElement element, String text) {
        LoggerUtil.info(getClass(), "Sending keys to:: " + element.toString() + ", text is:: " + text.toString());
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        LoggerUtil.info(getClass(), "Getting text from:: " + element.toString());
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText();
    }

    protected boolean isElementDisplayed(WebElement element) {
        LoggerUtil.info(getClass(), "Checking if element is displayed:: " + element.toString());
        try {
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (Exception e) {
            LoggerUtil.error(getClass(), "Element is not displayed:: " + element.toString(), e);
            return false;
        }
    }

}
