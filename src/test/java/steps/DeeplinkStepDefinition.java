package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ItemDetailPage;
import utilities.Deeplinks;

public class DeeplinkStepDefinition {
    private final ItemDetailPage itemDetailPage = new ItemDetailPage();
    private final Deeplinks deeplinks = new Deeplinks();

    @When("El usuario usa el deeplink del item detail con index {int}")
    public void goToItemDetailUsingDeeplink(int index) {
        Deeplinks.goToItemDetail(index);
    }

    @Then("se debe redirigir a la pagina de Item Detail")
    public void verifyItemDetailNavigation() {
        itemDetailPage.waitPageToLoad();
        itemDetailPage.verifyPage();
    }

    @And("Verifica que se tenga el item {string} con precio {double}")
    public void VerifyItemNamePrice(String name, double price) {
        itemDetailPage.verifyItemInfo(name, price);
    }

    @When("El usuario usa el deeplink de Shopping con indices {string}")
    public void goToShoppingUsingDeeplink(String list) {
        Deeplinks.goToShopping(list);
    }

}
