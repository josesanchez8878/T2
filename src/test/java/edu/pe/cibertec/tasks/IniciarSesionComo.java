package edu.pe.cibertec.tasks;

import edu.pe.cibertec.userinterface.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;

public class IniciarSesionComo implements Task {

    private final String email, password;

    public IniciarSesionComo(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LoginPage.EMAIL, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds(),

                Enter.theValue(email).into(LoginPage.EMAIL),
                Enter.theValue(password).into(LoginPage.PASSWORD),

                WaitUntil.the(LoginPage.PASSWORD, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()

        );
    }

    public static IniciarSesionComo con(String email, String password) {
        return new IniciarSesionComo(email, password);
    }
}