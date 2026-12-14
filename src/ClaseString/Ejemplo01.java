package ClaseString;

import java.util.Scanner;
/**
 * Calculamos la longitud de la cadena de caracteres
 * Ejemplo01
 */
public class Ejemplo01 {
    public static void main(String[] args) {
        //clase Scanner
        Scanner datos= new Scanner(System.in);

        //variables
        String cad1;
        String cad2;

        //petición de datos
        System.out.print("Introduce la primera cadena: ");
        cad1=datos.nextLine();
        
        System.out.print("\nIntroduce la segunda cadena: ");
        cad2=datos.nextLine();

        if (cad1.length()>cad2.length()) {
            System.out.println("Mayor: "+ cad1+"  | Longitud: "+cad1.length());
        } else if (cad2.length()>cad1.length()) {
            System.out.println("Mayor: "+ cad2+"  | Longitud: "+cad2.length());
        } else {
            System.out.println("Ambas tienen la misma longitud: "+cad1.length());            
        }
        datos.close();
    }
}
