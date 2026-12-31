package bonbonitetec.stepdefinitions;


import bonbonitetec.task.comprar.RegistrarFormularioCompras;
import bonbonitetec.task.comprar.comprarArticulo;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class stepsComprarArticulo {

    @When("{actor} desea comprar zapatos talla {string}")
    public void comprarZapatos(Actor actor, String talla) {
        actor.attemptsTo(
                comprarArticulo.porTalla(talla)
        );    }

    @And("Completa el formulario de compra, direccion: {string}, departamento: {string}, ciudad: {string}, telefono: {string}")
    public void completaElFormularioDeCompra(String direccion, String departamento, String ciudad, String telefono) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarFormularioCompras.datos(direccion,departamento,ciudad,telefono)
        );

    }
    }










