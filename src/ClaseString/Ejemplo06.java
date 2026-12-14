package ClaseString;

import java.util.Scanner;
/**
 * Mostrar un párrafo de varias lineas y pedir una palabra del mismo y otra por la que 
 * se quiera sustituir. Imprimir el párrafo con la palabra cambiada.
 * Ejemplo06
 */
public class Ejemplo06 {
    public static void main(String[] args) {
        //Scanner
        Scanner datos= new Scanner(System.in);

        //arrays y variables
        String parrafo="El perro corre  por el parque. \n"+
                        "El perro es muy jugueton.\n"+
                        "Todos quieren al perro." ;
        String vieja;
        String nueva;
        String resultado;
        
        //Petición de datos
        System.out.println("--- PARRAFO ORIGINAL ---");
        System.out.println(parrafo);

        System.out.print("\nPalabra que quieres sustituir: ");
        vieja=datos.nextLine();

        System.out.print("Nueva palabra: ");
        nueva=datos.nextLine();

        resultado=parrafo.replace(vieja, nueva);

        System.out.println("--- PARRAFO ORIGINAL ---");
        System.out.println(resultado);
        datos.close();
    }
}
