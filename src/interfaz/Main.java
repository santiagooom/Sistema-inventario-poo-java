package interfaz;

import modelo.Producto;
import modelo.ProductoPerecedero;
import modelo.ProductoNoPerecedero;
import negocio.Inventario;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Clase principal del sistema.
 * Permite probar las funcionalidades del inventario.
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Inventario inventario = new Inventario();

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE INVENTARIO - MINIMARKET EL MORLÁN =====");
            System.out.println("1. Registrar producto perecedero");
            System.out.println("2. Registrar producto no perecedero");
            System.out.println("3. Listar productos");
            System.out.println("4. Buscar producto por código");
            System.out.println("5. Mostrar productos con stock bajo");
            System.out.println("6. Calcular valor total del inventario");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    registrarProductoPerecedero(scanner, inventario);
                    break;

                case 2:
                    registrarProductoNoPerecedero(scanner, inventario);
                    break;

                case 3:
                    inventario.listarProductos();
                    break;

                case 4:
                    buscarProducto(scanner, inventario);
                    break;

                case 5:
                    inventario.mostrarProductosConStockBajo();
                    break;

                case 6:
                    System.out.println("Valor total del inventario: $" + inventario.calcularValorTotal());
                    break;

                case 7:
                    System.out.println("Sistema finalizado.");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 7);

        scanner.close();
    }

    public static void registrarProductoPerecedero(Scanner scanner, Inventario inventario) {
        System.out.println("\n===== REGISTRO DE PRODUCTO PERECEDERO =====");

        System.out.print("Código: ");
        String codigo = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();

        System.out.print("Precio: ");
        double precio = scanner.nextDouble();

        System.out.print("Stock mínimo: ");
        int stockMinimo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Fecha de vencimiento (AAAA-MM-DD): ");
        String fechaTexto = scanner.nextLine();

        if (codigo.isEmpty() || nombre.isEmpty() || cantidad < 0 || precio <= 0 || stockMinimo < 0 || fechaTexto.isEmpty()) {
            System.out.println("Error: No se puede registrar el producto. Verifique que los datos sean válidos.");
            return;
        }

        LocalDate fechaVencimiento = LocalDate.parse(fechaTexto);

        ProductoPerecedero producto = new ProductoPerecedero(
                codigo, nombre, cantidad, precio, stockMinimo, fechaVencimiento
        );

        inventario.agregarProducto(producto);

        System.out.println("Producto perecedero registrado correctamente.");
    }

    public static void registrarProductoNoPerecedero(Scanner scanner, Inventario inventario) {
        System.out.println("\n===== REGISTRO DE PRODUCTO NO PERECEDERO =====");

        System.out.print("Código: ");
        String codigo = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();

        System.out.print("Precio: ");
        double precio = scanner.nextDouble();

        System.out.print("Stock mínimo: ");
        int stockMinimo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Categoría: ");
        String categoria = scanner.nextLine();

        if (codigo.isEmpty() || nombre.isEmpty() || cantidad < 0 || precio <= 0 || stockMinimo < 0 || categoria.isEmpty()) {
            System.out.println("Error: No se puede registrar el producto. Verifique que los datos sean válidos.");
            return;
        }

        ProductoNoPerecedero producto = new ProductoNoPerecedero(
                codigo, nombre, cantidad, precio, stockMinimo, categoria
        );

        inventario.agregarProducto(producto);

        System.out.println("Producto no perecedero registrado correctamente.");
    }

    public static void buscarProducto(Scanner scanner, Inventario inventario) {
        System.out.println("\n===== BÚSQUEDA DE PRODUCTO =====");

        System.out.print("Ingrese el código del producto: ");
        String codigo = scanner.nextLine();

        Producto producto = inventario.buscarProducto(codigo);

        if (producto == null) {
            System.out.println("No se encontró ningún producto con el código ingresado.");
        } else {
            System.out.println("Producto encontrado:");
            System.out.println(producto.mostrarInformacion());
        }
    }
}