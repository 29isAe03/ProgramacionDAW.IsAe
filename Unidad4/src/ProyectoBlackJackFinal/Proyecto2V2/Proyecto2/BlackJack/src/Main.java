import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //CREAMOS LA PARTIDA
        Partida p1 = new Partida();

        String nombre;

        Scanner sc = new Scanner(System.in);

        System.out.println("¡BIENVENIDO AL JUEGO DE BLACKJACK!");

        System.out.println();

        System.out.println("¿Cual es su nombre?");

        nombre=sc.nextLine();

        System.out.println("=========================");

        //CREAMOS LOS JUGADORES
        Jugador j1 = new Jugador(nombre, 100);
        Jugador j2 = new Jugador("Cuprier", 100);

        System.out.println("Usted "+j1.getNombre()+" jugará contra nuestro Cuprier");

        System.out.println();

        System.out.println("==========");
        System.out.println("COMENZAMOS...");
        System.out.println("==========");

        System.out.println();
        
        //METODO DEL JUEGO
        p1.juego(j1, j2, p1);

        


    }
}
