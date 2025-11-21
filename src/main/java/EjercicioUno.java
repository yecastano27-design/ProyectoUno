import java.util.Scanner;

public class EjercicioUno {
    public static void main(String[] args) {

        double[] notas = new double[5];
        Scanner scanner = new Scanner(System.in);

        //  Ingreso de notas
        System.out.println("Ingrese las notas de los 5 estudiantes:");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota del estudiante " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        //  Calcular suma y promedio
        double suma = 0.0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }

        double promedio = suma / notas.length;
        System.out.println("\nPromedio del grupo: " + promedio);

        //  Contar aprobados y reprobados
        int aprobados = 0;
        int reprobados = 0;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 60.0) {
                aprobados++;
            } else {
                reprobados++;
            }
        }

        //  Mostrar resultados
        System.out.println("Estudiantes aprobados: " + aprobados);
        System.out.println("Estudiantes reprobados: " + reprobados);

        scanner.close();
    }
}
