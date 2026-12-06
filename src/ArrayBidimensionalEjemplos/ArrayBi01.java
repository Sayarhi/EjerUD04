package ArrayBidimensionalEjemplos;

public class ArrayBi01 {
    public static void main(String[] args)throws InterruptedException {
        //El "throws InterruptedException" sirepara colocar el sleep y hacer que se imprima poco a poco

        //array de 3f y 2c
        int [][] num = new int[3][2];
        int fila;
        int columna; 

        num[0][0]=20;
        num[1][0]=67;
        num[1][1]=33;
        num[2][1]=7;

        //bucle for 
        for(fila=0; fila <3;fila++){
            System.out.print("Fila: "+fila);

            for(columna=0;columna<2;columna++){
                System.out.printf("%10d ",num[fila][columna]);
                Thread.sleep(1000); //retardo de un segundo
            }
            System.out.println();
        }
    }
}
