package Tarea Individual;

public class Persona {
    //Atributos
    private String nombre;
    private int vida;
    private int ataque;
    private int defensa;
    private String[] tipo={"Caballero", "Mago", "Orco"};

    //Constructores

    public Persona(){}

    public Persona(String nombre, int vida, int ataque, int defensa, String[] tipo){
        this.nombre=nombre;
        this.vida=vida;
        this.ataque=ataque;
        this.defensa=defensa;
        this.tipo=tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public String[] getTipo() {
        return tipo;
    }

    public void setTipo(String[] tipo) {
        this.tipo = tipo;
    }

    public void imprimirPersonaje(){
        System.out.println("Nombre: ");
        System.out.println("Vida: ");
        System.out.println("Ataque: ");
        System.out.println("Defensa: ");
        System.out.println("Tipo: ");
    }
    
    public void atacar(Persona receptor){
        receptor.setVida(receptor.getVida-(this.ataque-receptor.getDefensa()));
    }

    public boolean estaVivo(){
        boolean estado;
        if(this.vida>0){
          estado=true;
        }
        else{
            estado=false;
        }
        return estado;
    }

    
    
}
