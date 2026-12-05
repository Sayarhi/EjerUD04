package ArraysEjemplos;
import java.util.Scanner;

/**
 * Clase principal EvaluaRA6 (1º DAM).
 */
public class EvaluaRA6 {

    public static void main(String[] args) {
        final int OPCION_SALIR = 0;
        final int OPCION_MATRIZ = 1;
        final int OPCION_TRADUCTOR = 2;
        final int TAM = 3;

        final String NORTE = "Javalin, javalon";
        final String SUR = "javalen, len, len";

        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            boolean opcionValida = false;
            while (!opcionValida) {
                System.out.println("MENU");
                System.out.println("0- Salir");
                System.out.println("1- Matriz Mágica");
                System.out.println("2- Traductor Javalandia");
                System.out.print("Elija opción: ");
                String entradaOpcion = sc.nextLine().trim();

                try {
                    opcion = Integer.parseInt(entradaOpcion);
                    if (opcion == OPCION_SALIR || opcion == OPCION_MATRIZ || opcion == OPCION_TRADUCTOR) {
                        opcionValida = true;
                    } else {
                        System.out.println("Opción no válida. Solo se permiten 0, 1 y 2. Inténtelo de nuevo.\n");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada no válida (no introduzca letras ni decimales). Inténtelo de nuevo.\n");
                }
            }

            if (opcion == OPCION_MATRIZ) {
                int[][] matriz = new int[TAM][TAM];

                for (int fila = 0; fila < TAM; fila++) {
                    for (int col = 0; col < TAM; col++) {
                        boolean numeroValido = false;
                        while (!numeroValido) {
                            System.out.print("Elemento [" + fila + "] [" + col + "]: ");
                            String entradaNum = sc.nextLine().trim();

                            try {
                                matriz[fila][col] = Integer.parseInt(entradaNum);
                                numeroValido = true;
                            } catch (NumberFormatException e) {
                                System.out.println("Valor no válido. Introduzca un número entero e inténtelo de nuevo.");
                            }
                        }
                    }
                }

                int[] sumaFilas = new int[TAM];
                int[] sumaCols = new int[TAM];
                int diagPrincipal = 0;
                int diagSecundaria = 0;

                for (int i = 0; i < TAM; i++) {
                    for (int j = 0; j < TAM; j++) {
                        sumaFilas[i] = sumaFilas[i] + matriz[i][j];
                        sumaCols[j] = sumaCols[j] + matriz[i][j];
                    }
                    diagPrincipal = diagPrincipal + matriz[i][i];
                    diagSecundaria = diagSecundaria + matriz[i][TAM - 1 - i];
                }

                // Uso obligatorio de for-each
                int sumaTotal = 0;
                for (int[] filaActual : matriz) {
                    for (int valor : filaActual) {
                        sumaTotal = sumaTotal + valor;
                    }
                }

                // Conversión explícita de tipo
                double sumaDouble = sumaTotal;
                int sumaEntera = (int) sumaDouble;

                // Pintar matriz y sumatorios
                System.out.println();
                for (int i = 0; i < TAM; i++) {
                    for (int j = 0; j < TAM; j++) {
                        System.out.print(matriz[i][j] + "\t");
                    }
                    System.out.println("| " + sumaFilas[i]);
                }

                System.out.println("------------------------");
                for (int j = 0; j < TAM; j++) {
                    System.out.print(sumaCols[j] + "\t");
                }
                System.out.println("| D1:" + diagPrincipal + " D2:" + diagSecundaria + " (Total:" + sumaEntera + ")");

                // Comprobar si es mágica
                boolean esMagica = true;
                if (diagPrincipal != diagSecundaria) {
                    esMagica = false;
                }
                for (int sf : sumaFilas) {
                    if (sf != diagPrincipal) {
                        esMagica = false;
                    }
                }
                for (int scCol : sumaCols) {
                    if (scCol != diagPrincipal) {
                        esMagica = false;
                    }
                }

                if (esMagica) {
                    System.out.println("La matriz es mágica");
                } else {
                    System.out.println("La matriz no es mágica");
                }
            } else if (opcion == OPCION_TRADUCTOR) {
                System.out.println("Bienvenido a JAVALANDIA: Javalin, javalon ------- javalen, len, len");
                System.out.print("Escriba una frase: ");
                String frase = sc.nextLine();

                boolean esJavalandia = false;

                if (frase.startsWith(NORTE)) {
                    String resto = frase.substring(NORTE.length());
                    if (resto.startsWith(" ") && resto.trim().length() > 0) {
                        System.out.println("Usted habla Javalandia");
                        System.out.println("El traductor dice: " + resto.trim());
                        esJavalandia = true;
                    }
                }

                if (!esJavalandia && frase.endsWith(SUR)) {
                    String inicio = frase.substring(0, frase.length() - SUR.length());
                    if (inicio.endsWith(" ") && inicio.trim().length() > 0) {
                        System.out.println("Usted habla Javalandia");
                        System.out.println("El traductor dice: " + inicio.trim());
                        esJavalandia = true;
                    }
                }

                if (!esJavalandia) {
                    System.out.println("No es idioma de Javalandia");
                }
            } else if (opcion == OPCION_SALIR) {
                System.out.println("Saliendo del programa...");
            }

            System.out.println();
        } while (opcion != OPCION_SALIR);

        sc.close();
    }
}