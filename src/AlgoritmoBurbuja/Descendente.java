package AlgoritmoBurbuja;
/**
 * Ordenación de mayor a menor
 * Descendente
 */
public class Descendente {
    public static void main(String[] args) {
        //variables
        int[]num= new int[6];
        int temp;
        boolean flag=true;

        num[0]=50;
        num[1]=26;
        num[2]=7;
        num[3]=9;
        num[4]=15;
        num[5]=27;

        System.out.println("Array original: ");
        for (int n : num) {
            System.out.println(n+" ");
        }

        while (flag) {
            flag=false;
            for(int i =0;i<num.length-1;i++){
                if (num[i]<num[i+1]) {//cambiamos aquí el símbolo si fuera de menos a más
                    temp = num[i];
                    num[i]=num[i+1];
                    num[i+1]=temp;
                    flag=true;
                }
            }
        }

        System.out.println("\nArray ordenado: ");
        for (int numero : num) {
            System.out.println(numero+" ");
        }
    }
}
