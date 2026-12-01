package EjerciciosArrayDimensional;

import java.util.Scanner;

/**
 * - Realiza un programa que pida 10 números por teclado y que los alamacene en un array
 * - Se mostrará el cpntenido de ese array junto al índice de 0-9
 * - Los primos pasarán a las primeras posiciones
 * Ejercicio11
 * @author Andrea
 */
public class Ejercicio11 {
    public static void main(String[] args) {
        //Creación del Scanner
        Scanner sc = new Scanner(System.in);

        //Arrays y variables
        int []indice= new int[10];
        int []contenedorPrimo = new int[10]; //contenedor de 9 casillas
        int []contenedorNormal= new int[10]; //contenedor de 9 casillas
        int []resultado=new int[10];

        int primos=0; //inicializados a 0
        int normal=0;//inicializados a 0
        int posicion=0;
        int n;
        


        System.out.println("\nDime 10 números : ");
        for(int i =0; i<indice.length;i++){
            System.out.print("Posición "+i+" : ");
            indice[i]=sc.nextInt();
        }

        //for-each
        System.out.println("-------------------");
        for (int muestra : indice) {
            System.out.printf("%4d", muestra);
        }
        System.out.println("\n-----------------");


        //separar los primos de los no primos
        for(int i = 0;i<indice.length;i++){
            boolean esPrimo=true; //empezamos que sea verdad  y salta a los contenedores
            n=indice[i];
            
            if (n<=1) {
                esPrimo=false;
            } else {
                //tenemos que crear este bucle obligatorio para la división de el número/2 si da 0 no es primo
                for(int divisor = 2;divisor <n;divisor ++){
                    if(n%divisor==0){
                        esPrimo= false;
                        break;
                    }
                }
            }

            //esto rellena el contenedor
            if(esPrimo){
                contenedorPrimo[primos]=n;
                primos++;
            }else{
                contenedorNormal[normal]=n;
                normal++;
            }           
        }

        //Mostramos los primos y luego el resto para que ocupe las primeras casillas y lo guardamos ordenado en el array de resultado
        for(int i =0;i<primos;i++){
            resultado[posicion]=contenedorPrimo[i];
            posicion++;
        }
        for(int i =0; i<normal;i++){
            resultado[posicion]=contenedorNormal[i];
            posicion++;
        }

        //Mostrar array final (índice y valor)
        System.out.println("\nArray final:");
        System.out.print("Índice: ");
        for (int i = 0; i < resultado.length; i++) {
            System.out.printf("%4d", i);
        }
        System.out.println();

        System.out.print("Valor : ");
        for (int i = 0; i < resultado.length; i++) {
            System.out.printf("%4d", resultado[i]);
        }
        System.out.println();
        
        sc.close();
    }
}
