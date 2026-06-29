package resolvillalval;

import java.time.LocalDate;

public class GamaAlta extends Celular {


    private static final double PORC_EXT = 0.20;


    public GamaAlta(String nombre, double precioBase, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, PORC_EXT, fechaLanzamiento, "Alta");
    }

}