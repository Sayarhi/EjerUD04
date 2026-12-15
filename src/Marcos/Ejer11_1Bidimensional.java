package Marcos;
/**
 * Realiza un programa que muestre por pantalla un array de 10x10 relleno de 
 * números aleatorios entre 200 y 300.
 * El programa debe mostrar los números de la diagonal que van desde la 
 * esquina superior izquierda a la esquina inferior derecha
 * Mostrar además máximo, mínimo y media de la diagonal
 * 
 * Ejer11_1Bidimensional
 * 
 * @author Marcos Alvarez Benito
 */
public class Ejer11_1Bidimensional {
    public static void main(String[] args) {
        //Declaro el array
        int[][] num = new int[10][10];
        int filas = num.length;
        int columnas = num[0].length;

        int maximo = 200;
        int minimo = 300;
        int media = 0;

        //genero los valores aleatorios y los almaceno en el array
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c <columnas; c++) {
                num[f][c] = (int)(Math.random() * 101) + 200;
                //Muestro el array
                System.out.printf("%5d", num[f][c]);
            }
            System.out.println();
        }

        //recorremos la diagonal desde esquina superior izquierda a inferior derecha
        //muestro los valores de la diagonal
        System.out.println("Los valores de la diagonal(superior-izquierda a inferior-derecha) son:");
        for (int i = 0 ; i < num.length; i++) { //recorre las filas del array
            int numero = num[i][i];
            System.out.print(numero + " "); //imprime los valores de la diagonal del array

            //comprobamos el máximo de los valores de la diagonal
            if (numero > maximo) {
                maximo = numero;
            }

            //comprobamos el minimo de los valores de la diagonal
            if (numero < minimo) {
                minimo = numero;
            }

            //calculamos la suma de los valores y su media
            media += numero;
        }
        System.out.println();

        //mostramos el maximo, minimo y media de los valores de la diagonal
        System.out.println("\nEl valor máximo de la diagonal es " + maximo);
        System.out.println("El valor mínimo de la diagonal es " + minimo);
        System.out.println("La media de los valores de la diagonal es " + media);
    }
}
