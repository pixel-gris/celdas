package figuras;

import java.util.Scanner;

public class Principal {

    private static final double MAXIMO = 20;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double altura = leerMedida(sc, "Ingrese la altura del rectángulo: ");
        double ancho = leerMedida(sc, "Ingrese el ancho del rectángulo: ");

        Rectangulo r = new Rectangulo(altura, ancho);
        System.out.println("El área es de: " + r.calcularArea());
        System.out.println("El perímetro es de: " + r.calcularPerimetro());
    }

    // Pregunta hasta recibir un número mayor que 0 y de máximo 20.
    // Acepta decimales con punto o con coma.
    private static double leerMedida(Scanner sc, String mensaje) {
        while (true) {
            System.out.println(mensaje);
            try {
                double valor = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
                if (valor > 0 && valor <= MAXIMO) {
                    return valor;
                }
                System.out.println("La medida debe ser mayor que 0 y no pasar de 20.");
            } catch (NumberFormatException e) {
                System.out.println("Eso no es un número. Intente de nuevo.");
            }
        }
    }
}
