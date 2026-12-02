package Ejercicio2;

public class Hechizo {
    //Atributos
    private String nombre;
    private int potencia;

    //Constructores



    public Hechizo(String nombre, int danioMax, int danioMin){ //Solo creo el de parametros que pida daño maximo, minimo y nombre
        this.nombre=nombre;
        this.potencia=(int)(Math.random()*(danioMax-danioMin+1)+danioMin); //Pongo que la potencia varie entre el daño maximo y minimo
    }

 

    //Metodos

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    //Metodo que imprime el hechizo

    public void imprimirHechizo(){
        System.out.println("Nombre: "+getNombre());
        System.out.println("Potencia: "+getPotencia());
    }

    
}
