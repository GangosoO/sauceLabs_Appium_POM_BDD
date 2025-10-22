package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BurgerMenu;
import pages.LoginPage;
import pages.ShoppingPage;
import utilities.CommonFlows;

public class BurgerMenuStepDefinition {
    private final CommonFlows commonFlows = new CommonFlows();
    private final BurgerMenu burgerMenu = new BurgerMenu();
    private final LoginPage loginPage = new LoginPage();
    private final ShoppingPage shoppingPage = new ShoppingPage();

    @Given("El usuario abre el Burger menu")
    public void ClickBurgerMenu() {
        commonFlows.openBurgerMenu();
    }

    @When("El usuario hace click en logout")
    public void ClickLogout() {
        burgerMenu.clicklLogout();
    }

    @Then("Se debe redirigir a la pagina de Login")
    public void VerifyLoginPage() {
        loginPage.waitPageToLoad();
        loginPage.verifyPage();
    }

    @When("El usuario hace click en X")
    public void clickX() {
        burgerMenu.clickCloseX();
    }

    @Then("Verificamos la Pagina de Shopping")
    public void verifyShoppingPage() {
        shoppingPage.waitPageToLoad();
        shoppingPage.verifyPage();
    }
}
