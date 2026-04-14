package edu.pe.cibertec.questions;

import edu.pe.cibertec.userinterface.CarritoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.annotations.Subject;

@Subject("cart counter")
public class ContadorDelCarrito implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return CarritoPage.CART_COUNTER.resolveFor(actor).getText();
    }

    public static ContadorDelCarrito actual() {
        return new ContadorDelCarrito();
    }
}
