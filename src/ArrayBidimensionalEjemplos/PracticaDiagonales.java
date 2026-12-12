package ArrayBidimensionalEjemplos;
/**
 * Matriz de 3x3 y marca solo la diagonal principal
 * PracticaDiagonales
 */
public class PracticaDiagonales {
    public static void main(String[] args) {
        //Arrays y variables
        final int FILA=3;
        final int COLUMN=3;

        int[][]tablero=new int[FILA][COLUMN];
        
        //tablero con casillas guardadas
        for(int f=0;f<tablero.length;f++){
            for(int c=0;c<tablero[f].length;c++){
                //dentro dejamos ya guardado las posiciones de la tabla que queremos marcadas
                //es decir, las diagonales con un if/else
                if (f==c||f+c==tablero[f].length-1) { //f+c tiene que dar el mismo resultado de la lonmitud del array -1
                    tablero[f][c]=1;
                } else {
                    tablero[f][c]=0;
                }
            }
        }

        //mostramos el tablero con los resultados
        for(int f=0;f<tablero.length;f++){
            for(int c =0;c<tablero[f].length;c++){
                System.out.print(tablero[f][c]+" ");
            }
            System.out.println();
        }
    }
}
