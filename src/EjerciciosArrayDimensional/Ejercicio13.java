package EjerciciosArrayDimensional;

import java.util.Scanner;

/**
 * -Escribe un programa que rellene un array de 100 elementos 
 * -Números aleatorios que deben aparecer son entre 0-500
 * -Pregunta al usuario si quiere desacar el máx o mini número
 * -Se debe mostrar el array con el resultado de la elección
 * Ejercicio13
 */
public class Ejercicio13 {
    public static void main(String[] args) {
        //Creación del Scanner
        Scanner datos= new Scanner(System.in);

        //Arrays y variables
        int [] num = new int[100];
        String opciones;
        boolean validacion=false;
        int max;
        int mini;

        //Muestra del array con los números aleatorios
        for(int i=0;i<num.length;i++){
            num[i] = (int)(Math.random()*501);
            System.out.print(num[i]+" ");
        }

        do {
            System.out.println("¿Qué quieres destacar? (1-máximo o 2-mínimo)");
            opciones=datos.nextLine();
            if (opciones == "1") {
                
            } else if(opciones =="2") {
                
            } else{
                System.out.println("Lo sentimos, tienen que ser la opción 1 -2.");
            }  
        } while (!validacion);
        
    }
}
