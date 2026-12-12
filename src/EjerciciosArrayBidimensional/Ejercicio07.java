package EjerciciosArrayBidimensional;
import java.util.Scanner;

/**
 * Mini juego "Busca el tesoro" (Ejercicio 7)
 *
 * Se colocan una mina y un tesoro de forma aleatoria en un cuadrante de
 * 4 filas (0..3) y 5 columnas (0..4). Si el usuario cae en una casilla vacía
 * a una casilla de distancia de la mina, se muestra un aviso.
 * @author Andrea
 */

public class Ejercicio07 {
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);

        // Constantes para representar el contenido de las celdas
        final int VACIO = 0;
        final int MINA = 1;
        final int TESORO = 2;
        final int INTENTO = 3;

        final int FILAS = 4;
        final int COLUMNAS = 5;

        int[][] tablero = new int[FILAS][COLUMNAS];

        // Inicializamos el tablero vacío
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                tablero[f][c] = VACIO;
            }
        }

        // Colocación aleatoria de la mina
        int minaF = (int) (Math.random() * FILAS);
        int minaC = (int) (Math.random() * COLUMNAS);
        tablero[minaF][minaC] = MINA;

        // Colocación aleatoria del tesoro (sin coincidir con la mina)
        int tesoroF;
        int tesoroC;
        do {
            tesoroF = (int) (Math.random() * FILAS);
            tesoroC = (int) (Math.random() * COLUMNAS);
        } while (minaF == tesoroF && minaC == tesoroC);
        tablero[tesoroF][tesoroC] = TESORO;

        System.out.println("¡Busca el tesoro!");
        boolean salir = false;

        do {
            // Pinta el tablero oculto (de arriba hacia abajo: fila 3 a 0)
            for (int f = FILAS - 1; f >= 0; f--) {
                System.out.print(f + " |");
                for (int c = 0; c < COLUMNAS; c++) {
                    if (tablero[f][c] == INTENTO) {
                        System.out.print("X ");
                    } else {
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }
            System.out.println("  -----------\n   0 1 2 3 4\n");

            // Reiniciamos c y f en cada turno para obligar a pedir ambas coordenadas
            int c = -1;
            while (c < 0 || c >= COLUMNAS) {
                System.out.print("Columna (0-4): ");
                if (datos.hasNextInt()) {
                    c = datos.nextInt();
                    if (c < 0 || c >= COLUMNAS) {
                        System.out.println("Error: solamente números entre 0 y 4.");
                    }
                } else {
                    System.out.println("Error: solamente números.");
                    datos.next();
                }
            }

            int f = -1;
            while (f < 0 || f >= FILAS) {
                System.out.print("Fila (0-3): ");
                if (datos.hasNextInt()) {
                    f = datos.nextInt();
                    if (f < 0 || f >= FILAS) {
                        System.out.println("Error: solamente números entre 0 y 3.");
                    }
                } else {
                    System.out.println("Error: solamente números.");
                    datos.next();
                }
            }

            // Comprueba el contenido de la casilla elegida
            switch (tablero[f][c]) {
                case VACIO:
                    tablero[f][c] = INTENTO;

                    // Comprueba si hay una mina a 1 casilla de distancia (incluyendo diagonales)
                    boolean minaCerca = false;
                    for (int df = Math.max(0, f - 1); df <= Math.min(FILAS - 1, f + 1); df++) {
                        for (int dc = Math.max(0, c - 1); dc <= Math.min(COLUMNAS - 1, c + 1); dc++) {
                            if (!(df == f && dc == c) && tablero[df][dc] == MINA) {
                                minaCerca = true;
                            }
                        }
                    }

                    if (minaCerca) {
                        System.out.println("¡Cuidado! ¡Hay una mina cerca!");
                    }
                    break;

                case MINA:
                    System.out.println("Lo siento, has perdido.");
                    salir = true;
                    break;

                case TESORO:
                    System.out.println("¡Enhorabuena! ¡Has encontrado el tesoro!");
                    salir = true;
                    break;

                case INTENTO:
                    System.out.println("Ya habías probado esa casilla.");
                    break;

                default:
                    break;
            }
        } while (!salir);

        // Pinta el cuadrante final revelado
        System.out.println("\n--- Tablero final ---");
        for (int f = FILAS - 1; f >= 0; f--) {
            System.out.print(f + " |");
            for (int c = 0; c < COLUMNAS; c++) {
                String ca;
                switch (tablero[f][c]) {
                    case VACIO:
                        ca = "  ";
                        break;
                    case MINA:
                        ca = "* ";
                        break;
                    case TESORO:
                        ca = "$ ";
                        break;
                    case INTENTO:
                        ca = "X ";
                        break;
                    default:
                        ca = "  ";
                }
                System.out.print(ca);
            }
            System.out.println();
        }
        System.out.println("  -----------\n   0 1 2 3 4\n");

        datos.close();
    }

}
