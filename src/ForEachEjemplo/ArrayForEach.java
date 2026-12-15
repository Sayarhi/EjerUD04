package ForEachEjemplo;

import java.util.Scanner;

public class ArrayForEach {
    public static void main(String[] args) {
        Scanner datos= new Scanner (System.in);

        double[] nota = new double[4];
        double suma=0; //contador

        System.out.println("Para calcular la nota media necesito saber la nota de cada uno de tus exámenes.");

            for(int i =0;i<4;i++){
            System.out.print("Nota del examen "+(i+1)+" : ");
            nota[i]=datos.nextDouble();
        }
        System.out.println("Tus notas son: ");
        for (double n : nota) {
            int conversion=(int)(n);
            System.out.print(conversion+" ");
            suma += conversion;
        }
        System.out.println("\nLa media es "+suma/4);
    }
}
