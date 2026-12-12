package EjerciciosArrayBidimensional;
/**
 * Reetimos el ejercicio pero haciendo que el resultado salga con un pequeño tiempo de retraso
 * Ejercicio04
 */
public class Ejercicio04 {
    public static void main(String[] args)throws InterruptedException {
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
                num[filas][columnas]=(int)(Math.random()*999)+100;
            }    
            System.out.println();
        }

        //Tabla de las sumas
        System.out.printf("%52s%n", "----- TABLÓN DE LAS SUMAS -----");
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

        System.out.println("    ------------------------------------------------------------------");
        for(int i=0;i<sumaColumnas.length;i++){
            Thread.sleep(1000);
            System.out.printf("%10d ",sumaColumnas[i]);
            total += sumaColumnas[i];
        }
        Thread.sleep(1000);
        System.out.printf("|Total: %10d",total);
        System.out.println();
    }
}
