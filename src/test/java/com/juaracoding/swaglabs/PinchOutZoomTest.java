package com.juaracoding.swaglabs;

import java.net.MalformedURLException;

import org.testng.annotations.Test;

import com.juaracoding.swaglabs.screens.InventoryScreen;
import com.juaracoding.swaglabs.screens.LoginScreen;
import com.juaracoding.swaglabs.utils.DriverUtil;
import com.juaracoding.swaglabs.utils.GestureUtil;

public class PinchOutZoomTest {

    @Test
    public void test() throws MalformedURLException, InterruptedException {
        DriverUtil driverUtil = new DriverUtil();
        LoginScreen loginScreen = new LoginScreen(driverUtil.getDriver());
        InventoryScreen inventoryScreen = new InventoryScreen(driverUtil.getDriver());
        GestureUtil gestureUtil = new GestureUtil(driverUtil.getDriver());

        // Step: Login with username and password
        loginScreen.login("standard_user", "secret_sauce");

        // ambil elemen produk pertama
        inventoryScreen.clickFirstItem();

        gestureUtil.pinchOutWithBounds("[66,497][1014,1683]");
        Thread.sleep(3000);
        driverUtil.quitApp();
    }
}
