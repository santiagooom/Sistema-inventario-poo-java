package modelo;

/**
 * Clase hija que representa un producto no perecedero.
 */
public class ProductoNoPerecedero extends Producto {

    private String categoria;

    public ProductoNoPerecedero(String codigo, String nombre, int cantidad, double precio,
                                int stockMinimo, String categoria) {
        super(codigo, nombre, cantidad, precio, stockMinimo);
        this.categoria = categoria;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nCategoría: " + categoria;
    }

    public String getCategoria() {
        return categoria;
    }
}