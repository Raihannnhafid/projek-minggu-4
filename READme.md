# SwagLabs Mobile – Pinch‑Out (Zoom In) Automation

An Appium 2 + Java + TestNG + W3C PointerInput example that:
- Logs in to the SwagLabs Mobile App
- Opens a product detail page
- Performs a pinch-out (zoom in) gesture on the product image

    ⚠️ **Important**: 
    The product image in the SwagLabs sample app is a static ImageView without a scale gesture listener.
    Visually, there may be **no zoom effect**, even though the multi-touch gesture is sent successfully
    

---

## Prerequisites
- Java 17
- Maven 3.9+
- Appium Server 2.x 
    ```
    npm install -g appium
    ```
- Appium UIAutomator2 driver (appium driver install uiautomator2)
- Android SDK / Android Studio Emulator **or** a real Android device
- SwagLabs Mobile App installed (com.swaglabsmobileapp). 
    ```
    If not installed, see DriverUtil notes to supply an APK path.
    ```
---
## Quick Start
1. **Start the emulator** or connect a real Android device.
2. Run the Appium server (default):
    ```
    appium
    ```
3. Clone and run test:
    ```
    git clone https://github.com/Raihannnhafid/projek-minggu-4.git
    cd projek-minggu-4
    code .
    ```
4. Run a single test class
    ```
    mvn -Dtest=com.juaracoding.swaglabs.PinchOutZoomTest test
    ```