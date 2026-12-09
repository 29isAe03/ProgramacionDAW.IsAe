package Actividades.Actividad6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Inserte numero de personas: ");
        int limite=sc.nextInt(); sc.nextLine();
        String[] personas=new String[limite]; 

        System.out.println("Diga los nombres: ");
        for(int i=0; i<personas.length;i++){
            personas[i]=sc.nextLine();
        }

        System.out.println(personas[0]);
        System.out.println(personas[limite-1]);
        for(int i=0;i<personas.length;i++){
            System.out.print(personas[i]+", ");
        }
    }
}
