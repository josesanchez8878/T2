package edu.pe.cibertec.steps;

import edu.pe.cibertec.tasks.RegistrarseComo;
import edu.pe.cibertec.userinterface.RegistroPage;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.GivenWhenThen.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.questions.Text;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class RegistroStepDefinitions {

    @Given("the user navigates to the register page")
    public void navigateToRegisterPage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("User").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/register")
        );
    }

    @When("the user fills the form with first name {string}, last name {string}, email {string}, phone {string} and password {string}")
    public void fillForm(String fn, String ln, String email, String phone, String pass) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RegistrarseComo.conDatos(fn, ln, email, phone, pass)
        );
    }

    @And("accepts the privacy policy")
    public void acceptPrivacy() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(RegistroPage.PRIVACY)
        );
    }

    @And("clicks on continue")
    public void clickContinue() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(RegistroPage.CONTINUE_BTN)
        );
    }

    @Then("the user should see the registration message {string}")
    public void seeMessage(String expectedMsg) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(RegistroPage.SUCCESS_MSG), containsString(expectedMsg))
        );
    }
}