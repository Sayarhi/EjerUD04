package EjerciciosArrayBidimensional;

import java.util.Scanner;

public class ejercicio08 {
    public static void main(String[] args) {
        //Scanner
        Scanner datos = new Scanner(System.in);

        //arrays y variables
        char [][] tablero=new char[8][8];
        
        final char VACIO=' ';
        final char ALFIL='A';
        final char POSIBLE='X';
        String posicion;
        int columAlfil=-1;
        int filAlfil=-1;

        //hacemos el tablero
        for(int f=0;f<tablero.length;f++){
            for(int c =0;c<tablero[f].length;c++){
                tablero[f][c]=VACIO;
            }
        }

        //validacion de entrada
        while (columAlfil==-1||filAlfil==-1) {
            System.out.print("Introduzca la posición del alfil: ");
            posicion=datos.next().trim().toLowerCase();

            if(posicion.length()==2){
                char colChar=posicion.charAt(0);
                char filChar=posicion.charAt(1);

                if (colChar>='a' && colChar<='h'&& filChar >= '1' && filChar <= '8') {
                    columAlfil = colChar-'a';
                    filAlfil = filChar- '1';
                }else{
                    System.out.println("Error: introduce una columna de 'a' - 'h' y una fila de 1-8");
                }
            }else{
                System.out.println("Error: introduce una posición válida de 2 caracteres.");
            }
        }

        tablero[filAlfil][columAlfil]= ALFIL;
        
        // Calculamos las casillas diagonales válidas
        System.out.println("El álfil puede moverse a las siguientes posiciones: ");
        for(int f =0; f< tablero.length;f++){
            for(int c= 0; c<tablero[f].length;c++){
                //dice --> excluye la casilla donde ya está el alfil,no es un mmovimiento a otra casilla
                if(!(f==filAlfil && c==columAlfil)&& Math.abs(f-filAlfil) == Math.abs(c-columAlfil)){
                    tablero[f][c] = POSIBLE;

                    //convertimos los números de vuelta a tipo char con un casting
                    char letraCol=(char)('a'+c);
                    char letraFil= (char)('1'+f);
                    System.out.print(""+letraCol+letraFil+" ");
                }
            }
        }
        System.out.println();

        // Dibujamos el tablero con el alfil ('A') y las diagonales ('X')
        System.out.println("\n  +-----------------+");
        for (int f = tablero.length - 1; f >= 0; f--) {
            System.out.print((f + 1) + " | ");
            for (int c = 0; c < tablero[f].length; c++) {
                System.out.print(tablero[f][c] + " ");
            }
            System.out.println("|");
        }
        System.out.println("  +-----------------+");
        System.out.println("    a b c d e f g h");     

    }
}
