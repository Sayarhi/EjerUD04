package ArrayBidimensionalEjemplos;

import java.util.Scanner;

/**
- Mini juego "Busca el tesoro"
- 
- Se colocan una mina y un tesoro de forma aleatoria en un cuadrante de 
- 4 filas y 5 columnas. El usuario intentará aeriuar dónde está el tesoro. 
- BuscaTesoro
 */
public class BuscaTesoro {
    public static void main(String[] args) {
        Scanner datos=new Scanner(System.in);
        //se define constantes para representar el contenido de las celdas
        final int VACIO =0;
        final int MINA=1;
        final int TESORO=2;
        final int INTENTO=3;

        int c;
        int f;
        int [][] tablero= new int[5][4];


        //inicializamos el array vacio
        for(c=0;c<4;c++){
            for(f=0;f<5;f++){
                tablero[f][c] = VACIO;
            }
        }

        //colocación de la mina
        int minaC=(int)(Math.random()*5);
        int minaF=(int)(Math.random()*4);

        tablero[minaF][minaC]=MINA;

        //coloca el tesoro
        int tesoroC;
        int tesoroF;
        do {
            tesoroC=(int)(Math.random()*5);
            tesoroF=(int)(Math.random()*4);
        } while ((minaC==tesoroC)&&(minaF==tesoroF)); //esta linea es para que no coincidan en la casilla de la mina
        tablero[tesoroC][tesoroF]=TESORO; 

        //
        System.out.println(" ¡Busca el tesoro! ");
        boolean salir=false;
        String ca="";
        //pinta el tablero
        do {
            for(f=3;f>=0;f--){
                System.out.print("|");

                for(c=0;c<5;c++){
                    if (tablero[c][f]==INTENTO) {
                        System.out.print("X ");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
            System.out.println(" ----------\n 0 1 2 3 4\n");

            //petición de cordenadas(filas y columnas) con hasNextInt()
            c = -1;
            while (c < 0 || c > 4) {
                System.out.print("Columna: ");
                if (datos.hasNextInt()) {
                    c = datos.nextInt();
                    if (c < 0 || c > 4) {
                        System.out.println("Error: no se puede usar eso, solamente números entre 0 y 4.");
                    }
                } else {
                    System.out.println("Error: no se puede usar eso, solamente números.");
                    datos.next();
                }
            }

            f = -1;
            while (f < 0 || f > 3) {
                System.out.print("Fila: ");
                if (datos.hasNextInt()) {
                    f = datos.nextInt();
                    if (f < 0 || f > 3) {
                        System.out.println("Error: no se puede usar eso, solamente números entre 0 y 3.");
                    }
                } else {
                    System.out.println("Error: no se puede usar eso, solamente números.");
                    datos.next();
                }
            }

            //mira lo que hay dentro de las coordenadas
            switch (tablero[c][f]) {
                case VACIO:
                    tablero[c][f]=INTENTO;
                    break;
                
                case MINA:
                    System.out.println("Lo siento, has perdido.");
                    salir=true;
                    break;
                
                case TESORO:
                    System.out.println("¡Enhorabuena! ¡Has encontrado el tesoro!");
                    salir = true;
                    break;
        
                default:
            }
        } while (!salir);

        //pinta el cuadrante
        for(f=3;f>=0;f--){
            System.out.print(f+" ");
            for(c=0;c<5;c++){
                switch (tablero[c][f]) {
                    case VACIO:
                        ca=" ";
                        break;
                    case MINA:
                        ca="* ";
                        break;
                    
                    case TESORO:
                        ca="$ ";
                        break;
                    case INTENTO:
                        ca="X ";
                        break;
                    default:
                }
                System.out.print(ca);
            }
            System.out.println();
        }
        System.out.println(" ----------\n 0 1 2 3 4\n");
    }
}