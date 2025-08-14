package com.juaracoding.swaglabs.utils;

import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import io.appium.java_client.android.AndroidDriver;

import java.time.Duration;
import java.util.Arrays;

public class GestureUtil {
    private AndroidDriver driver;

    public GestureUtil(AndroidDriver driver) {
        this.driver = driver;
    }

    public void pinchOutWithBounds(String bounds) {
        // Parsing bounds dari string "[66,497][1014,1683]"
        bounds = bounds.replace("[", "").replace("]", ",");
        String[] coords = bounds.split(",");
        int x1 = Integer.parseInt(coords[0]);
        int y1 = Integer.parseInt(coords[1]);
        int x2 = Integer.parseInt(coords[2]);
        int y2 = Integer.parseInt(coords[3]);

        // Hitung center
        int centerX = (x1 + x2) / 2;
        int centerY = (y1 + y2) / 2;

        // Jarak zoom (semakin besar semakin lebar efeknya)
        int offset = 250;

        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger2");

        Sequence seq1 = new Sequence(finger1, 1)
                .addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY))
                .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger1.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(),
                        centerX - offset, centerY - offset))
                .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        Sequence seq2 = new Sequence(finger2, 1)
                .addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY))
                .addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger2.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(),
                        centerX + offset, centerY + offset))
                .addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(seq1, seq2));
    }
}
