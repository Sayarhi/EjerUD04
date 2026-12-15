package Marcos;
/**
 * Modifica el ejercicio anterior (Ejer11_2Bidimensiona) de forma que se muestre
 * la diagonal de los números que va desde la esquina superior derecha a la
 * esquina inferior izquierda
 * Muestra ademas maximo, minimo y media
 * 
 * Ejer11_3Bidimensional
 * 
 * @author Marcos Alvarez Benito
 */
public class Ejer11_3Bidimensional {
    public static void main(String[] args) {
        //declaro array y variables
        int[][] num = new int[10][10];
        int filas = num.length;
        int columnas = num[0].length;

        int maximo = 200;
        int minimo = 300;
        int media = 0;

        //genero los valores aleatorios que se almacenarán en el array y lo mostramos
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                num[f][c] = (int)(Math.random() * 101) + 200;
                System.out.printf("%5d", num[f][c]);
            }
            System.out.println();
        }

        //recorremos la diagonal que va desde la esquina superior derecha a la inferior izquierda
        //muestro los valores de la diagonal
        System.out.println("Los valores de la diagonal (esquina superior-derecha a inferior-izquierda) son: ");
        for (int i = 0; i < filas; i++) {
            int numero = num[i][columnas - 1 - i];
            System.out.print(numero + " ");

            //compruebo el mayor de los valores de la diagonal
            if (numero > maximo) {
                maximo = numero;
            }
            if (numero < minimo) {
                minimo = numero;
            }

            //calculo la media
            media += numero;
        }
        System.out.println();

        //Resultado
        System.out.print("\nEl valor máximo de la diagonal es " + maximo);
        System.out.print("\nEl valor minimo de la diagonal es " + minimo);
        System.out.print("\nLa media de los valores de la diagonal es " + media);
    }
}
