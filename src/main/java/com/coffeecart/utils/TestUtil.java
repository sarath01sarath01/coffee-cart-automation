package com.coffeecart.utils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.coffeecart.managers.DriverManager;

public class TestUtil {

    public static String captureScreenshot(String testName, String browser) {
        LoggerUtil.info(TestUtil.class, "Capturing screenshot for test: " + testName);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String screenshotName = testName + "_" + timestamp + ".png";
        String screenshotPath = ConfigReader.getProperty("screenshot.path") + screenshotName;
        
        try {
            File screenshot = ((TakesScreenshot) DriverManager.getDriver(browser)).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(screenshot, new File(screenshotPath));
            LoggerUtil.info(TestUtil.class, "Screenshot saved: " + screenshotPath);
            return screenshotPath;
        } catch (IOException e) {
            LoggerUtil.error(TestUtil.class, "Failed to capture screenshot", e);
            throw new RuntimeException("Failed to capture screenshot: " + e.getMessage());
        }
    }

}
