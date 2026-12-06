package EjerciciosArrayDimensional;

import java.util.Scanner;
/**
 * - Realiza un programa que pida 10 números por teclado y que los almacene en un array
 * - Se mostrará ese array
 * - Pide dos posiciones: inidice y final -----> indice<final y ambos num entre 0-9
 * - El num de inicial pasa a final. El resto de num se rotarán
 * - Se debe mostrar elarray resultante
 * Ejercicio12
 * @author Andrea
 */
public class Ejercicio12 {
   

   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[10];
        int[] resultado = new int[10];
        int posicion = 0;
        int fin = 0;
        int inicial = 0;
        int n = 0;
        boolean validacion = false;
        System.out.println("Dime 10 números: ");

        for(int i = 0; i < num.length; ++i) {
            System.out.print("Posición " + i + " : ");
            num[i] = sc.nextInt();
        }

        System.out.print("Indice: ");

        for(int i = 0; i < num.length; ++i) {
            System.out.printf("%4d", i);
        }

        System.out.print("\nValor: ");

        //uso del for-each
        for(int muestra : num) {
            System.out.printf("%4d", muestra);
        }

        do {
            System.out.println("\nDime el valor inicial que vamos a cambiar de posición (0-9): ");
            inicial = sc.nextInt();

            System.out.println("Dime el del final (0-9): ");
            fin = sc.nextInt();

            if (inicial >= 0 && inicial <= 9 && fin >= 0 && fin <= 9 && inicial < fin) {
                posicion = inicial;
                n = fin;
                validacion = true;
            } else {
                System.out.println("Error: ambos números deben estar entre 0 y 9, y el inicial debe ser menor que el final.");
            }

        } while (!validacion);

        //colocación del número inicial en la casilla de final
        //hacemos un for primero para que recorra todo los números y dentro el if-else, según la condición se cambia el número
        for(int i =0; i < num.length;i++){
            //el if hace que, al recorrer el array, cuando llega a la casilla cambia el número al que había en inicial
            if (i == fin) {
                resultado[i] = num[inicial];
            }else if(i>inicial && i <fin) {
                //deja los números en sus posiciones que estén entre el inicial y fin
                resultado[i] = num[i];
            }else{
                //se mueve el resto de casillas que van después de fin
                int origen =(i-1+num.length)%num.length;
                resultado[i]=num[origen];
            }
        }

        //Muestra del resultado
        System.out.print("\nArray final\nIndice: ");
        for (int i = 0; i < resultado.length; i++) {
            System.out.printf("%4d", i);
        }

        System.out.print("\nValor:  ");
        for (int muestra : resultado) {
            System.out.printf("%4d", muestra);
        }
        System.out.println();
        
        
   }
}
