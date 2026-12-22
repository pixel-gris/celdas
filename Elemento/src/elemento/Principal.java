package elemento;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // nextLine permite nombres con espacios, como "Arroz integral"
        System.out.println("Ingrese el nombre del producto:");
        String nombre = sc.nextLine().trim();
        System.out.println("Ingrese el código del producto:");
        String codigo = sc.nextLine().trim();
        double precio = leerPrecio(sc);

        Producto pr = new Producto(codigo, nombre, precio);
        pr.imprimir();
    }

    // Pregunta hasta recibir un precio válido (con punto o coma decimal)
    private static double leerPrecio(Scanner sc) {
        while (true) {
            System.out.println("Ingrese el precio del producto:");
            try {
                double precio = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
                if (precio >= 0) {
                    return precio;
                }
                System.out.println("El precio no puede ser negativo.");
            } catch (NumberFormatException e) {
                System.out.println("Eso no es un número. Intente de nuevo.");
            }
        }
    }
}
