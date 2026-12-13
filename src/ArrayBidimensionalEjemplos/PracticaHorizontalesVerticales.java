package ArrayBidimensionalEjemplos;

import java.util.Scanner;

public class PracticaHorizontalesVerticales {
    public static void main(String[] args) {
        //Scanner
        Scanner datos= new Scanner(System.in);
        
        //array y variables 
        char[][] tablero=new char[8][8];

        final char VACIO=' ';
        final char TORRE='T';
        final char POSIBLES='+';
        String posicion;
        int columTorre=-1;
        int filaTorre=-1;

        //1-creamos tablero vacio
        for(int f=0;f<tablero.length;f++){
            for(int c=0;c<tablero[f].length;c++){
                tablero[f][c]=VACIO;
                System.out.print("["+tablero[f][c]+"]");
            }
            System.out.println();
        }

        //validación de entrada
        while (columTorre==-1 || filaTorre==-1) {
            System.out.println("\nIntroduzca la posción de la torre poniendo 2 carcteres.");
            System.out.print("Tiene que ser de la columna a-h y una fila del 1-8: ");
            posicion=datos.next().trim().toLowerCase();//.trim()quita los espacios en blanco || .toLowerCase para convertir la mayus a minusculas 

            if (posicion.length()==2) {//esta condición hace que controlemos la cantidad de dígitos que podemos colocar
                char colTorre = posicion.charAt(0);
                char filTorre = posicion.charAt(1);

                if (colTorre>='a' && colTorre<='h' && filTorre>='1' && filTorre<='8') { 
                    columTorre=colTorre-'a';
                    filaTorre=filTorre-'1';  
                } else {
                    System.out.println("Tienes que introducir una columna de a-h y una fila del 1-8");
                }
            } else {
                System.out.println("Tienes que introducir una poción válida de 2 caracteres.");
            }
        }
        //una vez colocado la casilla que queremos lo llenamos con la torre
        tablero[filaTorre][columTorre]=TORRE;

        // Calculamos las casillas horizontales y verticales
        for (int f = 0; f < tablero.length; f++) {
            for (int c = 0; c < tablero[f].length; c++) {
                if (f == filaTorre && c == columTorre) {
                    tablero[f][c] = TORRE;
                } else if (f == filaTorre || c == columTorre) {
                    tablero[f][c] = POSIBLES;

                    // Conversión de los números tipo char de nuevo
                    char letraCol = (char) ('a' + c);
                    char letraFil = (char) ('1' + f);
                    System.out.print(letraCol + "" + letraFil + " ");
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
