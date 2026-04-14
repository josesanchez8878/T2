package edu.pe.cibertec.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.core.annotations.findby.By;

public class RegistroPage {
    public static final Target FIRST_NAME = Target.the("first name")
            .locatedBy("#input-firstname");

    public static final Target LAST_NAME = Target.the("last name")
            .locatedBy("#input-lastname");

    public static final Target EMAIL = Target.the("email")
            .locatedBy("#input-email");

    public static final Target PHONE = Target.the("phone")
            .locatedBy("#input-telephone");

    public static final Target PASSWORD = Target.the("password")
            .locatedBy("#input-password");

    public static final Target CONFIRM_PASS = Target.the("confirm password")
            .locatedBy("#input-confirm");

    public static final Target PRIVACY = Target.the("privacy policy checkbox")
            .located(By.cssSelector("input[name='agree']"));

    public static final Target CONTINUE_BTN = Target.the("continue button")
            .located(By.cssSelector("input[type='submit'][value='Continue']"));

    public static final Target SUCCESS_MSG = Target.the("success message")
            .locatedBy("#content h1, .alert.alert-success");
}