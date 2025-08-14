package com.juaracoding.swaglabs.screens;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class InventoryScreen {
    private AndroidDriver driver;

    private By firstItemTitle = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc='test-Item'])[1]");

    public InventoryScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    public void clickFirstItem() {
        driver.findElement(firstItemTitle).click();
    }

}
