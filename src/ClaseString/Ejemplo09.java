package ClaseString;

import java.util.Scanner;
/**
 * Leer una cedan de texto por teclado y pedir un n'mero entre 1-25 para encriptarla.
 * La encriptación consiste en cambiar cada caracter de la cadena por el correspondiente 
 * a su codg ascii más el número leido. Mostrar la frase encriptada.
 * Ejemplo09
 */
public class Ejemplo09 {
    public static void main(String[] args) {
        //Scanner
        Scanner datos= new Scanner(System.in);

        //varibales
        String texto;
        String encriptado="";
        int desp;

        //Petición de datos
        System.out.print("\nIntroduce una cadena de texto: ");
        texto=datos.nextLine();
        do {
            System.out.print("Introduce un número entre el 1-25: ");
            desp = datos.nextInt();
        } while (desp<1||desp>25);
        
        for(int i =0;i<texto.length();i++){
            char c=texto.charAt(i);
            char nuevoChar=(char)(c+ desp);
            encriptado=encriptado+nuevoChar;    
        }

        System.out.println("Frase encriptada: "+ encriptado);
        datos.close();
    }
}
