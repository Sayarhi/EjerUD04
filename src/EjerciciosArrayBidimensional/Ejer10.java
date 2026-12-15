/**
 * 7.2 Arrays bidimensionales
 *
 * 10. Realiza el juego de las tres en raya.
 * 
 * @author Marcos
 */

package EjerciciosArrayBidimensional;
import java.util.Scanner;
public class Ejer10 {

  static final String JUGADOR = "•";
  static final String ORDENADOR = "X";
  
  public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
 
    String[][] tablero = new String[3][3];
    int filas=tablero.length;
    int columnas= tablero[0].length;
    int movimientos = 0;
    boolean jugadorGana = false;
    boolean ordenadorGana = false;
    String nombreFila = "cba";
    String coordenadas;
    
    // inicializa el tablero
    for(int f = 0; f < filas; f++) {
      for(int c = 0; c < columnas; c++) {
        tablero[f][c] = " ";
      }
    }
      

    // juego 
    do {
      
      // pinta el tablero
      System.out.println("  ░░░░░░░░░░░░░░░");
      for(int f = 0; f < filas; f++) {
        System.out.print(nombreFila.charAt(f)+ " ░");
        for(int c = 0; c < columnas; c++) {
          System.out.print("░ " + tablero[f][c] + " ");
          }
        System.out.println("░░");
        System.out.println("  ░░░░░░░░░░░░░░░");
      }
      System.out.println("     1   2   3\n");
      
      // pide las coordenadas
      System.out.print("Introduzca las coordenadas, por ejemplo b2: ");
      coordenadas = s.nextLine();
      int fila = nombreFila.indexOf(coordenadas.charAt(0));
      int columna = coordenadas.charAt(1) - 1 - 48;
      tablero[fila][columna] = JUGADOR;
      movimientos++;
      
      // comprueba si gana el jugador
      jugadorGana = (
        (tablero[0][0] == JUGADOR) && (tablero[0][1] == JUGADOR) && (tablero[0][2] == JUGADOR) ||
        (tablero[1][0] == JUGADOR) && (tablero[1][1] == JUGADOR) && (tablero[1][2] == JUGADOR) ||
        (tablero[2][0] == JUGADOR) && (tablero[2][1] == JUGADOR) && (tablero[2][2] == JUGADOR) ||
        (tablero[0][0] == JUGADOR) && (tablero[1][0] == JUGADOR) && (tablero[2][0] == JUGADOR) ||
        (tablero[0][1] == JUGADOR) && (tablero[1][1] == JUGADOR) && (tablero[2][1] == JUGADOR) ||
        (tablero[0][2] == JUGADOR) && (tablero[1][2] == JUGADOR) && (tablero[2][2] == JUGADOR) ||
        (tablero[0][0] == JUGADOR) && (tablero[1][1] == JUGADOR) && (tablero[2][2] == JUGADOR) ||
        (tablero[0][2] == JUGADOR) && (tablero[1][1] == JUGADOR) && (tablero[2][0] == JUGADOR)
      );
      
      if (!jugadorGana && (movimientos < 9)) {
        // juega el ordenador
        do {
          fila = (int)(Math.random() * 3);
          columna = (int)(Math.random() * 3);
        } while (!tablero[fila][columna].equals(" "));
        
        tablero[fila][columna] = ORDENADOR;
        movimientos++;
        // comprueba si gana el ordenador
        ordenadorGana = (
          (tablero[0][0] == ORDENADOR) && (tablero[0][1] == ORDENADOR) && (tablero[0][2] == ORDENADOR) ||
          (tablero[1][0] == ORDENADOR) && (tablero[1][1] == ORDENADOR) && (tablero[1][2] == ORDENADOR) ||
          (tablero[2][0] == ORDENADOR) && (tablero[2][1] == ORDENADOR) && (tablero[2][2] == ORDENADOR) ||
          (tablero[0][0] == ORDENADOR) && (tablero[1][0] == ORDENADOR) && (tablero[2][0] == ORDENADOR) ||
          (tablero[0][1] == ORDENADOR) && (tablero[1][1] == ORDENADOR) && (tablero[2][1] == ORDENADOR) ||
          (tablero[0][2] == ORDENADOR) && (tablero[1][2] == ORDENADOR) && (tablero[2][2] == ORDENADOR) ||
          (tablero[0][0] == ORDENADOR) && (tablero[1][1] == ORDENADOR) && (tablero[2][2] == ORDENADOR) ||
          (tablero[0][2] == ORDENADOR) && (tablero[1][1] == ORDENADOR) && (tablero[2][0] == ORDENADOR)
        );
      }

    } while (!jugadorGana && !ordenadorGana && (movimientos < 9));

    // pinta el tablero
    System.out.println("  ░░░░░░░░░░░░░░░");
    for(int f = 0; f < filas; f++) {
      System.out.print(nombreFila.charAt(f)+ " ░");
      for(int c = 0; c < columnas; c++) {
        System.out.print("░ " + tablero[f][c] + " ");
        }
      System.out.println("░░");
      System.out.println("  ░░░░░░░░░░░░░░░");
    }
    System.out.println("     1   2   3\n");

    if (jugadorGana) {
      System.out.println("¡Enhorabuena! ¡Has ganado!");
    } else if (ordenadorGana) {
      System.out.println("Gana el ordenador.");
    } else {
      System.out.println("Empate. No gana nadie.");
    }
    s.close();
  }
}

