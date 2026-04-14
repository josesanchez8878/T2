package edu.pe.cibertec.steps;

import edu.pe.cibertec.questions.ContadorDelCarrito;
import edu.pe.cibertec.tasks.AgregarAlCarrito;
import edu.pe.cibertec.userinterface.CarritoPage;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;

import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.WebElement;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class CarritoStepDefinitions {

    @When("the user adds the product {string} to the cart")
    public void addToCart(String product) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProducto(product)
        );
    }

    @Then("the cart should show {string}")
    public void cartShouldShow(String expected) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ContadorDelCarrito.actual(), containsString(expected))
        );
    }

    @And("navigates to the cart")
    public void navigateToCart() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CarritoPage.CART_BTN)
        );
    }

    @Then("the user should see the product {string} in the cart list")
    public void seeProductInCart(String product) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        (Actor a) -> CarritoPage.CART_ITEMS.resolveAllFor(a)
                                .stream().map(WebElement::getText).collect(Collectors.toList()),
                        hasItem(containsString(product))
                )
        );
    }
}
