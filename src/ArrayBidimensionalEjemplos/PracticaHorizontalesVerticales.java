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

        //1-creamos tablero vacio
        for(int f=0;f<tablero.length;f++){
            for(int c=0;c<tablero[f].length;c++){
                tablero[f][c]=VACIO;
                System.out.print("["+tablero[f][c]+"]");
            }
            System.out.println();
        }


    }
}
