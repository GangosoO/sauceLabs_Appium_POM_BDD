package pages;

import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Gentures;
import utilities.Logs;

import java.util.List;

public class ShoppingPage extends BasePage {
    private final By title = AppiumBy.androidUIAutomator("text(\"PRODUCTS\")");
    private final By filterButton = AppiumBy.accessibilityId("test-Modal Selector Button");
    private final By toggleView = AppiumBy.accessibilityId("test-Toggle");
    private final By dropZone = AppiumBy.accessibilityId("test-Cart drop zone");

    //List
    private final By itemList = AppiumBy.accessibilityId("test-PRODUCTS");
    private final By imageList = AppiumBy.androidUIAutomator("description(\"test-Item\")" +
            ".childSelector(className(\"android.widget.ImageView\"))");
    private final By handleList = AppiumBy.accessibilityId("test-Drag Handle");

    @Override
    public void waitPageToLoad() {
        waitPage(title, this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la pagina de Shopping");

        Assertions.assertAll(
                () -> Assertions.assertTrue(find(title).isDisplayed()),
                () -> Assertions.assertTrue(find(filterButton).isDisplayed()),
                () -> Assertions.assertTrue(find(toggleView).isDisplayed()),
                () -> Assertions.assertTrue(find(itemList).isDisplayed())
        );
    }

    public void clickItemImage(int index) {
        Logs.info("Haciendo click en la imagen del item segun su index");
        findAll(imageList).get(index).click();
    }

    public void changeViewMode() {
        find(toggleView).click();

        Logs.info("Esperamos ques se ordene la lista");
        sleep(1500);
    }

    public void addToCartDrag(List<Integer> listIndex) {
        Logs.info("Arrastrando el item hacia la barra para agregar al carrito segun index");
        final var handleListElements = findAll(handleList);
        final var destinyElement = find(dropZone);

        for (var index : listIndex) {
            final var originElement = handleListElements.get(index);
            Gentures.dragTo(originElement, destinyElement);
        }
    }
}
