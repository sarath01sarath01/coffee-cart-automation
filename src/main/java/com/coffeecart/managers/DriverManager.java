package com.coffeecart.managers;

import com.coffeecart.utils.ConfigReader;
import com.coffeecart.utils.LoggerUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public class DriverManager {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void setDriver(String browserName) {
        LoggerUtil.info(DriverManager.class, "Setting up driver for browser: " + browserName);
        switch (browserName.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                driver.set(new ChromeDriver(chromeOptions));
                LoggerUtil.info(DriverManager.class, "Chrome driver initialized successfully");
                break;
                
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--disable-notifications");
                driver.set(new FirefoxDriver(firefoxOptions));
                LoggerUtil.info(DriverManager.class, "Firefox driver initialized successfully");
                break;
                
            default:
                LoggerUtil.error(DriverManager.class, "Browser not supported: " + browserName);
                throw new IllegalArgumentException("Browser not supported: " + browserName);
        }

        getDriver(browserName).manage().window().maximize();
        getDriver(browserName).manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
        getDriver(browserName).manage().deleteAllCookies();
    }

    public static WebDriver getDriver(String browserName) {
        if(driver.get() == null) {
            setDriver(browserName);
        }
        return driver.get();
    }

    public static void clear() {
        driver.get().manage().deleteAllCookies();
        driver.get().navigate().refresh();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            LoggerUtil.info(DriverManager.class, "Quitting driver");
            driver.get().quit();
            driver.remove();
        }
    }
}