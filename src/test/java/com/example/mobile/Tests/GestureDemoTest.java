package com.example.mobile.Tests;

import com.example.mobile.Base.BaseMobileTest;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import java.util.Map;

public class GestureDemoTest extends BaseMobileTest {

    @Test
    public void scrollAndSwipeGestures() {
        Dimension size = driver.manage().window().getSize();

        // Scroll the list down inside the middle of the screen
        Object canScrollMore = driver.executeScript("mobile: scrollGesture", Map.of(
                "left", size.width / 4,
                "top", size.height / 4,
                "width", size.width / 2,
                "height", size.height / 2,
                "direction", "down",
                "percent", 0.8));
        System.out.println("Can scroll more: " + canScrollMore);

        // Swipe back up
        driver.executeScript("mobile: swipeGesture", Map.of(
                "left", size.width / 4,
                "top", size.height / 4,
                "width", size.width / 2,
                "height", size.height / 2,
                "direction", "up",
                "percent", 0.8));
    }

    @Test
    public void tapAndLongPressFirstItem() {
        WebElement first = waitVisible(AppiumBy.className("android.widget.TextView"));
        String elementId = ((RemoteWebElement) first).getId();
        System.out.println("First TextView: " + first.getText());

        driver.executeScript("mobile: longClickGesture", Map.of(
                "elementId", elementId,
                "duration", 800));
    }
}
