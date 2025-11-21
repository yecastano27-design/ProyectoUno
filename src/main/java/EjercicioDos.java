
import java.util.Scanner;
public class EjercicioDos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] productos = new String[6];

        // Ingreso inicial de productos
        System.out.println("Ingrese 6 productos:");
        for (int i = 0; i < productos.length; i++) {
            System.out.print("Producto " + (i + 1) + ": ");
            productos[i] = sc.nextLine();
        }

        //  Mostrar lista completa
        System.out.println("\nLista completa de productos:");
        for (int i = 0; i < productos.length; i++) {
            System.out.println((i + 1) + ". " + productos[i]);
        }

        //  Buscar producto por nombre (case-insensitive)
        System.out.print("\nIngrese el nombre del producto a buscar: ");
        String busqueda = sc.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < productos.length; i++) {
            if (productos[i].equalsIgnoreCase(busqueda)) {
                encontrado = true;
                System.out.println("El producto \"" + productos[i] +
                        "\" está disponible en la posición " + (i + 1));
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Producto no disponible.");
        }

        // Simular eliminación: reemplazar por “Agotado”
        System.out.print("\nIngrese el nombre del producto a marcar como Agotado: ");
        String eliminar = sc.nextLine();
        boolean marcado = false;

        for (int i = 0; i < productos.length; i++) {
            if (productos[i].equalsIgnoreCase(eliminar)) {
                productos[i] = "Agotado";
                marcado = true;
                System.out.println("Producto marcado como Agotado en la posición " + (i + 1));
                break;
            }
        }

        if (!marcado) {
            System.out.println("No se encontró el producto para marcar como Agotado.");
        }

        //  Mostrar lista final
        System.out.println("\nLista final de productos:");
        for (int i = 0; i < productos.length; i++) {
            System.out.println((i + 1) + ". " + productos[i]);
        }

        sc.close();
    }
}
