package edu.pe.cibertec.runner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import io.cucumber.junit.CucumberOptions.SnippetType;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "edu.pe.cibertec.steps",
        snippets = SnippetType.CAMELCASE,
        plugin = {"pretty"},
        tags = "not @ignore"
)
public class RunnerTest {
}