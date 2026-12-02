package Ejercicio1;

public class Cliente {
    //Atributos
    private int codCliente;
    private String DNI;
    private String apellidos;
    private String nombre;
    private int edad;
    private String direccion; //He considerado que es un String

    //Constructores

    public Cliente(){}

    public Cliente(int codCliente, String DNI, String apellidos, String nombre, int edad, String direccion){
        this.codCliente=codCliente;
        this.DNI=DNI;
        this.apellidos=apellidos;
        this.nombre=nombre;
        this.edad=edad;
        this.direccion=direccion;
    }

    public Cliente(Cliente copia){
         this.codCliente=copia.codCliente;
        this.DNI=copia.DNI;
        this.apellidos=copia.apellidos;
        this.nombre=copia.nombre;
        this.edad=copia.edad;
        this.direccion=copia.direccion;
    }

    //Metodos

    public int getCodCliente() {
        return codCliente;
    }

    public void setCodCliente(int codCliente) {
        this.codCliente = codCliente;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String dNI) {
        DNI = dNI;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    //Metodo que imprime la información

    public void imprimirCliente(){
        System.out.println("Codigo: "+getCodCliente());
        System.out.println("DNI: "+getDNI());
        System.out.println("Apellidos: "+getApellidos());
        System.out.println("Nombre: "+getNombre());
        System.out.println("Edad: "+getEdad());
        System.out.println("Direccion: "+getDireccion());
    }

    
}
