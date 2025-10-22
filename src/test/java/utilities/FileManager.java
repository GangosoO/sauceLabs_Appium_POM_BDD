package utilities;

import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.jsoup.Jsoup;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {
    private static final String screenshotPath = "src/test/resources/screenshots";
    private static final String pageSourcePath = "src/test/resources/pageStructure";

    public static void getScreenshot(String screenshotName) {
        Logs.debug("Tomando screenshot");

        AndroidDriver driver = DriverProvaider.getInstance().get();
        if (driver == null) {
            Logs.error("Driver es null, no se puede tomar screenshot");
            return;
        }

        final var screenshotFile = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        final var path = String.format("%s/%s.png", screenshotPath, screenshotName);

        try {
            FileUtils.copyFile(screenshotFile, new File(path));
        } catch (IOException ioException) {
            Logs.error("Error al tomar screenshot: %s", ioException.getLocalizedMessage());
        }
    }

    public static void getPageSource(String fileName) {
        Logs.debug("Tomando page source");

        AndroidDriver driver = DriverProvaider.getInstance().get();
        if (driver == null) {
            Logs.error("Driver es null, no se puede tomar page source");
            return;
        }

        final var path = String.format("%s/%s.xml", pageSourcePath, fileName);

        try {
            final var file = new File(path);

            Logs.debug("Creando los directorios padres si es que no existen");
            if (file.getParentFile().mkdirs()) {
                final var fileWrite = new FileWriter(file);
                final var pageSource = driver.getPageSource();
                if (pageSource != null) {
                    fileWrite.write(Jsoup.parse(pageSource).toString());
                }
                fileWrite.close();
            }
        } catch (IOException ioException) {
            Logs.error("Error al tomar el page source: %s", ioException.getLocalizedMessage());
        }
    }

    public static void deletedPreviousEvidence() {
        try {
            Logs.debug("Borrando las carpetas de evidencias");
            FileUtils.deleteDirectory(new File(screenshotPath));
            FileUtils.deleteDirectory(new File(pageSourcePath));
        } catch (IOException ioException) {
            Logs.error("Error al borrar las evidencias: %s", ioException.getLocalizedMessage());
        }
    }

    public static void attachScreenshot(Scenario scenario) {
        final var screenshotFile = ((TakesScreenshot) new DriverProvaider().get()).getScreenshotAs(OutputType.BYTES);

        scenario.attach(
                screenshotFile,
                "image/png",
                scenario.getName()
        );
    }

    public static void attachPageSource(Scenario scenario) {
        final var pageSource = new DriverProvaider().get().getPageSource();
        final var parsedPageSource = Jsoup.parse(pageSource).toString();

        scenario.attach(
                parsedPageSource,
                "text/plain",
                scenario.getName()
        );
    }
}
