package modelo;

import java.time.LocalDate;

/**
 * Clase hija que representa un producto perecedero con fecha de vencimiento.
 */
public class ProductoPerecedero extends Producto {

    private LocalDate fechaVencimiento;

    public ProductoPerecedero(String codigo, String nombre, int cantidad, double precio,
                              int stockMinimo, LocalDate fechaVencimiento) {
        super(codigo, nombre, cantidad, precio, stockMinimo);
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean estaVencido() {
        return fechaVencimiento.isBefore(LocalDate.now());
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nFecha de vencimiento: " + fechaVencimiento +
                "\nEstado: " + (estaVencido() ? "Producto vencido" : "Producto vigente");
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }
}