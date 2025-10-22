package pages;

import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Gentures;
import utilities.Logs;

public class LoginPage extends BasePage {
    private final By usernameInput = AppiumBy.accessibilityId("test-Username");
    private final By passwordInput = AppiumBy.accessibilityId("test-Password");
    private final By ButtonInput = AppiumBy.accessibilityId("test-LOGIN");
    private final By errorMessage = AppiumBy.androidUIAutomator("description(\"test-Error message\")" +
            ".childSelector(className(\"android.widget.TextView\"))\n");
    private final By standardUserLabel = AppiumBy.accessibilityId("test-standard_user");
    private final By lockedOutUserLabel = AppiumBy.accessibilityId("test-locked_out_user");
    private final By problemUserLabel = AppiumBy.accessibilityId("test-problem_user");
    private final By secretSauceLabel = AppiumBy.androidUIAutomator("text(\"secret_sauce\")");
    private final By canvas = AppiumBy.accessibilityId("test-LOGIN");


    @Override
    public void waitPageToLoad() {
        waitPage(usernameInput, this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la pagina de login");
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(usernameInput).isDisplayed()),
                () -> Assertions.assertTrue(find(passwordInput).isDisplayed()),
                () -> Assertions.assertTrue(find(ButtonInput).isDisplayed())
        );
    }

    public void fillData(String username, String password) {
        Logs.info("Escribiendo el username");
        find(usernameInput).sendKeys(username);

        Logs.info("Escribiendo el password");
        find(passwordInput).sendKeys(password);

        Logs.info("Escribiendo Click en el Boton");
        find(ButtonInput).click();
    }

    public void fillDataTap() {
        Logs.info("Haciendo tap en el label de standard_user");
        Gentures.tap(find(standardUserLabel));

        Logs.info("Haciendo Click en el Login");
        Gentures.tap(find(ButtonInput));
    }

    public void verifyErrorMessage(String errorText) {
        Logs.info("Esperando que el menasje de error aparezca");
        final var errorMenssageElement = waitForDisplayed(errorMessage, 3);

        Logs.info("Verificando el Mensaje de Error");
        Assertions.assertAll(
                () -> Assertions.assertTrue(errorMenssageElement.isDisplayed()),
                () -> Assertions.assertEquals(errorMenssageElement.getText(), errorText)
        );
    }

    public void verifyForElement() {
        Logs.info("Verificando los 4 elementos visibles");
        Gentures.swipeVertical(50, 250, 20, find(canvas));

        Assertions.assertAll(
                () -> Assertions.assertTrue(find(standardUserLabel).isDisplayed()),
                () -> Assertions.assertTrue(find(lockedOutUserLabel).isDisplayed()),
                () -> Assertions.assertTrue(find(problemUserLabel).isDisplayed()),
                () -> Assertions.assertTrue(find(secretSauceLabel).isDisplayed())
        );
    }
}
