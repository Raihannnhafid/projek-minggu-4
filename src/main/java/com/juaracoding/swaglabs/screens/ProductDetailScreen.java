package com.juaracoding.swaglabs.screens;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class ProductDetailScreen {
    private AndroidDriver driver;

    // Lokator gambar di halaman detail produk
    private By productImageDetail = AppiumBy.xpath("//android.widget.ImageView");

    public ProductDetailScreen(AndroidDriver driver){
        this.driver = driver;
    }

    public WebElement getProductImage() {
        return driver.findElement(productImageDetail);
    }
}
