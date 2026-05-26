package modelo;

/**
 * Clase padre que representa un producto general del inventario.
 */
public class Producto {

    private String codigo;
    private String nombre;
    private int cantidad;
    private double precio;
    private int stockMinimo;

    public Producto(String codigo, String nombre, int cantidad, double precio, int stockMinimo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
        this.stockMinimo = stockMinimo;
    }

    public double calcularValorInventario() {
        return cantidad * precio;
    }

    public boolean verificarStockBajo() {
        return cantidad <= stockMinimo;
    }

    public String mostrarInformacion() {
        return "Código: " + codigo +
                "\nNombre: " + nombre +
                "\nCantidad: " + cantidad +
                "\nPrecio: $" + precio +
                "\nStock mínimo: " + stockMinimo +
                "\nValor inventario: $" + calcularValorInventario();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }
}