package ClaseString;

import java.util.Scanner;
/**
 * Mostrar un parrafo de varias lineas y pedir una palabra, mostrar todas las posiciones 
 * en las que aparece dicha palabra
 * Ejemplo04
 */
public class Ejemplo04 {
    public static void main(String[] args) {
        //Scanner
        Scanner datos= new Scanner(System.in);
        final String parrafo="Java es un lenguaje muy usado. \n"+
                            "En 1 DAM aprendemos Java desde cero.\n"+
                            "Practicar Java todos los dias ayuda mucho.";
        String palabra;
        boolean encontradaAlguna = false;
        int posicion=0;

        //petición de datos
        System.out.println("--- PARRAFO ---");
        System.out.println(parrafo);
        System.out.println("---------------");

        System.out.print("Introduce la palabra a buscar: ");
        palabra=datos.nextLine();

        while (true) {
            int indice = parrafo.indexOf(palabra,posicion);
            if (indice==-1) {
                break;
            }

            System.out.println("Encontrada en la posición: " + indice);
            encontradaAlguna = true;
            posicion = indice+ palabra.length(); //Avanzamos tras la palabra encontrada
        }

        if (!encontradaAlguna) {
            System.out.println("La palabra no aparece en el párrafo.");
        }
        datos.close();
    }
}
