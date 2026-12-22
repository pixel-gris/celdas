package condiciones.y.bucles;

import java.util.Scanner;

public class CondicionesYBucles {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.println("Ingrese el tamaño de la tabla");
        int filas = leerPositivo(leer, "Ingrese número de filas: ");
        int columnas = leerPositivo(leer, "Ingrese número de columnas: ");

        int[][] celda = new int[filas][columnas];
        for (int i = 0; i < filas; i++) {
            System.out.println("Fila " + (i + 1));
            for (int j = 0; j < columnas; j++) {
                celda[i][j] = leerEntero(leer, "Columna " + (j + 1) + ": ");
            }
        }
    }

    private static int leerPositivo(Scanner leer, String mensaje) {
        int numero = leerEntero(leer, mensaje);
        while (numero <= 0) {
            System.out.println("Sea serio y escriba bien :( , los números deben ser positivos");
            numero = leerEntero(leer, mensaje);
        }
        return numero;
    }

    // Repite la pregunta hasta que se escriba un número entero
    private static int leerEntero(Scanner leer, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(leer.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresó mal el dato, digite de nuevo");
            }
        }
    }
}
