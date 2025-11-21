import java.util.Scanner;

public class EjercicioCuatro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] temps = new double[7];
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        // Registro de temperaturas
        System.out.println("Ingrese las temperaturas máximas de los últimos 7 días:");
        for (int i = 0; i < temps.length; i++) {
            System.out.print(dias[i] + ": ");
            temps[i] = sc.nextDouble();
        }

        // Mostrar temperaturas y calcular promedio
        double suma = 0.0;
        System.out.println("\nTemperaturas ingresadas:");
        for (int i = 0; i < temps.length; i++) {
            System.out.printf("%s: %.2f%n", dias[i], temps[i]);
            suma += temps[i];
        }

        double promedio = suma / temps.length;
        System.out.printf("%nPromedio de temperaturas: %.2f%n", promedio);

        //  Indicar días con temperatura mayor al promedio
        System.out.println("\nDías con temperatura superior al promedio:");
        boolean alguno = false;

        for (int i = 0; i < temps.length; i++) {
            if (temps[i] > promedio) {
                System.out.println("- " + dias[i] + " (" + temps[i] + ")");
                alguno = true;
            }
        }

        if (!alguno) {
            System.out.println("Ningún día superó el promedio.");
        }

        sc.close();
    }
}

