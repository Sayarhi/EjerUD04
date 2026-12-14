package ClaseString;

import java.util.Scanner;

public class CompararLongitudes {
    public static void main(String[] args) {
        //Scanner
        Scanner datos = new Scanner(System.in);

        //arrays y variables
        String palabra1 = "";
        String palabra2 = "";
        int long1 = 0;
        int long2 = 0;

        //pedimos la primera palabra y validamos que no este vacia ni tenga espacios
        do {
            System.out.print("Introduce la primera palabra: ");
            palabra1 = datos.nextLine().trim();

            if (palabra1.isEmpty() || palabra1.contains(" ")) {
                System.out.println("Error: introduce una sola palabra sin espacios.");
            }
        } while (palabra1.isEmpty() || palabra1.contains(" "));

        //pedimos la segunda palabra y validamos que no este vacia ni tenga espacios
        do {
            System.out.print("Introduce la segunda palabra: ");
            palabra2 = datos.nextLine().trim();

            if (palabra2.isEmpty() || palabra2.contains(" ")) {
                System.out.println("Error: introduce una sola palabra sin espacios.");
            }
        } while (palabra2.isEmpty() || palabra2.contains(" "));

        //calculamos la longitud de cada palabra
        long1 = palabra1.length();
        long2 = palabra2.length();

        //comparamos longitudes
        System.out.println("\"" + palabra1 + "\" tiene " + long1 + " caracteres.");
        System.out.println("\"" + palabra2 + "\" tiene " + long2 + " caracteres.");

        if (long1 > long2) {
            System.out.println("La palabra más larga es: " + palabra1);
        } else if (long2 > long1) {
            System.out.println("La palabra más larga es: " + palabra2);
        } else {
            System.out.println("Ambas palabras tienen la misma longitud.");
        }

        datos.close();
    }
}