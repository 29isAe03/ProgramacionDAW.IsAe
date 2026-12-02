package Ejercicio1;

public class Main {
    public static void main(String[] args) {
        //Ahora que he creado las clases, creo los objetos vacios
        Cliente cliente1=new Cliente();
        Vehiculo vehiculo1=new Vehiculo();
        Siniestro siniestro1=new Siniestro();

        //Relleno el objeto del cliente con los set
        cliente1.setNombre("Santiago");
        cliente1.setApellidos("Durán Trequattrini");
        cliente1.setCodCliente(432424);
        cliente1.setDNI("4314314A");
        cliente1.setEdad(17);
        cliente1.setDireccion("Calle X Nº2141");

        //Ahora el del vehiculo
        vehiculo1.setCliente(cliente1);
        vehiculo1.setCodVehiculo(3424);
        vehiculo1.setMatricula("2131 XYF");
        vehiculo1.setModelo("Seat Leon");
        vehiculo1.setPoliza(null);

        //Por ultimo el siniestro
        siniestro1.setCodSiniestro(213);
        siniestro1.setVehiculo(vehiculo1);
        siniestro1.setColisionMultiple(false);
        siniestro1.setAdelantamientoIndebido(true);
        siniestro1.setExcesoVelocidad(true);
        
        //Ahora hago uso de las clases imprimiendo cada objetos
        cliente1.imprimirCliente();
        System.out.println("-------------");
        vehiculo1.imprimirVehiculo();
        System.out.println("-------------");
        siniestro1.imprimirSiniestro();
    }
}
