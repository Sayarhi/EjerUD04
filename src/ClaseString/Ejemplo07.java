package ClaseString;

import java.util.Scanner;
/**
 * Formatear un String leido por teclado, poner todo en minúsculas y el primer caracter en mayúsculas
 * Ejemplo07
 */
public class Ejemplo07 {
    public static void main(String[] args) {
        //Scanner 
        Scanner datos=new Scanner(System.in);

        //variables
        String texto;
        String minus;
        String formateado;

        System.out.print("Introduce un texto: ");
        texto=datos.nextLine();

        minus=texto.toLowerCase();

        if (minus.isEmpty()) {
            formateado="";
        } else {
            formateado= minus.substring(0,1).toUpperCase()+minus.substring(1);
        }
        System.out.println("Texto formateado: "+ formateado);
        datos.close();
    }
}
