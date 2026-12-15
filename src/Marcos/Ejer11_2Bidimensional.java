package Marcos;
/**
 * Modifica el ejercicio anterior (Ejer11_1Bidimensiona) de forma que se muestre
 * la diagonal de los números que va desde la esquina inferior derecha a la
 * esquina superior izquierda
 * Muestra ademas maximo, minimo y media
 * 
 * Ejer11_2Bidimensional
 * 
 * @author Marcos Alvarez Benito
 */
public class Ejer11_2Bidimensional {
    public static void main(String[] args) {
        //Declaro array y variables
        int[][] num = new int[10][10];
        int filas = num.length;
        int columnas = num[0].length;

        int maximo = 200;
        int minimo = 300;
        int media = 0;

        //genero los números aleatorios y los almaceno en el array
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                num[f][c] = (int)(Math.random() * 101) + 200;
                //Muestro el array
                System.out.printf("%5d", num[f][c]);
            }
            System.out.println();
        }

        //recorro la diagonal que va desde la esquina inferior derecha a la superior izquierda
        //muestro los valores del array
        System.out.println("Los valores de la diagonal (esquina inferior-derecha a superior-izquierda) son:");
        for (int i = num.length - 1; i >= 0; i--) {
            int numero = num[i][i]; //creo una copia para no modificar nada del array original
            System.out.print(numero + " ");

            //compruebo el maximo y lo almaceno
            if (numero > maximo) {
                maximo = numero;
            }

            //compruebo el mínimo y lo almaceno
            if (numero < minimo ) {
                minimo = numero;
            }

            //calculo la media
            media += numero;
        }
        System.out.println();

        //Muestro el resultado
        System.out.print("\nEl valor máximo de la diagonal es " + maximo);
        System.out.print("\nEl valor minimo de la diagonal es " + minimo);
        System.out.print("\nLa media de los valores de la diagonal es " + media);
    }
}
