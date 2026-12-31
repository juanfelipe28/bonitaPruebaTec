package bonbonitetec.strategy.documento;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;

import static bonbonitetec.ui.login.LoginPage.*;


public class PPTStrategy implements TipoDocumentoStrategy {

    @Override
    public void seleccionar(Actor actor) {

        actor.attemptsTo(
                Click.on(Login_PPT).afterWaitingUntilEnabled()
        );
    }
}
