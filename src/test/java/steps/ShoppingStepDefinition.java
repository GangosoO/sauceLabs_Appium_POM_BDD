package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ShoppingPage;
import pages.TopBar;
import utilities.CommonFlows;

import java.util.List;

public class ShoppingStepDefinition {
    private final CommonFlows commonFlows = new CommonFlows();
    private final ShoppingPage shoppingPage = new ShoppingPage();
    private final TopBar topBar = new TopBar();

    @Then("El usuario verifica que la UI de la pagina de Shopping es correcta")
    public void verifyUIShoppingPage() {
        shoppingPage.verifyPage();
    }

    @Given("Navegar a la pagina del Shopping")
    public void goToShoppingPage() {
        commonFlows.goToShoppingPage();
    }

    @When("Activar lista Vertical")
    public void toggleViewMode() {
        shoppingPage.changeViewMode();
    }

    @And("El usuario agrega al carrito los items con indices:")
    public void addItemsDrag(List<Integer> indexList) {
        shoppingPage.addToCartDrag(indexList);
    }

    @Then("El usuario Verifica que haya {int} items en el carrito")
    public void VerifyitemsCount(int expectedValue) {
        topBar.verifyItemCount(expectedValue);
    }
}
