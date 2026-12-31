package bonbonitetec.runner;


import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;


@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/",
        glue = {"bonbonitetec.stepdefinitions", "bonbonitetec.hooks"},
        tags = "@Test",
        plugin = {"pretty", "json:reporte_prueba/cucumber_report.json"}
)


public class runner {


}







