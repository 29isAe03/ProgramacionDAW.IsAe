public class Jugador {
    //ATRIBUTOS
    private String nombre;
    private Carta[] cartas = new Carta[52]; // PARA ALMACENAR LAS CARTAS DEL JUGADOR -- NO NECESARIAMENTE 52
    private int cantidadCartas = 0; // LA CANTIDAD DE CARTAS QUE RECIBIRA
    private int dinero;

    //CONSTRUCTORES
    public Jugador() {
    }

    public Jugador(String nombre, int dinero) {
        this.nombre = nombre;
        this.dinero = dinero;
    }

    //METODOS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDinero() {
        return dinero;
    }

    public void setDinero(int dinero) {
        this.dinero = dinero;
    }

    public Carta[] getCartas() {
        return cartas;
    }

    public void setCartas(Carta[] cartas) {
        this.cartas = cartas;
    }

    public int getCantidadCartas() {
        return cantidadCartas;
    }

    public void setCantidadCartas(int cantidadCartas) {
        this.cantidadCartas = cantidadCartas;
    }

    // METODO PARA DARLE UNA CARTA AL JUGADOR

    public void recibirCarta(Carta carta) { // USA COMO PARAMETRO UN OBJETO DE LA CLASE CARTA

        cartas[cantidadCartas] = carta; // TOMA EL ARRAY cartas DEL ATRIBUTO DE JUGADOR Y LE DAMOS DE POSICION LA CANTIDAD DE CARTAS
        // EN ESTE CASO EMPIEZA COMO 0, PORQUE NO LE HEMOS DADO CARTAS TODAVIA, Y UNA VEZ LE DAMOS LA CARTA

        cantidadCartas++; // INCREMENTAMOS EL NUMERO DE CARTAS QUE LE HEMOS DADO

    }

    // PARA IMPRIMIR LAS CARTAS (EN TOTAL) DEL JUGADOR

    public void ImprimirCartaJugador() {
        System.out.println("Las cartas del jugador "+getNombre()+" son:");

        // BUCLE PARA VER CUANTAS CARTAS LE HEMOS DADO

        for(int i=0 ; i<cantidadCartas ; i++) { // NO USO EL .LENGTH DEL ARRAY DE cartas (52 POSICIONES) PORQUE DA ERROR NULLPOINTEREXCEPTION
            cartas[i].ImprimirCarta(); // IMPRIMIR LOS OBJETOS DE CARTA QUE HAYA PEDIDO CON recibirCarta
        }
    }

    //METODO PARA LIMPIAR LA MANO DESPUES DE CADA RONDA, ASI NO SE ALMACENAN LAS CARTAS DESPUES DE CADA RONDA
    public void limpiarMano() {
            for (int i=0 ; i<cantidadCartas ; i++) {
                cartas[i]=null;
                cantidadCartas=0;
            }
    }

    // CALCULAR PUNTUACION Y VALORES DEL A
    public int calcularPuntuacion() {
        int suma = 0;
        int cantidadAses = 0;

        for(int i=0; i<cantidadCartas; i++) { //LEE NUESTRA CANTIDAD DE CANRTAS 
            suma=suma +cartas[i].getValor(); // CALCULA LA PUNTUACION CON LOS VALORES DE LAS CARTAS

            if(cartas[i].getNumero().equals("A")) { // SI ENCUENTRA UN A EN NUESTRA BARAJA LO SUMARA A LA CANTIDADASES
                cantidadAses++;
            }
        }

        while(suma > 21 && cantidadAses > 0) { // SI LA SUMA ES MAYOR A 21 Y TENEMOS ALMENOS 1 A
            suma=suma-10; // LE RESTAREMOS 10, PORQUE ESTA PUESTO QUE EL A VALE 11 POR DEFECTO, PERO AHORA VALDRA 1 CON ESE -10
            cantidadAses--; // Y COMO TOMAMOS ESE A COMO 1 AHORA LE QUITAMOS LA CANTIDAD DE A QUE TENIAMOS
        }

        return suma; // NOS REGRESA LA SUMA COMO VALOR DE LA PUNTUACION
    }
    

    // Imprimir valores

    // public void ImprimirCartaJugador() {
    // System.out.println("La carta del jugador "+getNombre()+" es
    // "+carta.getValor()+" de "+carta.getPalo());
    // }

    // public void ImprimirNombreJugador() {
    // System.out.println("El nombre del jugador es: "+getNombre());
    // }

    // public void ImprimirDineroJugador() {
    // System.out.println("El dinero del jugador "+getNombre()+" es: "+getDinero());
    // }

    public static void main(String[] args) {
        Jugador j1 = new Jugador("Pepe", 100);

        Carta c1 = new Carta(7, "Corazones", "7"); //ESTA ES UNA PRUEBA
        Carta c2 = new Carta(10, "Picas", "K");
        // NOTA: AQUI YO LE HE DADO POR PARAMETROS LAS CARTAS, LA IDEA ES QUE EL PROGRAMA SE LOS DE DE MANERA ALEATORIA(DEPENDE DE LA BARJA)
        j1.recibirCarta(c1);
        j1.recibirCarta(c2);

        System.out.println(j1.getCantidadCartas());

        j1.ImprimirCartaJugador();
    }
}
