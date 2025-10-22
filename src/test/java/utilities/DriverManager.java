package utilities;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public class DriverManager {
    private final boolean runServer = System.getenv("JOB_NAME") != null;

    public void buildDriver() {
        if (runServer) {
            buildRemoteDriver();
        } else {
            buildLocalDriver();
        }
    }

    public void killDriver() {
        Logs.debug("Matando al driver");
        final var driver = DriverProvaider.getInstance().get();
        if (driver != null) {
            driver.quit();
            DriverProvaider.getInstance().set(null);
        } else {
            Logs.debug("Driver ya está cerrado o no fue inicializado");
        }
    }

    private void buildRemoteDriver() {
        try {
            String appiumURL = "http://127.0.0.1:4723/";
            DesiredCapabilities caps = getDesiredLocalCapabilities();

            Logs.debug("Inicializando el driver");
            final var driver = new AndroidDriver(new URL(appiumURL), caps);

            Logs.debug("Asigando el Driver a driver provider");
            DriverProvaider.getInstance().set(driver);

        } catch (MalformedURLException e) {
            throw new RuntimeException("Error al inicializar el driver", e);
        }
    }

    private void buildLocalDriver() {
        try {
            String appiumURL = "http://127.0.0.1:4723/";
            DesiredCapabilities caps = getDesiredLocalCapabilities();

            Logs.debug("Inicializando el driver local");
            final var driver = new AndroidDriver(new URL(appiumURL), caps);

            Logs.debug("Asignando el Driver a driver provider");
            DriverProvaider.getInstance().set(driver);

        } catch (MalformedURLException e) {
            throw new RuntimeException("Error al inicializar el driver local", e);
        }
    }

    private static DesiredCapabilities getDesiredLocalCapabilities() {
        DesiredCapabilities caps = new DesiredCapabilities();
        File apk = new File("src/test/resources/apk/sauceLabs.apk");

        caps.setCapability("appium:autoGrantPermissions", true);
        caps.setCapability("appium:appWaitActivity", "com.swaglabsmobileapp.MainActivity");
        caps.setCapability("appium:platformName", "Android");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:app", apk.getAbsolutePath());

        return caps;
    }
}
