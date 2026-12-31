package bonbonitetec.task.login;

import bonbonitetec.strategy.documento.SeleccionarTipoDocumento;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import java.util.Locale;

import static bonbonitetec.ui.login.LoginPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SeleccionarTipo implements Task {

    private final SeleccionarTipoDocumento ingresarDocumento;
    private final String numero;

    public SeleccionarTipo(SeleccionarTipoDocumento ingresarDocumento, String numero) {
        this.ingresarDocumento = ingresarDocumento;
        this.numero = numero;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(Aceptar_cookies).afterWaitingUntilEnabled(),
                Click.on(Login_Documento).afterWaitingUntilEnabled()
        );

        ingresarDocumento.ejecutar(actor);

        actor.attemptsTo(
                Enter.theValue(numero).into(Login_Ingresar_Documento),
                Click.on(Login_button_Continuar).afterWaitingUntilEnabled()


        );
    }

    public static Performable Documento(String tipo, String numero) {

        return instrumented(SeleccionarTipo.class, SeleccionarTipoDocumento.valueOf(tipo.trim().toUpperCase(Locale.ROOT)), numero);
    }
}
