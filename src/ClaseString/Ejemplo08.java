package ClaseString;

import java.util.Scanner;
/**
 * Leer dos cadenas de texto y decir si son equivalentes(si son iguales ignorando las mayus
 * y los espacios del principio y del final)
 * Ejemplo08
 */
public class Ejemplo08 {
    public static void main(String[] args) {
        //Scanner
        Scanner datos= new Scanner(System.in);

        //array y variables
        String cad1;
        String cad2;
        String limp1;
        String limp2;

        //petición de datos
        System.out.print("Introduce la primera cadena: ");
        cad1=datos.nextLine();

        System.out.print("Introduce la segunda cadena: ");
        cad2=datos.nextLine();

        limp1=cad1.trim().toLowerCase();
        limp2=cad2.trim().toLowerCase();

        if (limp1.equals(limp2)) {
            System.out.println("Las cadenas son equivalentes.");
        } else {
            System.out.println("Las cadenas No son equivalentes.");
        }
        datos.close();
    }
}
