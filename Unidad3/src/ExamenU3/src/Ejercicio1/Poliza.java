package Ejercicio1;

public class Poliza {
    //Atributos
    private int codPoliza;
    private double precio; //He decidido que sea un double
    private String caracteristicas; //He decidido que sea un String

    //Construtores

    public Poliza(){}

    public Poliza(int codPoliza, double precio, String caracteristicas){
        this.codPoliza=codPoliza;
        this.precio=precio;
        this.caracteristicas=caracteristicas;
    }

    public Poliza(Poliza copia){
        this.codPoliza=copia.codPoliza;
        this.precio=copia.precio;
        this.caracteristicas=copia.caracteristicas;
    }

    //Metodos

    public int getCodPoliza() {
        return codPoliza;
    }

    public void setCodPoliza(int codPoliza) {
        this.codPoliza = codPoliza;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(String caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

    //Metodo que imprime

    public void imprimirPoliza(){
        System.out.println("Codigo: "+getCodPoliza());
        System.out.println("Precio: "+getPrecio());
        System.out.println("Caracteristicas: "+getCaracteristicas());
    }

    
}
