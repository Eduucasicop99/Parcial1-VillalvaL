package resolvillalval;

import java.time.LocalDate;

public abstract class Celular implements PrecioFinal {
    private String nombre;
    private double precioBase;
    private int garantia;
    private double porcExt;
    private LocalDate fechaLanzamiento;
    private String gama;

    public Celular(String nombre, double precioBase, double porcExt, LocalDate fechaLanzamiento, String gama) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.garantia = 12;
        this.porcExt = porcExt;
        this.fechaLanzamiento = fechaLanzamiento;
        this.gama = gama;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getGarantia() {
        return garantia;
    }

    public double getPorcExt() {
        return porcExt;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public String getGama() {
        return gama;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }

    public void setPorcExt(double porcExt) {
        this.porcExt = porcExt;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public void setGama(String gama) {
        this.gama = gama;
    }

    @Override
    public double calcularPrecioFinal(String metodo, int cuotas, boolean garantiaExtendida)
            throws CuotasInvalidasException {

        double subtotal = precioBase;

        if (garantiaExtendida) {
            double recargo = precioBase * porcExt;
            subtotal += recargo;
            System.out.println("Se aplica garantía extendida. Recargo: $" + recargo);
        }

        if (metodo.equalsIgnoreCase("efectivo")) {
            subtotal *= 0.70;
        } else if (metodo.equalsIgnoreCase("cuotas")) {
            if (cuotas < 1 || cuotas > 12) {
                throw new CuotasInvalidasException("Cuotas inválidas");
            }
            subtotal += subtotal * (0.10 * cuotas);
        }

        return subtotal;
    }

    @Override
    public String toString() {
        return "Celular: " + nombre + " (Gama " + gama + ")" +
                " - Precio Base: $" + precioBase +
                " - Garantía: " + garantia + " meses" +
                " - Porcentaje Extensión: " + (porcExt * 100) + "%" +
                " - Fecha Lanzamiento: " + fechaLanzamiento;
    }
}