package utilities;

import io.appium.java_client.android.AndroidDriver;

public class DriverProvaider {
    private static final ThreadLocal<AndroidDriver> threadLocal = new ThreadLocal<>();
    private static final DriverProvaider instance = new DriverProvaider();

    DriverProvaider() {
        // Constructor privado para singleton
    }

    public static DriverProvaider getInstance() {
        return instance;
    }

    public void set(AndroidDriver driver) {
        threadLocal.set(driver);
    }

    public AndroidDriver get() {
        return threadLocal.get();
    }
}
