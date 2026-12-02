package Ejercicio3;

import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
    
    try{
           //Creo el objeto para que detecte la entrada por teclado para poner los ficheros que queremos copair
           Scanner teclado= new Scanner(System.in);

           //Pide el primer fichero 
           System.out.println("Inserte ruta del primer fichero: ");
           File ficheroPrimero=new File(teclado.nextLine());
           Scanner fichero1=new Scanner(ficheroPrimero);
           //Pide el segundo fichero
           System.out.println("Inserte ruta del segundo fichero: ");
           File ficheroSegundo=new File(teclado.nextLine());
           Scanner fichero2=new Scanner(ficheroSegundo);
           //Pide el nombre del fichero de salida
           System.out.println("Diga nombre de fichero de salida: ");
           PrintWriter ficheroSalidaEscribir=new PrintWriter("./src/Ejercicio3/"+teclado.nextLine());

           //Lee y copia lo que pone en los otros ficheros
           while(fichero1.hasNextLine()){
               String linea=fichero1.nextLine();
               ficheroSalidaEscribir.println(linea);
           }
           while(fichero2.hasNextLine()){
               String linea=fichero2.nextLine();
               ficheroSalidaEscribir.println(linea);
           }
           teclado.close();
           fichero1.close();
           fichero2.close();
           ficheroSalidaEscribir.close();

        } catch(Exception e){
            System.out.println(e.getMessage());
        }

 }
}
