package bonbonitetec.task.registro;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static bonbonitetec.ui.formulario.FormPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegistrarCliente implements Task {

    private final String documento;
    private final String nombre;
    private final String apellido;
    private final String correo;
    private final String passswrd;
    private final String confirmacion;

    public RegistrarCliente(String documento, String nombre, String apellido, String correo, String contraseña, String confirmacion) {
        this.documento = documento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.passswrd = contraseña;
        this.confirmacion = confirmacion;
    }


    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(Buttom_Registrate).afterWaitingUntilEnabled(),
                Enter.theValue(documento).into(Cedula),
                Enter.theValue(nombre).into(Nombres),
                Enter.theValue(apellido).into(Apellidos),
                Enter.theValue(correo).into(Correo),
                Enter.theValue(passswrd).into(Password),
                Enter.theValue(confirmacion).into(Confirmar_Password),
                Click.on(check1).afterWaitingUntilEnabled(),
                Click.on(check2).afterWaitingUntilEnabled(),
                Click.on(Buttom_Registrarme).afterWaitingUntilEnabled()
                );
    }

    public static Performable datos(String documento, String nombre, String apellido, String correo, String contraseña, String confirmacion) {

        return instrumented(RegistrarCliente.class, documento, nombre, apellido, correo, contraseña, confirmacion);

    }
}
