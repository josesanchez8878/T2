package edu.pe.cibertec.userinterface;

import net.serenitybdd.screenplay.targets.Target;

public class CarritoPage {
    public static final Target ADD_TO_CART_BTN = Target.the("add to cart button")
            .locatedBy(".product-thumb button[onclick*='cart.add']");

    public static final Target CART_COUNTER = Target.the("cart counter")
            .locatedBy("#cart-total");

    public static final Target CART_BTN = Target.the("cart button")
            .locatedBy("#cart > button");

    public static final Target CART_ITEMS = Target.the("cart item names")
            .locatedBy("//ul[contains(@class,'dropdown-menu')]//a[contains(@href,'product')]");
}