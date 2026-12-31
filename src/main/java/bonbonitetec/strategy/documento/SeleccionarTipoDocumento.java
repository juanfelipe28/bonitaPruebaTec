package bonbonitetec.strategy.documento;


import net.serenitybdd.screenplay.Actor;

import java.util.Arrays;
import java.util.Optional;

public enum SeleccionarTipoDocumento {
    CC("Seleccionar CC", new CCStrategy()),
    CE("Seleccionar CE", new CEStrategy()),
    PPT("Seleccionar PPT", new PPTStrategy()),
    TI("Seleccionar TI", new TIStrategy());

    private final String descripcion;
    private final TipoDocumentoStrategy estrategia;

    SeleccionarTipoDocumento(
            String descripcion,
            TipoDocumentoStrategy estrategia) {

        this.descripcion = descripcion;
        this.estrategia = estrategia;
    }

    public void ejecutar(Actor actor) {
        estrategia.seleccionar(actor);
    }

    public static Optional<SeleccionarTipoDocumento> desdeDescripcion(
            String descripcion) {

        return Arrays.stream(values())
                .filter(f -> f.descripcion.equalsIgnoreCase(
                        descripcion.trim()))
                .findFirst();
    }
}