package Actividades.Actividad8;

import java.util.Scanner;

public class Borrar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] vector={2,3,5,7,8,2};
        System.out.println("Diga numero que borrar: ");
        int numero=sc.nextInt();
        int contador=0;
        for(int i=0;i<vector.length;i++){
            if(vector[i]==numero){
                contador++;
            }
        }
        int[] vector2=new int[vector.length-contador];
        int j=0;
        for(int i=0; i<vector.length;i++){
           if(vector[i]!=numero){
            vector2[j]=vector[i];
            j++;
           
        }
        }

        for(int i=0;i<vector2.length;i++){
            System.out.print(vector2[i]+", ");
        }
        System.out.println();
    }
}
