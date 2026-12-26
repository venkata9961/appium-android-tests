package com.example.mobile.Base;

import java.net.URI;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseMobileTest {

    protected AndroidDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void startSession() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("Android Emulator")
                .setAppPackage("com.android.settings")      // the built-in Settings app
                .setAppActivity(".Settings")                // its starting screen
                .setNoReset(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        // Optional: choose a specific device with -Dudid=<id from "adb devices">
        String udid = System.getProperty("udid");
        if (udid != null && !udid.isBlank()) {
            options.setUdid(udid);
        }

        String serverUrl = System.getProperty("appium.url", "http://127.0.0.1:4723");
        driver = new AndroidDriver(URI.create(serverUrl).toURL(), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    @AfterMethod(alwaysRun = true)
    public void endSession() {
        if (driver != null) {
            driver.quit();
        }
    }
}
