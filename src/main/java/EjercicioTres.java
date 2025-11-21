import java.util.Scanner;
public class EjercicioTres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] ventas = new double[7];
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        //  Registrar ventas
        System.out.println("Ingrese las ventas de cada día:");
        for (int i = 0; i < ventas.length; i++) {
            System.out.print(dias[i] + ": ");
            ventas[i] = sc.nextDouble();
        }

        // Mostrar todas las ventas
        System.out.println("\nVentas registradas:");
        for (int i = 0; i < ventas.length; i++) {
            System.out.printf("%s: %.2f%n", dias[i], ventas[i]);
        }

        //  Calcular total y promedio
        double total = 0.0;
        for (int i = 0; i < ventas.length; i++) {
            total += ventas[i];
        }
        double promedio = total / ventas.length;
        System.out.printf("%nTotal semanal: %.2f%n", total);
        System.out.printf("Promedio diario: %.2f%n", promedio);

        //  Día con mayor y menor venta
        int idxMayor = 0;
        int idxMenor = 0;
        for (int i = 1; i < ventas.length; i++) {
            if (ventas[i] > ventas[idxMayor]) {
                idxMayor = i;
            }
            if (ventas[i] < ventas[idxMenor]) {
                idxMenor = i;
            }
        }
        System.out.println("Día con mayor venta: " + dias[idxMayor] + " ( " + ventas[idxMayor] + " )");
        System.out.println("Día con menor venta: " + dias[idxMenor] + " ( " + ventas[idxMenor] + " )");

        sc.close();
    }
}
