package negocio;

import modelo.Producto;
import java.util.ArrayList;

/**
 * Clase encargada de gestionar los productos del inventario.
 */
public class Inventario {

    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No existen productos registrados en el inventario.");
            return;
        }

        System.out.println("\n===== LISTA DE PRODUCTOS =====");
        for (Producto producto : productos) {
            System.out.println("-----------------------------");
            System.out.println(producto.mostrarInformacion());
        }
    }

    public Producto buscarProducto(String codigo) {
        for (Producto producto : productos) {
            if (producto.getCodigo().equalsIgnoreCase(codigo)) {
                return producto;
            }
        }
        return null;
    }

    public double calcularValorTotal() {
        double total = 0;

        for (Producto producto : productos) {
            total += producto.calcularValorInventario();
        }

        return total;
    }

    public void mostrarProductosConStockBajo() {
        boolean encontrado = false;

        System.out.println("\n===== PRODUCTOS CON STOCK BAJO =====");

        for (Producto producto : productos) {
            if (producto.verificarStockBajo()) {
                System.out.println("-----------------------------");
                System.out.println(producto.mostrarInformacion());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No existen productos con stock bajo.");
        }
    }
}