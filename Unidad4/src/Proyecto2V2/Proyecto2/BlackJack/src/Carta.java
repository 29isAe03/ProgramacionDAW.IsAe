public class Carta {
    //ATRIBUTOS
    private int valor;
    private String palo;
    private String numero; // STRING PORQUE HAY 4 CARTAS QUE PUEDEN SER LETRAS A J Q K
  
    //CONSTRUCTORES
    public Carta() {
    }

    public Carta(int valor, String palo, String numero) {
        this.valor = valor;
        this.palo = palo;
        this.numero = numero;
    }

    //METODOS
    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public String getPalo() {
        return palo;
    }

    public void setPalo(String palo) {
        this.palo = palo;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void ImprimirCarta() {
        System.out.println("Carta: " + getValor() + " " + getPalo() + " " + getNumero());
    //     if ()
    //         if(getNumero().equalsIgnoreCase("J") || getNumero().equalsIgnoreCase("Q") || getNumero().equalsIgnoreCase("K") || getNumero().equalsIgnoreCase("A")) {
    //             System.out.println("Carta: "+getNumero()+"("+getValor()+")"+" de "+getPalo());
    //         }

    //         else {
    //             System.out.println("Carta: " + getValor() + " " + getPalo());
    //         }
    }

    public static void main(String[] args) {
        //Carta c1 = new Carta(10, "Bastos", "A");

        //c1.ImprimirCarta();
    }
}