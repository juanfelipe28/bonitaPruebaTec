package bonbonitetec.excepcions;

public class CommonException extends AssertionError {

    public CommonException(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }
}

/*
La clase CommonException que muestras es una clase personalizada de excepción en Java que extiende AssertionError. Esto se utiliza típicamente
en pruebas automatizadas (por ejemplo, con JUnit o Serenity BDD)
para lanzar errores cuando una afirmación falla, pero permite hacerlo con un mensaje y una causa específicos.
 */
