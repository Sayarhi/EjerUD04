// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package EjerciciosArrayDimensional;

import java.util.Scanner;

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

        resultado[n]=num[posicion];
        
        
   }
}
