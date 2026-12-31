package bonbonitetec.stepdefinitions;


import bonbonitetec.task.login.IngresarPassword;
import bonbonitetec.task.login.SeleccionarTipo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class stepsLogin {

    @Given("Dado que el {actor} inicio sesión con tipo de documento {string} con número {string}")
    public void ingresar_Seleccionar_Documento(Actor actor, String tipo, String numero) {

        actor.attemptsTo(
                Open.browserOn().thePageNamed("pages.login"),
                SeleccionarTipo.Documento(tipo, numero)

        );
    }

    @When("ingrese su contraseña {string}")
    public void ingresarPassword(String password) {
        theActorInTheSpotlight().attemptsTo(
                IngresarPassword.data(password)
                );

    }
}









