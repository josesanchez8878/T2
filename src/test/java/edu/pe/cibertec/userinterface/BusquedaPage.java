package edu.pe.cibertec.userinterface;

import net.serenitybdd.screenplay.targets.Target;

public class BusquedaPage {
    public static final Target SEARCH_INPUT  =
            Target.the("search input").locatedBy("//input[@name='search']");

    public static final Target SEARCH_BTN    =
            Target.the("search button").locatedBy("//button[@type='button' and contains(@class,'btn-default')]");

    public static final Target PRODUCT_NAMES =
            Target.the("product names").locatedBy("//div[@class='caption']//h4/a");

    public static final Target NO_RESULT_MSG = Target.the("no result message")
            .locatedBy("//p[contains(text(),'There is no product')]");
}