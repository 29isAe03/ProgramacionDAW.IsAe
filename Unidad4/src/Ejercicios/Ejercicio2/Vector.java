package Ejercicios.Ejercicio2;

import java.util.Scanner;

public class Vector {
    //Funcion de ordenacion, este caso use la ordenacion burbuja
    public static int[] ordenacionBurbuja(int vec[]){
                final int N=vec.length;
                for(int i=N-1;i>0;i--){
                        for(int j=0;j<i;j++){
                                if(vec[j]>vec[j+1]){
                                        int temp=vec[j];
                                        vec[j]=vec[j+1];
                                        vec[j+1]=temp;
                                }
                        }
                        
                }
                return vec;
        }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //Pido el numero de numeros que tendra el vector
        System.out.print("Diga el numero de enteros: ");
        int numero=sc.nextInt(); sc.nextLine();
        //Creo el vector con el numero de numeros antes dicho
        int[] array=new int[numero];
        System.out.println("Diga los numeros del vector");
        //Pide los numeros que tendra dentro el vector
        for(int i=0;i<array.length;i++){
           array[i]=sc.nextInt(); sc.nextLine();
        }
        //Imprime el vector base, el escrito por teclado
        System.out.print("Vector normal: ");
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+", ");
        }
        System.out.println();
        //Escribe el vector ordenado implementando la funcion anterior
        System.out.print("Vector ordenado: ");
        for(int i=0;i<array.length;i++){
            System.out.print(ordenacionBurbuja(array)[i]+", ");
        }
    }
}
