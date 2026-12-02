package Ejercicio1;

public class Vehiculo {
    //Atributos
    private int codVehiculo;
    private String modelo;
    private String matricula;
    private Cliente cliente;
    private Poliza poliza;

    //Constructores

    public Vehiculo(){}

    public Vehiculo(int codVehiculo, String modelo, String matricula, Cliente cliente, Poliza poliza){
        this.codVehiculo=codVehiculo;
        this.modelo=modelo;
        this.matricula=matricula;
        this.cliente=cliente;
        this.poliza=poliza;
    }

    public Vehiculo(Vehiculo Copia){
        this.codVehiculo=Copia.codVehiculo;
        this.modelo=Copia.modelo;
        this.matricula=Copia.matricula;
        this.cliente=Copia.cliente;
        this.poliza=Copia.poliza;
    }

    //Metodos

    public int getCodVehiculo() {
        return codVehiculo;
    }

    public void setCodVehiculo(int codVehiculo) {
        this.codVehiculo = codVehiculo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Poliza getPoliza() {
        return poliza;
    }

    public void setPoliza(Poliza poliza){
        this.poliza=poliza;
    }

    //Metodo que imprime

    public void imprimirVehiculo(){
        System.out.println("Codigo: "+getCodVehiculo());
        System.out.println("Modelo: "+getModelo());
        System.out.println("Matricula: "+getMatricula());
        System.out.println("Cliente: "+getCliente().getNombre()+" "+getCliente().getApellidos()); //He decidido que se guarde el cliente del vehiculo con su nombre y apellidos
        if(getPoliza()!=null){
             System.out.println("Poliza: "+getPoliza().getCodPoliza()); //He decidido que se guarde la poliza con su codigo respectivo
        }
        else{
            System.out.println("Poliza: No tiene poliza");
        }
    }

    
}
