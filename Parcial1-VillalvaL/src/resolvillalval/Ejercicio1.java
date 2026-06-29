package resolvillalval;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;

public class Ejercicio1 {

    public static void ejecutar() {


        ArrayList<Celular> catalogo = new ArrayList<>();

        catalogo.add(new GamaAlta(
                "Iphone Pro 17",
                1500000.0,
                LocalDate.of(2025, 9, 15)
        ));

        catalogo.add(new GamaMedia(
                "Xiaomi Redmi Note 12",
                710000.0,
                LocalDate.of(2023, 9, 15)
        ));

        catalogo.add(new GamaBaja(
                "Motorola g42",
                214000.0,
                LocalDate.of(2021, 9, 15)
        ));


        for (int i = 0; i < catalogo.size(); i++) {

            Celular celular = catalogo.get(i);

            System.out.println("\n-----------------------------------");
            System.out.println(celular);

            try {

                double precioEfectivo =
                        celular.calcularPrecioFinal(
                                "efectivo",
                                0,
                                true
                        );

                System.out.println("Precio final (efectivo): $" + precioEfectivo);

                double precioCuotas =
                        celular.calcularPrecioFinal(
                                "cuotas",
                                6,
                                false
                        );

                System.out.println("Precio final (6 cuotas): $" + precioCuotas);


                System.out.println("Simulando error (0 cuotas):");

                celular.calcularPrecioFinal(
                        "cuotas",
                        0,
                        false
                );

            } catch (CuotasInvalidasException e) {
                System.out.println("Error al calcular el precio final: " + e.getMessage());
            }
        }


        Iterator<Celular> iterator = catalogo.iterator();

        while (iterator.hasNext()) {

            Celular celularcelular = iterator.next();

            long años = ChronoUnit.YEARS.between(
                    celularcelular.getFechaLanzamiento(),
                    LocalDate.now()
            );

            if (años > 2) {
                iterator.remove();
            }
        }
        System.out.println("\n--- LISTA FINAL (Menos de 2 años de su lanzamiento) ---");

        for (Celular celular : catalogo) {
            System.out.println(
                    "Celular: " +
                    celular.getNombre() +
                    " ($" +
                    celular.getPrecioBase() +
                    ")"
            );
        }
    }
}