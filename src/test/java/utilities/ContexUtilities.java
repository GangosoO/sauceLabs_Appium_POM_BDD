package utilities;

import io.appium.java_client.android.AndroidDriver;

public class ContexUtilities {
    private static AndroidDriver getDriver() {
        return DriverProvaider.getInstance().get();
    }

    public static void switchWebContext() {
        final var driver = getDriver();
        final var setContext = driver.getContextHandles(); // retorna un set
        Logs.debug("Set Context: %s", setContext);

        for (var context : setContext) {
            if (context.contains("WEBVIEW")) {
                Logs.debug("Cambiando a contexto: %s", context);
                driver.context(context);
            }
        }
    }

    public static void switchNativeContext() {
        final var driver = getDriver();
        final var setContext = driver.getContextHandles(); // retorna un set
        Logs.debug("Set Context: %s", setContext);

        for (var context : setContext) {
            if (context.contains("NATIVE_APP")) {
                Logs.debug("Cambiando a contexto: %s", context);
                driver.context(context);
            }
        }
    }
}
