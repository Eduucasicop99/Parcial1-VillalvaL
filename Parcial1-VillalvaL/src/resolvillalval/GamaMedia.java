package resolvillalval;

import java.time.LocalDate;

public class GamaMedia extends Celular {
    private static final double PORC_EXT = 0.12;

    public GamaMedia(String nombre, double precioBase, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, PORC_EXT, fechaLanzamiento, "Media");
    }
}

