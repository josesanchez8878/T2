package edu.pe.cibertec.questions;

import edu.pe.cibertec.userinterface.BusquedaPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.annotations.Subject;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

@Subject("search results")
public class ResultadosDeBusqueda implements Question<List<String>> {

    @Override
    public List<String> answeredBy(Actor actor) {
        return BusquedaPage.PRODUCT_NAMES.resolveAllFor(actor)
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public static ResultadosDeBusqueda visibles() {
        return new ResultadosDeBusqueda();
    }
}