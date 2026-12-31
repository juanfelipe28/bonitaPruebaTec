package bonbonitetec.task.comprar;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.openqa.selenium.Keys;

import static bonbonitetec.ui.Comprar.formularioComprasPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegistrarFormularioCompras implements Task {

    private final String direccion;
    private final String departamento;
    private final String ciudad;
    private final String telefono;

    public RegistrarFormularioCompras(String direccion, String departamento, String ciudad, String telefono) {
        this.direccion = direccion;
        this.departamento = departamento;
        this.ciudad = ciudad;
        this.telefono = telefono;
    }


    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(Check_datos_personales).afterWaitingUntilEnabled(),


                Enter.theValue(direccion).into(Campo_Direccion),
                Click.on(departamento).afterWaitingUntilEnabled(),

                Enter.theValue(departamento).into(Campo_deparatamento).thenHit(Keys.ENTER),
                Click.on(ciudad).afterWaitingUntilEnabled(),

                Enter.theValue(ciudad).into(Campo_ciudad),
                Enter.theValue(telefono).into(Campo_telefono).thenHit(Keys.ENTER),
                Click.on(Button_Pagar).afterWaitingUntilEnabled()
                );
    }

    public static Performable datos(String direccion, String departamento, String ciudad, String telefono) {

        return instrumented(RegistrarFormularioCompras.class, direccion, departamento, ciudad, telefono);

    }
}
