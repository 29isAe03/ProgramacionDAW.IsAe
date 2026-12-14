package Ejercicio2;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Juego {
    public static void main(String[] args) {
        
      
       Scanner sc=new Scanner(System.in);
       //Creo los hechizos con sus respectivos daños
       Hechizo impactrueno=new Hechizo("Impactrueno", 30, 10);
       Hechizo rayoBurbuja=new Hechizo("Rayo Burbuja", 25, 15);
       //Creo los magos, uno desde 0 con los parametros y otro copia del primero
       Mago mago1=new Mago(sc.nextLine(), 100, impactrueno);
       Mago mago2=new Mago(mago1);
       //Cambio los atributos del segundo mago
       mago2.setNombre("Squirtle");
       mago2.setHechizo(rayoBurbuja);
        
       //Empieza el combate, empieza diciendo los magos que se enfrentan
       System.out.println("Empieza el combate");
       System.out.println(mago1.getNombre()+" VS "+mago2.getNombre());
       int contador=1; //Contador para medir turnos
       do{
        int Turno=(int)(Math.random()*(2-1+1)+1); //Creo un numero aleatorio entre 1 y 2 para ver quien empieza
        mago1.getHechizo().setPotencia((int)(Math.random()*(30-10+1)+10)); //Vuelvo a hacer el daño aleatorio
        mago2.getHechizo().setPotencia((int)(Math.random()*(25-15+1)+15));
        System.out.println("Turno "+contador);
        if(Turno==1){
            //Si el turno es 1, empieza el mago 1
            System.out.println(mago1.getNombre()+" ataca con "+mago1.getHechizo().getNombre()+"! Haciendo "+mago1.getHechizo().getPotencia()+" DMG");
            
            mago2.recibirDanio(mago1.getHechizo().getPotencia());

            int represalia=(int)(Math.random()*(5-1+1)+1); //Si sale un numero mayor que 4, el mago contrincante hara una represalia atacando en el mismo turno

            switch(represalia){
                case 1:
                case 2:
                case 3: break;
                case 4:
                case 5: System.out.println(mago2.getNombre()+" ha usado represalia! Haciendo "+mago2.getHechizo().getPotencia()+" DMG");
                mago1.recibirDanio(mago2.getHechizo().getPotencia());
            }

        }
        if(Turno==2){
            //Lo mismo pero ahora ataca el mago 2
           System.out.println(mago2.getNombre()+" ataca con "+mago2.getHechizo().getNombre()+"! Haciendo "+mago2.getHechizo().getPotencia()+" DMG");
            
            mago1.recibirDanio(mago2.getHechizo().getPotencia());

            int represalia=(int)(Math.random()*(5-1+1)+1);

            switch(represalia){
                case 1:
                case 2:
                case 3: break;
                case 4:
                case 5: System.out.println(mago1.getNombre()+" ha usado represalia! Haciendo "+mago1.getHechizo().getPotencia()+" DMG");
                mago2.recibirDanio(mago1.getHechizo().getPotencia());
            }
            

        }
            //Que imprima las vidas que tiene cada mago antes de pasar de turno
            System.out.println(mago1.getNombre()+": "+mago1.getVida()+" HP");
            System.out.println(mago2.getNombre()+": "+mago2.getVida()+" HP");
            contador++;
            
            try{
            //Hago que sepa donde esta el fichero el y pongo el append para que se guarde y no se sobreponga
            FileWriter fileWriter = new FileWriter("./src/Ejercicio2/vida.txt", true); //Pongo el Append para que se pueda actualizar con cada partida
            PrintWriter printWriter = new PrintWriter(fileWriter);
            //Hago que simplemente escriba la HP de cada mago
           
            printWriter.println(mago1.getNombre()+": "+mago1.getVida()+" HP         "+mago2.getNombre()+": "+mago2.getVida()+" HP");
            
            printWriter.close();
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
       }while(mago1.getVida()>0 && mago2.getVida()>0); //Cuando alguno de los dos llegue a 0 se acaba el combate

       
    
    }
}
