package Actividades.Actividad9;

import java.util.Scanner;

public class Insertar {
    public static void main(String[] args) {
        
    
    Scanner sc=new Scanner(System.in);

    int[] vector={1,2,3};
     
    System.out.println("Diga la posicion: ");
    int posicion=sc.nextInt(); sc.nextLine();

    System.out.println("Diga el numero:");
    int numero=sc.nextInt();
    
    int[] vector2=new int[vector.length+1];
    int j=0;
    for(int i=0;i<vector2.length;i++){
        if(i!=posicion){
            vector2[i]=vector[j];
            j++;
            
        }
        else{
            vector2[i]=numero;
            
        }
    }

    for(int i=0;i<vector2.length;i++){
        System.out.print(vector2[i]+", ");
    }
    

}

}
