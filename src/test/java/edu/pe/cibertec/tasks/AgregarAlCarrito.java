package edu.pe.cibertec.tasks;

import edu.pe.cibertec.userinterface.BusquedaPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;

public class AgregarAlCarrito implements Task {

    private final String producto;

    public AgregarAlCarrito(String producto) { this.producto = producto; }

    @Override
    public <T extends Actor> void performAs(T actor) {

        Target ADD_TO_CART_BY_NAME = Target.the("add to cart for product")
                .locatedBy("//div[@class='product-thumb'][.//a[text()='{0}']]//button[contains(@onclick,'cart.add')]");

        actor.attemptsTo(
                Enter.theValue(producto).into(BusquedaPage.SEARCH_INPUT),
                Click.on(BusquedaPage.SEARCH_BTN),

                Click.on(ADD_TO_CART_BY_NAME.of(producto)),

                WaitUntil.the(
                        Target.the("success alert").locatedBy(".alert-success"),
                        WebElementStateMatchers.isVisible()
                ).forNoMoreThan(10).seconds()
        );
    }

    public static AgregarAlCarrito elProducto(String producto) {
        return new AgregarAlCarrito(producto);
    }
}