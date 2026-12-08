package EjerciciosArrayDimensional;

import java.util.Scanner;

/**
 * -Escribe un programa que rellene un array de 100 elementos 
 * -Números aleatorios que deben aparecer son entre 0-500
 * -Pregunta al usuario si quiere desacar el máx o mini número
 * -Se debe mostrar el array con el resultado de la elección
 * Ejercicio13
 */
public class Ejercicio13 {
    public static void main(String[] args) {
        //Creación del Scanner
        Scanner datos= new Scanner(System.in);

        //Arrays y variables
        int [] num = new int[100];
        String opciones;
        boolean validacion=false;
        

        //Muestra del array con los números aleatorios
        for(int i=0;i<num.length;i++){
            num[i] = (int)(Math.random()*501);
            System.out.print(num[i]+" ");
        }

        //Búsqueda del máx y mini
        int max=num[0];
        int mini=num[0];
        for(int i =1;i<num.length;i++){
            if(num[i]>max){
                max = num[i];
            }
            if(num[i]<mini){
                mini=num[i];
            }
        }

        //Petición de opciones y validación
        do {
            System.out.println("¿Qué quieres destacar? (1-máximo o 2-mínimo)");
            opciones=datos.nextLine();
            if (opciones.equals("1")||opciones.equals("2")) {
                validacion=true;
            } else {
                System.out.println("Lo sentimos, tiene que ser las opciones 1 o 2 ");
            }
        } while (!validacion);

        //Mostramos el array que corresponde según la opción elegida
        switch (opciones) {
            case "1":
                for(int i =0;i<num.length;i++){
                    if(num[i]==max){
                        System.out.print("**"+num[i]+"**");
                    }else{
                        System.out.print(num[i]+" ");
                    }
                }
                break;
            case "2":
                for(int i =0;i<num.length;i++){
                    if(num[i]==mini){
                        System.out.print("**"+num[i]+"**");
                    }else{
                        System.out.print(num[i]+" ");
                    }
                }
                break;
            default:
            System.out.println("Opción no válida");
        }
        System.out.println();

        datos.close();
        
    }
}
