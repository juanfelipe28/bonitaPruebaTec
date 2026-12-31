package bonbonitetec.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import java.time.Duration;

public class obtenerTexto implements Question<String> {

    private final Target elemento;

    public obtenerTexto(Target elemento) {

        this.elemento = elemento;
    }


    public static  obtenerTexto deElemento(Target elemento) {

        return new obtenerTexto(elemento);
    }

    //@Step("{0} da Obtener texto de un elemento web")
    @Override
    public String answeredBy(Actor actor) {
        return elemento.waitingForNoMoreThan(Duration.ofSeconds(20)).resolveFor(actor).getText();

    }
}