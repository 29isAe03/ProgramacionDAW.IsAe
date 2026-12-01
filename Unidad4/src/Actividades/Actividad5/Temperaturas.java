package Actividades.Actividad5;

import java.util.Scanner;

public class Temperaturas {
    public static void main(String[] args) {
        Scanner teclado=new Scanner(System.in);
        String[] localidades={"Almeria","Huercal-Overa","Murcia","Lorca"};
        String[] dias={"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};
        int[][] temperaturas={
            {0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0}
        };
        int suma=0;

        int accion;
        do{
            System.out.println("1-Ingresar Temperaturas    2-Mostrar temperaturas");
            System.out.println("3-Media xLocalidad          4-Media xDia");
            System.out.println("5-Temperatura maxmima y minima     6-Localidad con temperatura mas alta");
            System.out.println("7-Dia con temperatura mas alta       -1-Cerrar");
            accion=teclado.nextInt(); teclado.nextLine();
            int max=0;
            int min=10;
            int localidad=0;
            int dia=0;

            switch(accion){
                case 1: for(int i=0;i<temperaturas.length;i++){
                    System.out.println("Temperaturas de "+localidades[i]);
                    for(int j=0;j<temperaturas[i].length;j++){
                        System.out.print("Dia "+dias[j]+": ");
                        temperaturas[i][j]=teclado.nextInt(); teclado.nextLine();
                        if(temperaturas[i][j]>max){
                            max=temperaturas[i][j];
                            localidad=i;
                            dia=j;
                        }
                        if(temperaturas[i][j]<min){
                            min=temperaturas[i][j];
                        }
                    }
                    
                } break;
                case 2: for(int i=0;i<temperaturas.length;i++){
                    System.out.println(localidades[i]);
                    for(int j=0;j<temperaturas[i].length;j++){
                        System.out.println(" "+dias[j]+": "+temperaturas[i][j]+" ");
                    }
                    System.out.println();
                } break;
                case 3: for(int i=0;i<temperaturas.length;i++){
                    System.out.println(localidades[i]);
                    suma=0;
                    for(int j=0;j<temperaturas[i].length;j++){
                        suma=suma+temperaturas[i][j];
                    }
                    System.out.println(suma/7);
                } break;
                case 4: for(int j=0;j<temperaturas[0].length;j++){
                    System.out.println(dias[j]);
                    suma=0;
                    for(int i=0;i<temperaturas.length;i++){
                        suma=suma+temperaturas[i][j];
                        
                    }
                    System.out.println(suma/4);
                } break;
                case 5: System.out.println("Maxima: "+max);
                System.out.println("Minima: "+min);
                break;
                case 6: System.out.println("Localidad con la temperatura mas alta: "+localidades[localidad]);
                break;
                case 7: System.out.println("Dia con la temperatura mas alta: "+dias[dia]);
                break;
            }
        } while(accion!=-1);
    }
}
