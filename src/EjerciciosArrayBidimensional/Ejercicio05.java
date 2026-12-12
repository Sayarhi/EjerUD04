package EjerciciosArrayBidimensional;
/**
 * -Realiza un programa que rellene un array de 6fx10c con n;umeros enteros positivos del 0-100.(ambos incluidos)
 * -El programa debe dar la posición tanto del máx como del mini
 * Ejercicio05
 * @author Andrea
 */
public class Ejercicio05 {
    public static void main(String[] args) {
        //arrays y variables
        int[][] tablero = new int[6][10]; // 6 filas x 10 columnas
        int maxValor = tablero[0][0];
        int filaMax = 0;
        int colMax = 0;

        int minValor = tablero[0][0];
        int filaMin = 0;
        int colMin = 0;

        // Rellenar el array con números aleatorios entre 0 y 1000 (ambos incluidos)
        for (int filas = 0; filas < tablero.length; filas++) {
            for (int columnas = 0; columnas < tablero[filas].length; columnas++) {
                tablero[filas][columnas] = (int) (Math.random() * 101);
            }
        }
        
        // Mostrar tabla y buscar máximo y mínimo
        System.out.println("\n--- TABLERO (6x10) ---");
        for (int filas = 0; filas < tablero.length; filas++) {
            for (int columnas = 0; columnas < tablero[filas].length; columnas++) {
                int actual = tablero[filas][columnas]; //creo una variable auxiliar para que pueda guardar el contenido de esa casilla
                System.out.printf("%5d ", actual);

                if (actual > maxValor) { //comparo el valor de äctual con el de maxValor hasta que no pueda más
                    maxValor = actual;//maxValor guarda el número de actual para actualizar el dato
                    filaMax = filas;//apunta la fila en la que se encuentra
                    colMax = columnas;//lo mismo pero con la columna
                }

                if (actual < minValor) {
                    minValor = actual;
                    filaMin = filas;
                    colMin = columnas;
                }
            }
            System.out.println();
        }

        System.out.println("\nMáximo: " + maxValor + " en la posición [" + filaMax + "][" + colMax + "]");
        System.out.println("Mínimo: " + minValor + " en la posición [" + filaMin + "][" + colMin + "]");
    }
}
