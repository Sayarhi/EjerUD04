package EjerciciosArrayBidimensional;

public class Ejercicio01 {
    public static void main(String[] args) {
        //Variables y arrays
        int [][] tabla = new int [3][6]; //primero fila(3), luego columna(6)
        int fila;
        int columna;

       tabla[0][0]=0;
       tabla[1][0]=75;
       tabla[0][1]=30;
       tabla[0][2]=2;
       tabla[2][2]=-2;
       tabla[2][3]=9;
       tabla[1][4]=0;
       tabla[0][5]=5;
       tabla[2][5]=11;

       for(fila =0; fila<tabla.length;fila++){
            System.out.print("Fila "+ fila +" :");

            //ponermos  tabla[fila].length --> te da el número de columnas de esas filas(6 columnas)
            for(columna= 0;columna <tabla[fila].length;columna++){ 
                System.out.printf("%10d ",tabla[fila][columna]);
            }
            System.out.println();
       }
    }
}
