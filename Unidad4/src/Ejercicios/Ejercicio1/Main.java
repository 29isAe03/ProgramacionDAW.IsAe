package Ejercicios.Ejercicio1;

public class Main {
    public static int[] push(int[] vector, int numero){
        final int maximo=vector.length+1;
        int[] copia=new int[maximo];
        for(int i=0;i<copia.length;i++){
            if(i<vector.length){
                copia[i]=vector[i];
            }
            else{
                copia[i]=numero;
            }
        }
        return copia;
    }

    public static int[] pop(int[] vector){
        final int minimo=vector.length-1;
        int[] copia=new int[minimo];
        for(int i=0;i<copia.length;i++){
            if(i<vector.length){
                copia[i]=vector[i];
            }
        }
        return copia;
    }
    public static void main(String[] args) {
        int[] vector={7,7,7};
        int[] copia=push(vector, 7);
        int[] copiaEliminada=pop(vector);
        System.out.print("Vector base: ");   
        for(int i=0; i<vector.length;i++){
            System.out.print(vector[i]+", ");
        }
        System.out.println();
        System.out.print("Vector añadido: ");
        for(int i=0; i<copia.length; i++){
            System.out.print(copia[i]+", ");
        }
        System.out.println();
        System.out.print("Vector eliminado: ");
        for(int i=0; i<copiaEliminada.length; i++){
            System.out.print(copiaEliminada[i]+", ");
        }
        System.out.println();
        
    }
    
}
