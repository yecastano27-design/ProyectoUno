
import java.util.Scanner;

public class EjercicioCinco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Tamaño de la agenda
        int n = 5;
        String[] nombres = new String[n];
        String[] telefonos = new String[n];

        //  Registrar contactos
        System.out.println("Ingrese " + n + " contactos (nombre y teléfono):");
        for (int i = 0; i < n; i++) {
            System.out.print("Nombre " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();

            System.out.print("Teléfono " + (i + 1) + ": ");
            telefonos[i] = sc.nextLine();
        }

        // b) Mostrar agenda completa
        System.out.println("\nAgenda completa:");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + nombres[i] + " - " + telefonos[i]);
        }

        // c) Buscar número por nombre
        System.out.print("\nIngrese el nombre a buscar: ");
        String busca = sc.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < n; i++) {
            if (nombres[i].equalsIgnoreCase(busca)) {
                System.out.println("Teléfono de " + nombres[i] + ": " + telefonos[i]);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Contacto no encontrado.");
        }

        // Actualizar número
        System.out.print("\nIngrese el nombre cuyo teléfono desea actualizar: ");
        String actualizar = sc.nextLine();
        boolean actualizado = false;

        for (int i = 0; i < n; i++) {
            if (nombres[i].equalsIgnoreCase(actualizar)) {
                System.out.print("Nuevo teléfono para " + nombres[i] + ": ");
                telefonos[i] = sc.nextLine();
                System.out.println("Teléfono actualizado correctamente.");
                actualizado = true;
                break;
            }
        }

        if (!actualizado) {
            System.out.println("No se encontró el contacto para actualizar.");
        }

        //  Mostrar agenda final
        System.out.println("\nAgenda actualizada:");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + nombres[i] + " - " + telefonos[i]);
        }

        sc.close();
    }
}
