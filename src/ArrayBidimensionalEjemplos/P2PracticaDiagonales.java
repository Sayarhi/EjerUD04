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
        int contador=0;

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

                if (filPieza>='1' && filPieza<='5' && colPieza>='a'&& colPieza<='e') {
                    columnaPieza= colPieza-'a';
                    filaPieza = filPieza -'1';

                } else {
                    System.out.println("introduce una columna de 'a' - 'e' y una fila de 1-5");
                }
            } else {
                System.out.println("Error.Tiene que ser 2 caracteres, una letra y un número");
            }
        }

        //guardo el registro de donde está la pieza
        tablero[filaPieza][columnaPieza]=PIEZA;

        for(int f=0;f<tablero.length;f++){
            for(int c=0;c<tablero[f].length;c++){
                if ((f==filaPieza && c==columnaPieza)) {
                    tablero[f][c]=PIEZA;
                }else if ((f-filaPieza)==(c-columnaPieza)) {//si lo quisiera mostrar al revés sería-----> (f-filaPieza)==-(c-columnaPieza)
                    tablero[f][c]=POSIBLES;
                    contador++;

                    // Conversión de los números tipo char de nuevo
                    char letraCol = (char) ('a' + c);
                    char letraFil = (char) ('1' + f);
                    System.out.print(letraCol + "" + letraFil + " ");
                }
            }
        }
        System.out.println();

        //dibujo de la tabla con el resultado
        System.out.println("\n +--------------+");
        for(int f=tablero.length-1;f>=0;f--){
            System.out.print((f+1)+" | ");
            for(int c=0;c<tablero[f].length;c++){
                System.out.print(tablero[f][c]+" ");
            }
            System.out.println("|");
        }
        System.out.println("\n +-------------+");
        System.out.println("   a b c d e ");

        System.out.println("Tus opciones de mover son: "+contador);
    }
}
