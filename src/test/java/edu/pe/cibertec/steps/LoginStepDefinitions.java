package edu.pe.cibertec.steps;

import edu.pe.cibertec.tasks.IniciarSesionComo;
import edu.pe.cibertec.userinterface.LoginPage;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.questions.Text;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class LoginStepDefinitions {

    @Given("the user navigates to the login page")
    public void navigateToLoginPage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("User").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/login")
        );
    }

    @When("the user enters email {string} and password {string}")
    public void enterCredentials(String email, String pass) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesionComo.con(email, pass)
        );
    }

    @And("clicks on the login button")
    public void clickLogin() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                net.serenitybdd.screenplay.actions.Click.on(LoginPage.LOGIN_BTN)
        );
    }

    @Then("the user should see the name {string} in the page header")
    public void seeNameInHeader(String name) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(LoginPage.HEADER_NAME), containsString("My Account"))
        );
    }
    @Then("the user should see the message {string}")
    public void seeMessage(String expectedMsg) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(LoginPage.WARNING_MSG), containsString(expectedMsg))
        );
    }

}
