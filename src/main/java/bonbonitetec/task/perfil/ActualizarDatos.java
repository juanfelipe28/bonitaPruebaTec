package bonbonitetec.task.perfil;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import static bonbonitetec.ui.Perfil.PerfilPage.*;
import static bonbonitetec.ui.formulario.FormPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ActualizarDatos implements Task {

    private final String correo;
    private final String genero;

    public ActualizarDatos(String correo, String genero) {
        this.correo = correo;
        this.genero = genero;

    }


    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(Perfil_Datos).afterWaitingUntilEnabled(),
                Click.on(Perfil_ActualizarInfo).afterWaitingUntilEnabled(),
                Enter.theValue(correo).into(Pelfil_Correo),
                SelectFromOptions.byValue(genero).from(Pelfil_Genero),
                Click.on(Buttom_Guardar).afterWaitingUntilEnabled()
                );
    }

    public static Performable cliente(String correo, String genero) {

        return instrumented(ActualizarDatos.class, correo, genero);

    }
}
