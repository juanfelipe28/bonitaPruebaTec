package bonbonitetec.task.comprar;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static bonbonitetec.ui.Comprar.comprarPage.*;
import static bonbonitetec.utils.Constants.Titulo_zapatos;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.ensure.Ensure.that;

public class comprarArticulo implements Task {

    private final String talla;


    public comprarArticulo(String talla) {
        this.talla = talla;

    }


    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(Menu_Zapatos).afterWaitingUntilEnabled(),
                Click.on(Producto_Zapato).afterWaitingUntilEnabled(),
                that(Titulo_Producto).text().isEqualTo(Titulo_zapatos),
                Click.on(Talla_Producto(talla)).afterWaitingUntilEnabled(),
                Click.on(Anadir_Carrito).afterWaitingUntilEnabled(),
                Click.on(Finalizar_Compra).afterWaitingUntilEnabled()
                );
    }

    public static Performable porTalla(String talla) {

        return instrumented(comprarArticulo.class, talla);

    }
}
