package Ejercicio2;

public class Mago {
    //Aributos
    private String nombre;
    private int vida;
    private Hechizo hechizo;

    //Constructores

    public Mago(){
        vida=100;
    }

    public Mago(String nombre, int vida, Hechizo hechizo){
        this.nombre=nombre;
        this.vida=vida;
        this.hechizo=hechizo;
    } 

    public Mago(Mago copia){
        this.nombre=copia.nombre;
        this.vida=copia.vida;
        this.hechizo=copia.hechizo;
    }

    //Metodos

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

    public Hechizo getHechizo() {
        return hechizo;
    }

    public void setHechizo(Hechizo hechizo) {
        this.hechizo = hechizo;
    }

    //Metodo que imprime

    public void imprimirMago(){
        System.out.println("Nombre: "+getNombre());
        System.out.println("Vida: "+getVida());
        System.out.println("Hechizo: "+getHechizo());
    }

    //Metodo de recibir daño

    public void recibirDanio(int danio){
        setVida(getVida()-danio);
    }

    
}
