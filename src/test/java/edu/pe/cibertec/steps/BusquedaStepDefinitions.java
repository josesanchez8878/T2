package edu.pe.cibertec.steps;

import edu.pe.cibertec.questions.ResultadosDeBusqueda;
import edu.pe.cibertec.tasks.BuscarProducto;
import edu.pe.cibertec.userinterface.BusquedaPage;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class BusquedaStepDefinitions {

    @Given("the user is on the OpenCart home page")
    public void onHomePage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("User").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart")
        );
    }

    @When("the user searches for the product {string}")
    public void searchProduct(String product) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                BuscarProducto.llamado(product)
        );
    }

    @Then("the user should see at least one result with the name {string}")
    public void seeResultWithName(String name) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(BusquedaPage.PRODUCT_NAMES, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );
        OnStage.theActorInTheSpotlight().should(
                seeThat(ResultadosDeBusqueda.visibles(), hasItem(containsString(name)))
        );
    }

    @Then("the user should see the no results message {string}")
    public void seeNoResultMessage(String msg) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(BusquedaPage.NO_RESULT_MSG), containsString(msg))
        );
    }

}
