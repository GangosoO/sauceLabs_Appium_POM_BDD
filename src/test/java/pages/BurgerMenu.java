package pages;

import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Logs;

public class BurgerMenu extends BasePage {
    private final By logoutButtom = AppiumBy.accessibilityId("test-LOGOUT");
    private final By closeButton = AppiumBy.accessibilityId("test-Close");

    @Override
    public void waitPageToLoad() {
        waitPage(logoutButtom, this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando el Burger menu");
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(logoutButtom).isDisplayed())
        );
    }

    public void clickCloseX() {
        Logs.info("Haciendo click en X del bueger menu");
        find(closeButton).click();
    }

    public void clicklLogout() {
        Logs.info("Haciendo click en X del bueger menu");
        find(logoutButtom).click();
    }
}
