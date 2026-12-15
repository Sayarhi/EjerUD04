package ClaseString;

import java.util.Scanner;

public class CambiarUnaVocal {
    public static void main(String[] args) {
        //Scanner
        Scanner datos = new Scanner(System.in);

        //arrays y variables
        String frase = "";
        String entradaVocal = "";
        String entradaNueva = "";
        String resultado = "";
        char vocalBuscar = ' ';
        char vocalMinus = ' ';
        char vocalMayus = ' ';
        char letraNueva = ' ';

        //pedimos la frase
        System.out.print("Introduce una frase: ");
        frase = datos.nextLine();

        //pedimos que vocal quiere cambiar
        do {
            System.out.print("¿Qué vocal quieres cambiar? (a, e, i, o, u): ");
            entradaVocal = datos.nextLine().trim().toLowerCase();

            if (!entradaVocal.equals("a") && !entradaVocal.equals("e")
                    && !entradaVocal.equals("i") && !entradaVocal.equals("o")
                    && !entradaVocal.equals("u")) {
                System.out.println("Error: introduce una vocal válida (a, e, i, o, u).");
            }
        } while (!entradaVocal.equals("a") && !entradaVocal.equals("e")
                && !entradaVocal.equals("i") && !entradaVocal.equals("o")
                && !entradaVocal.equals("u"));

        //pedimos la nueva letra o vocal por la que se cambiara
        do {
            System.out.print("¿Por qué letra o vocal la quieres cambiar?: ");
            entradaNueva = datos.nextLine().trim();

            if (entradaNueva.length() != 1) {
                System.out.println("Error: introduce un solo carácter.");
            }
        } while (entradaNueva.length() != 1);

        String vocalMayusTexto = entradaVocal.toUpperCase();
        vocalMinus = entradaVocal.charAt(0);
        vocalMayus = vocalMayusTexto.charAt(0);
        letraNueva = entradaNueva.charAt(0);

        //recorremos la frase y cambiamos solo la vocal elegida
        for (int i = 0; i < frase.length(); i++) {
            char actual = frase.charAt(i);

            if (actual == vocalMinus || actual == vocalMayus) {
                resultado = resultado + letraNueva; //----> resultado += letraNueva;
            } else {
                resultado = resultado + actual;
            }
        }

        //mostramos el resultado
        System.out.println("Frase original: " + frase);
        System.out.println("Frase modificada: " + resultado);

        datos.close();
    }
}
