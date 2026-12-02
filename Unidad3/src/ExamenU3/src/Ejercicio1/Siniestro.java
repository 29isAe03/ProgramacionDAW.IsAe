package Ejercicio1;

public class Siniestro {
    //Atributos
    private int codSiniestro;
       //Ahora he decidido ponerle boolean a los siguientes casos ya que son sucesos, pueden haber pasado o no
    private boolean colisionMultiple;
    private boolean adelantamientoIndebido;
    private boolean excesoVelocidad;
    private Vehiculo vehiculo;

    //Constructores

    public Siniestro(){}

    public Siniestro(int codSiniestro, boolean colisionMultiple, boolean adelantamientoIndebido, boolean excesoVelocidad, Vehiculo vehiculo){
        this.codSiniestro=codSiniestro;
        this.colisionMultiple=colisionMultiple;
        this.adelantamientoIndebido=adelantamientoIndebido;
        this.excesoVelocidad=excesoVelocidad;
        this.vehiculo=vehiculo;
    }

    public Siniestro(Siniestro copia){
        this.codSiniestro=copia.codSiniestro;
        this.colisionMultiple=copia.colisionMultiple;
        this.adelantamientoIndebido=copia.adelantamientoIndebido;
        this.excesoVelocidad=copia.excesoVelocidad;
        this.vehiculo=copia.vehiculo;
    }

    //Metodos

    public int getCodSiniestro() {
        return codSiniestro;
    }

    public void setCodSiniestro(int codSiniestro) {
        this.codSiniestro = codSiniestro;
    }

    public boolean isColisionMultiple() {
        return colisionMultiple;
    }

    public void setColisionMultiple(boolean colisionMultiple) {
        this.colisionMultiple = colisionMultiple;
    }

    public boolean isAdelantamientoIndebido() {
        return adelantamientoIndebido;
    }

    public void setAdelantamientoIndebido(boolean adelantamientoIndebido) {
        this.adelantamientoIndebido = adelantamientoIndebido;
    }

    public boolean isExcesoVelocidad() {
        return excesoVelocidad;
    }

    public void setExcesoVelocidad(boolean excesoVelocidad) {
        this.excesoVelocidad = excesoVelocidad;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    //Metodo que imprime

    public void imprimirSiniestro(){
        System.out.println("Codigo: "+getCodSiniestro());
        System.out.println("Colision multiple: "+isColisionMultiple());
        System.out.println("Adelantamiento indebido: "+isAdelantamientoIndebido());
        System.out.println("Exceso de velocidad: "+isExcesoVelocidad());
        System.out.println("Vehiculo: "+getVehiculo().getMatricula());
    }

     
}
