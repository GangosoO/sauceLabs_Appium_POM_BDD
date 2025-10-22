package pages;

import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Logs;

public class YourInformationPage extends BasePage {
    private final By firstNameInput = AppiumBy.accessibilityId("test-First Name");
    private final By lastNameInput = AppiumBy.accessibilityId("test-Last Name");
    private final By zipCodeInput = AppiumBy.accessibilityId("test-Zip/Postal Code");
    private final By continueButton = AppiumBy.accessibilityId("test-CONTINUE");
    private final By zipCodeErrorMessage = AppiumBy.androidUIAutomator(
            "description(\"test-Error message\").childSelector(className(\"android.widget.TextView\"))");


    @Override
    public void waitPageToLoad() {
        waitPage(firstNameInput, this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la pagina de your information page");

        Assertions.assertAll(
                () -> Assertions.assertTrue(find(firstNameInput).isDisplayed()),
                () -> Assertions.assertTrue(find(lastNameInput).isDisplayed()),
                () -> Assertions.assertTrue(find(zipCodeInput).isDisplayed()),
                () -> Assertions.assertTrue(find(continueButton).isDisplayed())
        );
    }

    public void fillData(String name, String lastname, String zipcode) {
        if (!name.isEmpty()) {
            find(firstNameInput).sendKeys(name);
        }

        if (!lastname.isEmpty()) {
            find(lastNameInput).sendKeys(lastname);
        }

        if (!zipcode.isEmpty()) {
            find(zipCodeInput).sendKeys(zipcode);
        }

        Logs.info("Haciendo click en el continue");
        find(continueButton).click();
    }

    public void verifyErrorMessage(String errorMessage) {
        final var errorLabelElement = find(zipCodeErrorMessage);

        Assertions.assertAll(
                () -> Assertions.assertTrue(errorLabelElement.isDisplayed()),
                () -> Assertions.assertEquals(errorLabelElement.getText(), errorMessage)
        );
    }
}
