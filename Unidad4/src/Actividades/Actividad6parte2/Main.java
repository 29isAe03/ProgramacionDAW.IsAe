package Actividades.Actividad6parte2;

import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Creo el objeto
        Persona[] personas=new Persona[10];
        try{
            //les doy el fichero de donde sacar la informacion
            Scanner leer = new Scanner(new File("./Unidad4/src/Actividades/Actividad6parte2/Personas.csv"));
            String linea;
            //Que lea todas las lineas
            int i=0;
            while(leer.hasNextLine()){
                linea=leer.nextLine();
                Scanner sc = new Scanner(linea);//Procesar la línea leída
                //Pongo el lmititador de 
                sc.useDelimiter("[;\\s]+");
                personas[i] = new Persona();
                //Asocio un atributo de la clase
                personas[i].setNombre(sc.next());
                personas[i].setEdad(sc.nextInt());
                personas[i].setTelefono(sc.nextInt());
                personas[i].setPoblacion(sc.next());

                personas[i].imprimirPersona();
                System.out.println("---------");
                i++;
        
            }
            leer.close();
            //Que imprima los datos
            
        }catch(Exception e){
             System.out.println(e.getMessage());
 
        }
    }
}
