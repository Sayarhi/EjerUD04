package EjerciciosArrayDimensional;

import java.util.Scanner;

/**
 * - Pide 10 números por teclado y estos los alamacenas en un array
 * - Pedirá dos posiciones llamadas inicial y final
 * - inicial < final y ambos números están entre 0-9
 * - el número de la posición inicial  pasa a la posición final rotando el resto de números 
 * Ejercicio12
 * @author Andrea
 */
public class Ejercicio12 {
    public static void main(String[] args) {
        //Creo el Scanner
        Scanner sc = new Scanner(System.in);

        //Arrays y variables
        int []num=new int[10];
        int []resultado=new int[10];
        
        int posicion=0;
        int fin=0;
        int inicial=0;
        int n=0;
        boolean validacion=false;

        //Pedimos los datos
        System.out.println("Dime 10 números: ");
        for(int i = 0 ; i<num.length;i++){
            System.out.print("Posición "+i+" : ");
            num[i]= sc.nextInt();
        }

        System.out.print("Indice: ");
        for (int i =0; i<num.length;i++) {
            System.out.printf("%4d", i);
        }

        //for-each para mostrar el valor del array 
        System.out.print("\nValor: ");
        for (int muestra : num) {
            System.out.printf("%4d", muestra);
        }

        //bucle do-while para la petición de datos que no salga del rango
        do {
            
            System.out.println("Dime el valor inicial que vamos a cambiar de posición: ");
            inicial=sc.nextInt();
                       
            System.out.println("Dime el del final: ");
            fin=sc.nextInt();
            

            if (inicial <=9 && inicial >= 0 && fin >=0 && fin <=9) {
               posicion = inicial;
               n = fin;
               validacion = true; //importante para salir de bucle
            }else{
                System.out.println("Tiene que ser entre los valores 0-9");
            }

        } while (!validacion);
      

        //mirar cambios

        
    }
}
