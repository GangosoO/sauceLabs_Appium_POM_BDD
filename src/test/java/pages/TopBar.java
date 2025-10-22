package pages;

import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Logs;

public class TopBar extends BasePage {
    private final By burguerButton = AppiumBy.accessibilityId("test-Menu");
    private final By itemCartCountLabel = AppiumBy
            .androidUIAutomator("description(\"test-Cart\").childSelector(className(\"android.widget.TextView\"))");
    private final By checkoutButton = AppiumBy.accessibilityId("test-Cart");

    @Override
    public void waitPageToLoad() {

    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la barra superior");

        Assertions.assertAll(
                () -> Assertions.assertTrue(find(burguerButton).isDisplayed()),
                () -> Assertions.assertTrue(find(checkoutButton).isDisplayed())
        );
    }

    public void openBurgerMenu() {
        Logs.info("Abrieldo el Burger menu");
        find(burguerButton).click();
    }

    public void verifyItemCount(int expected) {
        Logs.info("Verificando la cantidad de items en el carrito: %d", expected);
        Assertions.assertEquals(Integer.parseInt(find(itemCartCountLabel).getText()), expected);
    }

    public void clickCheckout() {
        find(checkoutButton).click();
    }
}
