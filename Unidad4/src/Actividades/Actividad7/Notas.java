package Actividades.Actividad7;

import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String[] nombres=new String[sc.nextInt()]; sc.nextLine();
        int[][] notas=new int[nombres.length][3];
        int[] sumas=new int[nombres.length];
        int numero=0;

        for(int i=0;i<notas.length;i++){
            System.out.print("Nombre: ");
            nombres[i]=sc.nextLine();
            for(int j=0;j<notas[i].length;j++){
                System.out.print("Nota: ");
                notas[i][j]=sc.nextInt(); sc.nextLine();
                sumas[i]=notas[i][j]+sumas[i];
            }
            System.out.println();
        }

        int accion;
        do{
            System.out.println("1-Mostar tabla     2-Media a alumno");
            System.out.println("3-Alumnos con mejor nota que su segunda     4-Nota max y minima a alumno");
            System.out.println("5-Clasificaciones      -1 -Acabar");
            accion=sc.nextInt(); sc.nextLine();
            switch(accion){
                case 1: System.out.println("Nombre   Nota 1   Nota 2   Nota 3");
                for(int i=0; i<nombres.length;i++){
                    System.out.println(nombres[i]+"   "+notas[i][0]+"       "+notas[i][1]+"       "+notas[i][2]);
                } break;
                case 2: System.out.print("Diga el nombre del alumno: ");
                String nombre=sc.nextLine();
                for(int i=0;i<nombres.length;i++){
                    if(nombre==nombres[i]){
                        numero=i;
                    } 
                }
                System.out.println("La media es: "+sumas[numero]/3.0); break;
                case 3: 
            }
        }while(accion!=-1);
        
    }
}
