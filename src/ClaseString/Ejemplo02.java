package ClaseString;

import java.util.Scanner;

public class Ejemplo02 {
    public static void main(String[] args) {
        //Scanner
        Scanner datos = new Scanner(System.in);

        //Variables y arrays
        String[]nombres={"Ana","Antonio","Bea","Carlos","Andres","Elena"};
        String filtro;

        //Petición de datos
        System.out.print("Introduce el texto inicial (filtro): ");
        filtro=datos.nextLine();

        System.out.println("Nombre que empiezan por ' "+filtro+" ':");
        for (String nombre : nombres) {
            if(nombre.toLowerCase().startsWith(filtro.toLowerCase())){
                System.out.println("- "+nombre);
            }
        }
        datos.close();
    }
}
