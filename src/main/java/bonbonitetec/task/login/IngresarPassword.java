package bonbonitetec.task.login;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static bonbonitetec.ui.login.LoginPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IngresarPassword implements Task {

    private final String password;


    public IngresarPassword(String password) {
        this.password = password;

    }


    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(Login_opción_Password).afterWaitingUntilEnabled(),
                Enter.theValue(password).into(Login_Password),
                Click.on(Login_button_Iniciar_sesion).afterWaitingUntilEnabled()
                );
    }

    public static Performable data(String password) {

        return instrumented(IngresarPassword.class, password);

    }
}
