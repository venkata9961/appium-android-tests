package com.example.mobile.Tests;

import com.example.mobile.Base.BaseMobileTest;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SettingsAppTest extends BaseMobileTest {

    // The ONE test required for today: launch the app and verify it is running
    @Test
    public void settingsAppLaunches() {
        String currentPackage = driver.getCurrentPackage();
        System.out.println("Package : " + currentPackage);
        System.out.println("Activity: " + driver.currentActivity());
        System.out.println("Screen  : " + driver.manage().window().getSize());

        Assert.assertEquals(currentPackage, "com.android.settings");
        Assert.assertTrue(driver.getPageSource().contains("com.android.settings"),
                "UI hierarchy should contain Settings elements");
    }

    // Find, tap, navigate back. Adjust the text after you have inspected your own emulator.
    @Test
    public void canOpenNetworkAndGoBack() {
        String startActivity = driver.currentActivity();

        By network = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Network\")");
        WebElement item = wait.until(ExpectedConditions.elementToBeClickable(network));
        item.click();

        wait.until(d -> !d.equals(null) && !driver.currentActivity().equals(startActivity));
        System.out.println("Now on: " + driver.currentActivity());

        driver.navigate().back();
        wait.until(d -> driver.currentActivity().equals(startActivity));
    }

    // Scroll a list until an item appears
    @Test
    public void canScrollToAbout() {
        By about = AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().textContains(\"About\"))");

        WebElement item = driver.findElement(about);
        System.out.println("Found: " + item.getText());
        Assert.assertTrue(item.getText().contains("About"));
    }
}
