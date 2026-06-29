package resolvillalval;

import java.time.LocalDate;

public class GamaBaja extends Celular {
    private static final double PORC_EXT = 0.06;

    public GamaBaja(String nombre, double precioBase, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, PORC_EXT, fechaLanzamiento, "Baja");
    }
}