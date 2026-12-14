package ClaseString;

import java.util.Scanner;
/**
 * Mostrar un párrafo de varias líneas y pedir una palabra, mostrar el párrafo de nuevo sin
 * esa palabra. Posteeriormente completar el ejercicio haciendo que pida palabras que se
 * irán eliminando hasta que se introduzca la palabra salir.
 * Ejemplo05
 */
public class Ejemplo05 {
    public static void main(String[] args) {
        //Scanner
        Scanner datos= new Scanner(System.in);
        
        //Arrays y variables
        String parrafo = "Hoy hace buen dia para programa. \n"+
                                "Programar en Java requiere paciencia.\n"+
                                "Cada dia se aprende algo nuevo.";
        String palabra;
        //Petición de datos
        System.out.println("---PARRAFO---");
        System.out.println(parrafo);

        while (true) {
            System.out.print("\nEscribe una palabra para eliminar (o 'salir'para terminar): ");
            palabra=datos.nextLine().toUpperCase();

            if (palabra.equalsIgnoreCase("salir")) {
                break;
            }

            parrafo=parrafo.replace(palabra,"");
            System.out.println(parrafo);
        }
        System.out.println("Programa finalizado.");
        datos.close();
    }
}
