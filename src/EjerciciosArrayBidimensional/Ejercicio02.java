package EjerciciosArrayBidimensional;

import java.util.Scanner;
/**
 * -Pide 20 num enteros
 * -array de 4x5
 * -Sumas parciales de filas y columnas 
 * -Suma total en la esquina inferior de la tabla
 * Ejercicio02
 * @author
 */
public class Ejercicio02 {
    public static void main(String[] args) {
        //Scanner
        Scanner datos= new Scanner(System.in);

        //array y variables
        int [][] num= new int[4][5];
        int filas;
        int columnas;
        int[] sumaColumnas=new int[5]; //contenedor tipo array de solo las columnas
        int total=0;

        //petición de datos
        System.out.print("\nDime 20 números por casilla: \n");
        for(filas=0;filas<num.length;filas++){
            for(columnas=0;columnas<num[filas].length;columnas++){
                System.out.print("Casilla ["+ filas + "][" +columnas+"]: ");
                num[filas][columnas]=datos.nextInt();
            }    
            System.out.println();
        }

        //Tabla de las sumas
        
        System.out.println("\n----- TABLÓN DE LAS SUMAS ----");
        for(filas =0; filas<num.length;filas++){
            int sumaFila=0;//contador
            
            for(columnas= 0;columnas <num[filas].length;columnas++){
                System.out.printf("%10d ",num[filas][columnas]);
                sumaFila+=num[filas][columnas];//esto suma lo de las filas
                sumaColumnas[columnas]+=num[filas][columnas]; //este suma lo de las columnas               
            }
            System.out.printf("|Suma: %10d ",sumaFila);
            System.out.println( );
        }

        for(int i=0;i<sumaColumnas.length;i++){
            System.out.printf("%10d ",sumaColumnas[i]);
            total += sumaColumnas[i];
        }
        System.out.printf("|Total: %10d",total);
        System.out.println();
        
    }

}
