package bonbonitetec.stepdefinitions;

import bonbonitetec.questions.obtenerTexto;
import bonbonitetec.task.perfil.ActualizarDatos;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;

import static bonbonitetec.ui.Perfil.PerfilPage.Mensaje_Exitoso;
import static bonbonitetec.utils.Constants.Actualizacion_Exitosa;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;

public class stepsActualizarDatos {

    @When("el {actor} actualice su correo a {string} y genero a {string}")
    public void actualizarCorreoGenero(Actor actor, String correo, String genero) {
        actor.attemptsTo(
                ActualizarDatos.cliente(correo,genero)
        );
    }

    @Then("se debe validar que los cambios sean exitosos")
    public void validarActualizarcionExitosa() {
        theActorInTheSpotlight().should(

                seeThat("Debe visualizarse el mensaje de actualización exitosa",
                        obtenerTexto.deElemento(Mensaje_Exitoso), equalTo(Actualizacion_Exitosa))

        );
    }


}









