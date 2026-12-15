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
                        //reiniciamos variables y arrays de la matriz
                    matriz = new int[TAM][TAM];
                    sumaFilas = new int[TAM];
                    sumaCols = new int[TAM];
                    diag1 = 0;
                    diag2 = 0;
                    sumaTotal = 0;
                    esMagica = true;

                    //pedimos los elementos de la matriz 3x3 con String y contains
                    for (int f = 0; f < matriz.length; f++) {
                        for (int c = 0; c < matriz[f].length; c++) {
                            numeroValido = false;
                            while (!numeroValido) {
                                System.out.print("Elemento [" + f + "] [" + c + "]: ");
                                entradaNum = datos.nextLine().trim();

                                /**
                                 * este if comprueba que si se añade un número negativo o positivo no de error ya que los controlamos con el 
                                 * charAt
                                 */
                                if (entradaNum.length() > 0) {
                                    inicio = 0;
                                    if (entradaNum.charAt(0) == '-' || entradaNum.charAt(0) == '+') {
                                        if (entradaNum.length() > 1) {
                                            inicio = 1;
                                            numeroValido = true;
                                        } else {
                                            numeroValido = false;
                                        }
                                    } else {
                                        numeroValido = true;
                                    }

                                    for (int i = inicio; i < entradaNum.length() && numeroValido; i++) {
                                        //.valueOf lo necesitamos para convertir el número de tipo CharAt a un String 
                                        //Dentro del if(!Digitos.contains(caracter actural)) comprueba si está metido dentro de las opciones de DIGITOS
                                        String caracterActual = String.valueOf(entradaNum.charAt(i));
                                        if (!DIGITOS.contains(caracterActual)) {
                                            numeroValido = false;
                                        }
                                    }
                                } else {
                                    numeroValido = false;
                                }

                                if (numeroValido) {
                                    matriz[f][c] = Integer.parseInt(entradaNum);
                                } else {
                                    System.out.println("Error: introduce un número entero.");
                                }
                            }
                        }
                    }

                    //calculamos sumas de filas, columnas y diagonales
                    for (int f = 0; f < matriz.length; f++) {
                        for (int c = 0; c < matriz[f].length; c++) {
                            sumaFilas[f] += matriz[f][c];
                            sumaCols[c] += matriz[f][c];
                        }
                        diag1 += matriz[f][f];
                        diag2 += matriz[f][matriz.length - 1 - f];
                    }

                    //recorrido for-each para sumar todos los elementos
                    for (int[] filaActual : matriz) {
                        for (int valor : filaActual) {
                            sumaTotal += valor;
                        }
                    }

                    //conversion explicita de tipo
                    sumaDouble = sumaTotal;
                    totalEntero = (int) sumaDouble;

                    //pintamos la matriz y los sumatorios
                    System.out.println();
                    for (int f = 0; f < matriz.length; f++) {
                        for (int c = 0; c < matriz[f].length; c++) {
                            System.out.print(matriz[f][c] + "\t");
                        }
                        System.out.println("| " + sumaFilas[f]);
                    }
                    System.out.println("------------------------");
                    for (int c = 0; c < TAM; c++) {
                        System.out.print(sumaCols[c] + "\t");
                    }
                    System.out.println("| D1:" + diag1 + " D2:" + diag2 + " (Total:" + totalEntero + ")");

                    //comprobamos si es matriz magica
                    if (diag1 != diag2) {
                        esMagica = false;
                    }
                    for (int sf : sumaFilas) {
                        if (sf != diag1) {
                            esMagica = false;
                        }
                    }
                    for (int sc : sumaCols) {
                        if (sc != diag1) {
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
                        // traductor javalandia
                        System.out.println("Bienvenido a JAVALANDIA: Javalin, javalon ------- javalen, len, len");
                        System.out.print("Escriba una frase: ");
                        frase = datos.nextLine();

                        // Si empieza por la coletilla del norte seguida de espacio
                        if (frase.startsWith(NORTE + " ")) {
                            // Quitamos la coletilla del norte y limpiamos espacios sobrantes
                            mensaje = frase.substring(NORTE.length()).trim();
                            System.out.println("Usted habla Javalandia");
                            System.out.println("El traductor dice: " + mensaje);

                        // Si termina por espacio y la coletilla del sur
                        } else if (frase.endsWith(" " + SUR)) {
                            // Cortamos hasta donde empieza la coletilla del sur y limpiamos espacios sobrantes
                            mensaje = frase.substring(0, frase.length() - SUR.length()).trim();
                            System.out.println("Usted habla Javalandia");
                            System.out.println("El traductor dice: " + mensaje);

                        // Si no cumple ninguno de los dos casos
                        } else {
                            System.out.println("No es idioma de Javalandia");
                        }
                        break;
                }
            } else {
                System.out.println("Opción no válida. Solo se permiten 0, 1 y 2.");
            }

            System.out.println();
        } while (!salir || !entradaOpcion.matches("[0-2]"));

        datos.close();
    }
}