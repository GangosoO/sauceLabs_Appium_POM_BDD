package pages;

import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.BasePage;
import utilities.Gentures;
import utilities.Logs;

import java.util.List;

public class ItemDetailPage extends BasePage {
    private final By backProductsButton = AppiumBy.accessibilityId("test-BACK TO PRODUCTS");
    private final By itemTitle = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Description\"]/android.widget.TextView[1]");
    private final By itemDescription = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Description\"]/android.widget.TextView[2]");
    private final By imageItem = AppiumBy.accessibilityId("test-Image Container");
    private final By precioItem = AppiumBy.accessibilityId("test-Price");
    private final By addCartButton = AppiumBy.accessibilityId("test-ADD TO CART");
    private final By canvas = AppiumBy
            .androidUIAutomator("className(\"android.widget.ScrollView\").description(\"test-Inventory item page\")");

    private WebElement getTitleElement() {
        return find(itemTitle);
    }

    private WebElement getDescriptionElement() {
        List<WebElement> elements = findAll(itemDescription);
        if (elements.isEmpty()) {
            Logs.warning("No se encontró ningún elemento de descripción");
            return null;
        }
        return elements.get(0);
    }

    @Override

    public void waitPageToLoad() {
        waitPage(backProductsButton, this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la pagina del detalle del Item");

        Assertions.assertAll(
                () -> Assertions.assertTrue(find(backProductsButton).isDisplayed()),
                () -> Assertions.assertTrue(find(imageItem).isDisplayed()),
                () -> Assertions.assertTrue(find(precioItem).isDisplayed()),
                () -> Assertions.assertTrue(getTitleElement().isDisplayed())
        );

        WebElement descriptionElement = getDescriptionElement();
        if (descriptionElement != null) {
            Assertions.assertTrue(descriptionElement.isDisplayed());
        } else {
            Logs.warning("El elemento de descripción no está disponible");
        }

        Gentures.swipeVertical(50, 70, 30, find(canvas));
        Assertions.assertTrue(find(addCartButton).isDisplayed());
    }

    public void clickBackToProducts() {
        Logs.info("Haciendo Click en BackToProducts");
        find(backProductsButton).click();
    }

    public void verifyItemInfo(String itemName, double expectedPrice) {
        Logs.info("Verificar la informacion del Item");

        final var priceDollar = find(precioItem).getText();
        final var priceNoDollar = Double.parseDouble(priceDollar.replace("$", ""));

        Assertions.assertAll(
                () -> Assertions.assertEquals(getTitleElement().getText(), itemName),
                () -> Assertions.assertEquals(priceNoDollar, expectedPrice)
        );
    }
}
