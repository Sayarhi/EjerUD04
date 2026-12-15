package ArraysEjemplos;

import java.util.Scanner;

public class ImportanteEjemplo {
    public static void main(String[] args) {
        //Scanner
        Scanner datos = new Scanner(System.in);

        //arrays y variables
        final int TAM = 3;
        final String NORTE = "Javalin, javalon";
        final String SUR = "javalen, len, len";
        final String DIGITOS = "0123456789";

        String entradaOpcion = "";
        boolean salir = false;

        int[][] matriz = new int[TAM][TAM];
        int[] sumaFilas = new int[TAM];
        int[] sumaCols = new int[TAM];
        int diag1 = 0;
        int diag2 = 0;
        int sumaTotal = 0;
        double sumaDouble = 0.0;
        int totalEntero = 0;
        boolean esMagica = true;

        String entradaNum = "";
        boolean numeroValido = false;
        int inicio = 0;

        String frase = "";
        String mensaje = "";

        //menu principal
        do {
            System.out.println("MENU");
            System.out.println("0- Salir");
            System.out.println("1- Matriz Mágica");
            System.out.println("2- Traductor Javalandia");
            System.out.print("Elija opción: ");
            entradaOpcion = datos.nextLine().trim();//.trim()evita los espacios en blanco, los elimina

            if (entradaOpcion.matches("[0-2]")) {
                switch (entradaOpcion) {
                    case "0":
                        salir = true;
                        System.out.println("Saliendo del programa...");
                        break;

                    case "1":
                    // Reiniciamos arrays y acumuladores
                        matriz = new int[TAM][TAM];
                        sumaFilas = new int[TAM];
                        sumaCols = new int[TAM];
                        diag1 = 0;
                        diag2 = 0;
                        sumaTotal = 0;
                        esMagica = true;

                        // 1. Leer matriz 3x3 con for[cite: 2]
                        for (int f = 0; f < matriz.length; f++) {
                            for (int c = 0; c < matriz[f].length; c++) {
                                System.out.print("Elemento [" + f + "] [" + c + "]: ");
                                matriz[f][c] = datos.nextInt();
                            }
                        }
                        datos.nextLine(); // Limpiamos el salto de línea tras nextInt()

                        // Sumar cada fila y cada columna
                        for (int f = 0; f < TAM; f++) {
                            for (int c = 0; c < TAM; c++) {
                                sumaFilas[f] += matriz[f][c];
                                sumaCols[c] += matriz[f][c];
                            }
                        }

                        // Sumar las dos diagonales principales (en una 3x3: [0][0]+[1][1]+[2][2] y [0][2]+[1][1]+[2][0])
                        for (int i = 0; i < TAM; i++) {
                            diag1 += matriz[i][i];
                            diag2 += matriz[i][TAM - 1 - i];
}

                        // 3. Sumar todos los elementos con for-each (requisito del PDF)[cite: 2]
                        for (int[] fila : matriz) {
                            for (int num : fila) {
                                sumaTotal += num;
                            }
                        }

                        // Conversión implícita (int -> double) y explícita (double -> int)
                        sumaDouble = sumaTotal;
                        totalEntero = (int) sumaDouble;

                        // 4. Pintar matriz y sumatorios[cite: 2]
                        System.out.println();
                        for (int f = 0; f < TAM; f++) {
                            for (int c = 0; c < TAM; c++) {
                                System.out.print(matriz[f][c] + "\t"); //"\t" --> carcater de tabulación
                            }
                            System.out.println("| " + sumaFilas[f]);
                        }
                        System.out.println("------------------------");
                        for (int c = 0; c < TAM; c++) {
                            System.out.print(sumaCols[c] + "\t");
                        }
                        System.out.println("| D1:" + diag1 + " D2:" + diag2 + " (Total:" + totalEntero + ")");

                        // 5. Comprobar si es mágica: todas las filas, columnas y diagonales deben igualar a diag1[cite: 2, 3]
                        if (diag1 != diag2) {
                            esMagica = false;
                        }
                        for (int i = 0; i < TAM; i++) {
                            if (sumaFilas[i] != diag1 || sumaCols[i] != diag1) {
                                esMagica = false;
                            }
                        }

                        if (esMagica) {
                            System.out.println("La matriz es mágica");
                        } else {
                            System.out.println("La matriz no es mágica");
                        }
                        break;

                    case "2":
                        System.out.println("Bienvenido a JAVALANDIA: Javalin, javalon ------- javalen, len, len");
                        System.out.print("Escriba una frase: ");
                        frase = datos.nextLine();

                        if (frase.startsWith(NORTE + " ")) {
                            mensaje = frase.substring(NORTE.length()).trim();
                            System.out.println("Usted habla Javalandia");
                            System.out.println("El traductor dice: " + mensaje);
                        } else if (frase.endsWith(" " + SUR)) {
                            mensaje = frase.substring(0, frase.length() - (" " + SUR).length()).trim();
                            System.out.println("Usted habla Javalandia");
                            System.out.println("El traductor dice: " + mensaje);
                        } else {
                            System.out.println("No es idioma de Javalandia");
                        }
                        break;

                default:
                    System.out.println("Opción no válida. Solo se permiten 0, 1 y 2.");
                    break;
                }
            } else {
                System.out.println("Opción no válida. Solo se permiten 0, 1 y 2.");
            }

            System.out.println();
        } while (!salir);

        datos.close();
    }
}