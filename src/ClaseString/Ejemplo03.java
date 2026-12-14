package ClaseString;

import java.util.Scanner;
/**
 * Completar el ejercicio anterior añadiendo otro filtro con la terminación del nombre
 * Si se introduce el texto vacío ignorar el filtro.
 * Ejemplo03
 */
public class Ejemplo03 {
    public static void main(String[] args) {
        //Scanner
        Scanner datos=new Scanner(System.in);
        //array y variables
        String[] nombres={"Ana","Antonio","Bea","Carlos","Andres","Elena"};
        String inicio;
        String fin;

        //Petición de datos
        System.out.print("\nTexto inicial (vacío para ignorar): ");
        inicio=datos.nextLine().toLowerCase();
        System.out.print("\nTexto final (vacío para ignorar: ");
        fin=datos.nextLine().toLowerCase();

        System.out.println("Resultados: ");
        for (String nombre : nombres) {
            String nombreMin = nombre.toLowerCase();
            boolean cumpleInicio = inicio.isEmpty() || nombreMin.startsWith(inicio);
            boolean cumplFin = fin.isEmpty() || nombreMin.endsWith(fin);
            
            if(cumpleInicio && cumplFin){
                System.out.println("- "+ nombre);
            }
        }

        datos.close();
    }
}
