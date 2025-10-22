package pages;

import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Gentures;
import utilities.Logs;

public class YourCartPage extends BasePage {
    public YourCartPage() {
        super(10); // aumentar timeout específico para esta página
    }

    private final By itemList = AppiumBy.accessibilityId("test-Item");
    private final By deleteButton = AppiumBy.accessibilityId("test-Delete");
    private final By checkoutButton = AppiumBy.accessibilityId("test-CHECKOUT");
    private final By canvas = AppiumBy.accessibilityId("test-Cart Content");

    @Override
    public void waitPageToLoad() {
        waitPage(canvas, this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Esperando que la pagina de your cart cargue");

        Assertions.assertAll(
                () -> Assertions.assertTrue(find(canvas).isDisplayed())
        );
    }

    public void deleteItemFromList(int index) {
        Logs.info("Eliminando un item de la lista por su index");
        final var canvas = findAll(itemList).get(index);
        Gentures.swipeHorizontal(50, 60, 20, canvas);

        Logs.info("Haciendo tap en el boton del tacho");
        Gentures.tap(find(deleteButton));
    }

    public void clickCheckout() {
        Logs.info("Haciendo click en el boton de checkout");
        Gentures.swipeVertical(50, 80, 40, find(canvas));
        find(checkoutButton).click();
    }
}
