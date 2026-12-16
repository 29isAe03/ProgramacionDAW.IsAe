import java.util.Scanner;

public class Batalla {
    //Atributos
    private Persona[] Heroes=new Persona[5];
    private Persona[] Enemigos=new Persona[5];
    private String[] tipo={"Caballero", "Mago", "Orco"};

    //Constructores
    
    public Batalla(){}

    public Batalla(Persona[] Heroes, Persona[] Enemigos){
        this.Heroes=Heroes;
        this.Enemigos=Enemigos;
    }

    //Metodos

    public void crearListaPersonaje(Persona[] Personajes){
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<Personajes.length;i++){
           System.out.print("Nombre: ");
           Personajes[i].setNombre(sc.nextLine()); sc.nextLine();
           System.out.println();
           System.out.print("Vida: ");
           Personajes[i].setVida(sc.nextInt()); sc.nextLine();
           System.out.println();
           System.out.print("Ataque: ");
           Personajes[i].setAtaque(sc.nextInt()); sc.nextLine();
           System.out.println();
           System.out.print("Defensa: ");
           Personajes[i].setDefensa(sc.nextInt()); sc.nextLine();
           System.out.println();
           
            
        }
    }
    public void imprimirPersonaje(Persona Personaje){
            System.out.println("Nombre: "+Personaje.getNombre());
            System.out.println("Vida: "+Personaje.getVida());
            System.out.println("Ataque: "+Personaje.getAtaque());
            System.out.println("Defensa: "+Personaje.getDefensa());
            System.out.println("Tipo: "+Personaje.getTipo());
            System.out.println("=============");
        
    }

    public void iniciaBatalla(Persona[] Heroes, Persona[] Enemigos){
        int personajeHeroe=(int)(Math.random()*3);
        int personajeEnemigo=(int)(Math.random()*3);

        System.out.println(Heroes[personajeHeroe]+" vs "+Enemigos[personajeEnemigo]);
        imprimirPersonaje(Heroes[personajeHeroe]);
        imprimirPersonaje(Enemigos[personajeEnemigo]);
        do{
           int turno=(int)(Math.random()*2);
           if(turno==1){
            Heroes[personajeHeroe].atacar(Enemigos[personajeEnemigo]);
           }
           else if(turno==2){
            Enemigos[personajeEnemigo].atacar(Heroes[personajeHeroe]);
           }
        }while(Heroes[personajeHeroe].estaVivo() && Enemigos[personajeEnemigo].estaVivo());
        
    }


}
