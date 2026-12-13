package ArrayBidimensionalEjemplos;

import java.util.Scanner;

/**
 * Array de 5x5
 * Elijes la casilla
 * Marcar solo la diagonal hacia arriba a la derecha y hacia abajo a la izquierda
 * Cuenta las casillas váildas que hay
 * P2PracticaDiagonales
 */
public class P2PracticaDiagonales {
    public static void main(String[] args) {
        //Scanner
        Scanner datos = new Scanner(System.in);

        //Arrays y variables
        char[][]tablero=new char[5][5];
        final char PIEZA = 'P';
        final char POSIBLES = 'x';
        final char VACIOS=' ';

        String posicion;
        int columnaPieza=-1;
        int filaPieza=-1;

        for(int f = 0;f<tablero.length;f++){
            for(int c=0;c<tablero[f].length;c++){
                tablero[f][c]=VACIOS;
                System.out.print("["+tablero[f][c]+"]");
            }
            System.out.println();
        }

        while (columnaPieza==-1 || filaPieza==-1) {
            System.out.print("\nIntroduce la posición de tu pieza(matriz de 5x5): ");
            posicion=datos.next().trim().toLowerCase();

            if (posicion.length()==2) {
                char filPieza=posicion.charAt(1);
                char colPieza=posicion.charAt(0);
            } else {
                System.out.println("Error.Tiene que ser del 1-5 y de a-e");
            }
        }
    }
}
