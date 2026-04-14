package edu.pe.cibertec.userinterface;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {
    public static final Target EMAIL = Target.the("email")
            .locatedBy("#input-email");

    public static final Target PASSWORD = Target.the("password")
            .locatedBy("#input-password");

    public static final Target LOGIN_BTN = Target.the("login button")
            .located(By.cssSelector("input.btn-primary[type='submit']"));

    public static final Target WARNING_MSG = Target.the("warning message")
            .locatedBy(".alert.alert-danger");

    public static final Target HEADER_NAME = Target.the("header name")
            .located(By.cssSelector("#top-links a.dropdown-toggle"));
}