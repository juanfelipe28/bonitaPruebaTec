package bonbonitetec.stepdefinitions;


import bonbonitetec.questions.obtenerTexto;
import bonbonitetec.task.registro.RegistrarCliente;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Open;


import static bonbonitetec.ui.Perfil.PerfilPage.Perfil_Introduccion;
import static bonbonitetec.utils.Constants.Mensaje_Principal_Perfil;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class stepsRegistroUsuario {

    @Given("Dado que el {actor} ingresa a la pagina bon-bonite.com")
    public void ingresarFormulario(Actor actor) {
        actor.attemptsTo(
                Open.browserOn().thePageNamed("pages.form")
        );
    }

    @When("Ingrese a realizar su registro con documento {string}, nombre {string}, apellido {string}, correo {string}, contraseña {string} y confirmacion {string}")
    public void ingreseARealizarSuRegistro(String documento,String nombre, String apellido, String correo, String contrasena, String confirmacion) {

        theActorInTheSpotlight().attemptsTo(
                RegistrarCliente.datos(
                        documento,
                        nombre,
                        apellido,
                        correo,
                        contrasena,
                        confirmacion
                )


        );


    }

    @Then("se debe validar el direccionamiento correcto a la pagina de perfil de usuario")
    public void validacionRegistroExitoso() {

        theActorInTheSpotlight().should(

                seeThat("Debe visualizarse el mensaje de bienvenida",
                        obtenerTexto.deElemento(Perfil_Introduccion), equalTo(Mensaje_Principal_Perfil))

        );
    }


}








