import java.util.Scanner;

public class Partida {
    private Carta[] baraja = new Carta[52]; // ARRAY DE CARTAS PARA LA BARAJA - 52 CARTAS

    private String[] palos = {"Corazones", "Diamantes", "Treboles", "Picas"}; // LOS TIPO DE PALOS QUE HAY PARA LAS CARTAS 

    private String[] numeros = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
    // ESTA EN STRING PORQUE ESTAN LAS 4 CARTAS QUE PUEDEN SER LETRAS

    // AHORA HAY QUE LLENAR LAS POSICIONES DEL ARRAY DE LA BARAJA CON 4 GRUPOS DE 13 CARTAS

    // A 2 3 4...10 J Q K --> CORAZONES
    // A 2 3 4...10 J Q K --> DIMANTES
    // A 2 3 4...10 J Q K --> TREBOLES
    // A 2 3 4...10 J Q K --> PICAS

    
    
    // AHORA PARA EVITAR QUE SE REPITAN LAS CARTAS 
    private int posicionBaraja=0; // INDICARA DE QUE POSICION DE LA BARAJA DEBEMOS SACAR LA SIGUIENTE CARTA

    // RECORDAR QUE ANTES YO LE DI A "recibirCarta" LAS CARTAS PARA HACER LA PRUEBA DE IMPRIMIR, AHORA DEBO HACER QUE OBTENGA CARTAS
    // DE MANERA ALEATORIA(QUE DEPENDA DE COMO SE HA BARAJEADO LA BARAJA)



    public Partida() {
        for (int i = 0; i < baraja.length; i++) { // RECORRER EL VECTOR DE LAS BARAJAS COMO SIEMPRE HECHO EN CLASE
            baraja[i] = new Carta(); // TENEMOS QUE CREAR LOS OBEJTOS DE CARTA
            int valor=(i%13)+1;
            baraja[i].setValor(valor); // Y LUEGO TENEMOS QUE DARLES SUS VALORES
            // LA OPERACION DEL MODULO ESTA CASI IGUAL QUE EN MI EJERCICIO 6 DE LA RELACION DE EJERCICIOS DE LA UNIDAD 3
            baraja[i].setNumero(numeros[i % 13]);
            baraja[i].setPalo(palos[i / 13]);

            // UN EJEMPLO DE COMO FUNCIONA ES ASI:

            //PARA EL NUMERO DE LA CARTA (A 1 2...10 J Q K)
            // SE USA EL baraja[i].setNumero(numeros[i % 13]); --> TOMA EL NUMERO i Y HACE SU MODULO CON 13, COMO i ES INT(ENTERO)
            // DEVUELVE UN NUMERO ENTERO / EJEMPLO: SI i=0 -> 0%13=0 Y CON ESE RESULTADO RECORRE EL ARRAY DE NUMEROS(String[] numeros)
            // Y SEGUN EL RESULTADO, EN ESTE CASO 0, TE DOLVERA "A" PORQUE "A" ESTA EN LA POSICION "0" 
            // Y CON ESO, SE LO ASIGNAMOS A LA BARAJA, POR ESO USAMOS EL baraja[i].setNumero(numeros[i % 13]);

            // ASI SERIA SU FUNCION, Y ES SIMILAR A LOS DEMAS
            
            // SI NO LO ENTIENDES BIEN, TE LO EXPLICO EL LUNES...

            // AHORA FALTAN CONDICIONALES PARA QUE LOS VALORES DE J Q K VALGAN 10 COMO DICE EL PROYECTO

            if (baraja[i].getValor()==1) { // ESTE ES PARA EL "A" AL INICIO SIEMPRE LE DARE EL VALOR DE 11, LUEGO ESTARA LO DE 1 U 11 COMO NOS CONVENGA
                baraja[i].setValor(11);
            }

            else if (baraja[i].getValor()>10) { // ESTE ES PARA LOS QUE VALGAN MAS DE 10, PUES VALGAN 10 COMO DICE EL PROYECTO
                baraja[i].setValor(10);
            }

            else {
                baraja[i].setValor(valor); // SI ESTA DENTRO DEL 2 AL 10 PUES SU VALOR SERA EL MISMO, NO TENEMOS QUE CAMBIARLO
            }
        }
        
        Barajear(); // ESTO ES PARA BARAJEAR YA DESDE EL CONSTRUCTOR COMO DICE EL PROFESOR EN EL ENUNCIADO, ASI QUE YA NO ES NECESARIO 
        // USAR EL P1.BARAJEAR() EN EL MAIN PARA BARAJEAR LAS CARTAS, AHORA YA ESTARAN BARAJEADAS SIEMPRE QUE CREEMOS LA PARTIDA
    }

    // PARA COMPROBAR VOY A CREAR UN METODO PARA IMPRIMIR LA BARAJA

    public void imprimirBaraja() {
        for(int i=0 ; i<baraja.length ; i++) {
            baraja[i].ImprimirCarta(); // PARA IMPRIMIR CADA OBJETO DENTRO DE LA BARAJA, QUE ES LO QUE ACABAMOS DE MODIFICAR ARRIBA
        }
    }

    // AHORA EL METODO PARA BARAJAR LA BARAJA 

    public void Barajear() {
        for(int i=0 ; i<baraja.length ; i++) {
            // AHORA PARA INTERCAMBIAR USARE 2 POSICIONES(COMO DICE EL PROYECTO)
            // INTENTE USAR LOS METODOS DE ORDENACION DEL ENLACE DEL PROFESOR, PERO TODOS ELLOS SOLO ORDENAN
            // NOSOTROS QUEREMOS QUE SEA ALEATORIO, POR ESO NO LO TERMINE DE USAR

            int posicion1=(int)(Math.random()*baraja.length); // PRIMERO USE EL *51, PERO MEJOR USAR LA LONGITUD DEL ARRAY COMO TAL -- SE VE MEJOR
            int posicion2=(int)(Math.random()*baraja.length);

            // HE TENIDO PROBLEMAS DIRECTAMENTE CAMBIANDO LAS POSICIONES...
            // SI HAGO LOS CAMBIOS DIRECTAMENTE, SE PIERDEN LOS VALORES DE UNA CARTA
            // OSEA, SI SE BARAJA INTENTADO PONER baraja[0]=baraja[3]

            // BARAJA[0] - A | BARAJA[1] 2 | BARAJA[2] 3 | BARAJA[3] 4 | BARAJA[4] 5

            // SE CAMBIA DE VALOR

            // BARAJA[0] - 4 | BARAJA[1] 2 | BARAJA[2] 3 | BARAJA[3] 4 | BARAJA[4] 5

            // SE PERDIO EL "A" DEL VECTOR Y TENGO DOS VALORES 4

            // POR ESO AHORA USO UNA VARIABLE DE LA CLASE CARTA LLAMADO auxiliar PARA GUARDAR LA CARTA ANTES DE HACER EL CAMBIO

            Carta auxiliar = baraja[posicion1];
            
            // LA POSICION1 GENERA UN NUMERO ALEATORIO ENTRE 0 Y 51, TOMA ESE NUMERO Y USANDO baaraja[posicion1] SE LA ASIGNA AL NUEVO OBJETO auxiliar
            // Y ASI CUANDO HAGA EL CAMBIO NO PERDERE LA PRIMERA CARTA, Y LUEGO PODRE HACER EL CAMBIO DE MANERA CORRECTA

            // AHORA SI PUEDO HACER EL CAMBIO

            baraja[posicion1]=baraja[posicion2];
            baraja[posicion2]=auxiliar;
        }

    }

        
        public void repartirCarta(Jugador jugador) { // USO COMO PARAMETRO AL JUGADOR PARA HACER USO DEL recibirCarta
            // ENTREGAR LA SIGUIENTE CARTA DISPONIBLE DE LA BARAJA AL JUGADOR
            jugador.recibirCarta(baraja[posicionBaraja]);
            
            // INCREMENTAR LA POSICION DE LA BARAJA
            posicionBaraja++;
        }

        //METODO PARA REPARTIR LAS CARTAS INICIALES, USANDO EL JUGADOR COMO PARAMETRO PARA DARLE A ESE JUGADOR LA CARTA
        public void RepartirCartasIniciales(Jugador jugador) {
            repartirCarta(jugador);
            repartirCarta(jugador);
        }


        
        // TAMBIEN VI QUE SI PONEMOS UNA LETRA DONDE APOSTAMOS O HACEMOS LA ACCION SE REVIENTA EL PROGRAMA, ASI QUE TAMBIEN LO CORREGI CON ESTO

        public int leerEntero(Scanner sc) {

            while(!sc.hasNextInt()) {
                System.out.println("Error: Debes introducir un numero");
                sc.nextLine();
            }
            int numero = sc.nextInt();
            sc.nextLine();

            return numero;
        }        

        // Y CON ESE METODO INT TENEMOS QUE BUSCAR DONDE TENEMOS LOS SC.NEXTINT PARA USAR ESTE METODO 
        // QUE EN ESTE CASO SON EN LA APUESTA Y EN LA ACCION







    
        //METODO QUE TIENE TODA LA LOGICA DEL JUEGO, PIDIENDO LOS DOS JUGADORES Y LA PARTIDA COMO PARAMETROS
        public void juego(Jugador jugador1, Jugador crupier, Partida partida){
            Scanner sc=new Scanner(System.in);
            int bucle=0; //VARIABLE PARA DETENER EL BUCLE CUANDO QUERAMOS DEJAR DE JUGAR
            // partida.Barajear();
        do{
            // TAMBIEN ESTA EL PROBLEMA DE QUE NOS DEJA APOSTAR MAS DE LO QUE TENEMOS ASI QUE TAMBIEN SE CORRIJE

            int apuesta=0; // EL MISMO INT PARA LA APUESTA
            
            do {
                System.out.println("Cuanto quieres apostar?"); //PIDE CUANTO QUIERES APOSTAR
                
                apuesta = leerEntero(sc); // LO QUE TENIAMOS ANTES PARA QUE EL ANTI LETRAS NOS AYUDE A QUE NO REVIENTE EL PROGRAMA

                if(apuesta<=0) { // ESTO ES POR SI PONEMOS NUMERO NEGATIVO
                    System.out.println("La apuesta debe ser mayor que 0");
                }
                
                else if(apuesta>jugador1.getDinero()) { // PARA QUE NO NOS DEJE APOSTAR MAS DINERO DEL QUE TENEMOS
                    System.out.println("No tienes suficiente dinero");
                }
                
                else if(apuesta > crupier.getDinero()) { // SI EL CUPRIER NO TIENE EL DINERO PARA ENTRAR A LA APUESTA, PUES TMPCO SE PODRA SEGUIR
                    System.out.println("El crupier no tiene suficiente dinero");
                }

            }while(apuesta<=0 || apuesta>jugador1.getDinero() || apuesta>crupier.getDinero());
            // CUANDO SE PIDE LA APUESTA Y PONEMOS A PROPOSITO UN NUMERO NEGATIVO, MAYOR A NUESTRO DINERO O AL DE CUPRIER
            // PUES SE HARA LO DEL BUCLE, HASTA QUE INTRODUZCAMOS UN NUMERO CORRECTO 

            
               //EMPEZAMOS REPARTIENDO CARTAS A CADA JUGADOR, EN ESTE CASO 2 POR JUGADOR
            RepartirCartasIniciales(jugador1);

            RepartirCartasIniciales(crupier);

            
            //SOLO SE MOSTRARA LOS DATOS DEL JUGADOR, LOS DEL CRUPIER SE REVELAN AL FINAL DE RONDA
            
            
            //CREO LAS VARIABLES DE LAS SUMAS PARA SACAR LOS VALORES DE LAS CARTAS
            // int suma=0;
            // int sumaCrupier=0;
            // //DOS CONTADORES
            // int j=0;
            // int z=0;
            // //RECORRO LOS DOS VECTORES Y AÑADO EL VALOR DE LAS CARTAS A LA SUMA
            // for(int i=0;i<jugador1.getCantidadCartas();i++){
            //     suma=suma+jugador1.getCartas()[i].getValor();
            //     j++;
                
            // }
            // for(int i=0;i<crupier.getCantidadCartas();i++){
            //     sumaCrupier=sumaCrupier+crupier.getCartas()[i].getValor();
            //     z++;
            // }
            int suma=jugador1.calcularPuntuacion(); // RESUMI TODO EL CALCULO DE PUNTAJE CON EL METODO CALCULARPUNTUACION
            int sumaCrupier=crupier.calcularPuntuacion(); // TAMBIEN PARA CUPRIER
            // DENTRO DEL METODO AHORA YA ESTA EL VALOR DE A SEGUN NOS CONVENGA

 
            
            System.out.println();
            jugador1.ImprimirCartaJugador();
            System.out.print(jugador1.getNombre()+" tiene: ");
            System.out.println(suma);
            System.out.println("=========");
            //CREO LA VARIABLE APUESTA Y HAGO UN MENU DONDE ELIGES SI QUIERES PEDIR CARTAS, O FOLDEAR
           
            
             //=========================================================================================
            
            // int apuesta=sc.nextInt(); sc.nextLine(); // ESTO ES LO ANTERIOR

            // AQUI ESTA CON EL METODO PARA QUE SI PONEMOS UNA LETRA NO NOS REVIENTE EL PROGRAMA

            // 

            //int apuesta=leerEntero(sc);

            //=========================================================================================


            


            int accion;
            do{
                System.out.println("Que quieres hacer ahora?");
                System.out.println("1-Pedir Carta    2-Foldear");

                
                // ==========================================================================
                // HACEMOS LO MISMO CON ACCION
                //accion=sc.nextInt(); sc.nextLine(); // ESTO ES LO ANTERIOR 



                // AQUI ESTA CON EL METODO TMABIEN PARA COMPROBAR QUE NO SE USE LETRAS
                

                accion=leerEntero(sc);

                //=========================================================================

                //HAGO UN SWITCH PARA QUE VAYA CAMBIANDO RESPECTO A LA VARIABLE ACCION(Se puede usar un if else perfectamente)
                switch (accion) {
                    //SI EL USUARIO PIDE UNA CARTA, SE LE AÑADIRA UNA CARTA A SU MANO
                    case 1: partida.repartirCarta(jugador1);
                        jugador1.ImprimirCartaJugador(); //MOSTRARA LA CARTA NUEVA
                        // suma=suma+jugador1.getCartas()[j].getValor(); //SE LE SUMARA EL VALOR AL TOTAL QUE YA TIENE
                        // j++; //AÑADO AL CONTADOR PARA PODER SEGUIR EL RITMO DE CUANTAS CARTAS LLEVA


                        suma=jugador1.calcularPuntuacion(); //TAMBIEN MODIFICADO CON EL NUEVO METODO QUE CALCULA LOS VALORES DE A


                        System.out.println(jugador1.getNombre()+" tiene: "+suma); 
                        System.out.println("========"); break;
                    case 2: do{ 
                        if(sumaCrupier!=18 && sumaCrupier<18){//SI DECIDE FOLDEAR, EL ORDENADOR EMPEZARA A JUGAR POR SU CUENTA
                           partida.repartirCarta(crupier);
                        }
                        //    sumaCrupier=sumaCrupier+crupier.getCartas()[z].getValor();
                        //    z++;


                        sumaCrupier=crupier.calcularPuntuacion(); // TAMBIEN PARA CUPRIER


                           }while(sumaCrupier<18); //COMO TIENE QUE PARAR AL ESTAR CERCA, SI ACABA TENIENDO UN NUMERO MAYOR DE 18 PARARA
                        if(sumaCrupier>21){ //SI SUPERA 21 HA PERDIDO
                            System.out.println("El crupier se ha pasado de 21");
                        } break;
                    }
                if(suma>21){ //SI EL JUGADOR SUPERA 21 HA PERDIDO
                    System.out.println(jugador1.getNombre()+" se ha pasado de 21");
                }

            }while(accion!=-1 && suma<21 && sumaCrupier<18); //EL JUEGO TE SEGUIRA PIDIENDO ACCIONES HASTA QUE ALGUNO DE LOS DOS SE PASE DEL LIMITE ESTABLECIDO
            System.out.println();
            crupier.ImprimirCartaJugador();
            System.out.println("============");
            //IMPRIME EL NUMERO DE CADA UNO
            System.out.println(jugador1.getNombre()+": "+suma);
            System.out.println(crupier.getNombre()+": "+sumaCrupier);
            System.out.println("==============");
            //SI LA PUNTUACION DEL JUGADOR ES MAYOR QUE LA DE LA MAQUINA PERO A SU VEZ ES MENOR O IGUAL A 21, EL JUGADOR HA GANADO.
            //TAMBIEN GANARA SI EL ORDENADOR SE PASA DE 21 Y EL JUGADOR TIENE MENOS QUE EL CRUPIER
            if((suma>sumaCrupier && suma<=21) || (suma<sumaCrupier && sumaCrupier>21)){
                System.out.println(jugador1.getNombre()+" ha ganado");
                //SI GANA, SE LE AÑADE EL DINERO QUE HABIA APOSTADO Y SE LE QUITA AL ORDENADOR
                jugador1.setDinero(jugador1.getDinero()+apuesta);
                crupier.setDinero(crupier.getDinero()-apuesta);
            }
            //LO MISMO PERO PARA LA MAQUINA
            else if((sumaCrupier>suma && sumaCrupier<=21) || (sumaCrupier<suma && suma>21)){
                System.out.println(crupier.getNombre()+" ha ganado");
                //lO MISMO PERO CON LA MAQUINA
                crupier.setDinero(crupier.getDinero()+apuesta);
                jugador1.setDinero(jugador1.getDinero()-apuesta);
            }

            else { //EN CASO DE EMPATE, SE JUGARA A ADIVINAR UN NUMERO ENTRE 1 Y 2
                int eleccionJugador; //ELECCION DEL JUGADOR
                int eleccionCuprier=(int)(Math.random()*2); //ELECCION DE LA MAQUINA
                int ganadorAleatorio=(int)(Math.random()*2); //NUMERO CORRECTO
                
                
                
                
                Scanner cs = new Scanner(System.in);
                
                do{

                System.out.println("Elije un numero entre 1 y 2"); //PIDE EL NUMERO
                // ================================================

                // TAMBIEN ME DI CUENTA DE QUE AQUI SI PONEMOS TMB UNA LETRA REVIENTA EL PROGRAMA, ASI QUE TAMBIEN TENEMOS QUE USAR EL METODO AQUI
                
                //eleccionJugador=cs.nextInt(); // LO ANTERIOR

                // AQUI CON EL METODO PUESTO PARA EL METODO ANTI LETRAS >:|

                eleccionJugador=leerEntero(cs);

                //)==============================================

                if (eleccionJugador>2 || eleccionJugador<=0) { //EN EL CASO QUE EL JUGADOR PONGA OTRO NUMERO SE VOLVERA A PEDIR
                    System.out.println("Intente de nuevo");
                    System.out.println("Elije un numero entre 1 y 2");
                    eleccionJugador=leerEntero(cs); // AQUI TAMBIEN >:|
                }


                


                else {

                if(eleccionCuprier==ganadorAleatorio && eleccionJugador!=ganadorAleatorio) { //SI EL CRUPIER ACIERTA, GANA EL
                    System.out.println("Gana Cuprier");
                    crupier.setDinero(crupier.getDinero()+apuesta);
                    jugador1.setDinero(jugador1.getDinero()-apuesta);
                }

                else if(eleccionJugador==ganadorAleatorio && eleccionCuprier!=ganadorAleatorio) { //SI EL JUGADOR ACIERTA, GANA EL
                    System.out.println("Gana Jugador");
                    jugador1.setDinero(jugador1.getDinero()+apuesta);
                    crupier.setDinero(crupier.getDinero()-apuesta);
                }

                }
            }while(eleccionJugador!=eleccionCuprier); //SE REPETIRA
            //SI LOS DOS SACAN EL MISMO NUMERO

            }
            //IMPRIMIRA EL DINERO QUE LE QUEDA A CADA JUGADOR
            System.out.println("===========");
            System.out.println(jugador1.getNombre()+" tiene "+jugador1.getDinero()+" dolares");
            System.out.println(crupier.getNombre()+" tiene "+crupier.getDinero()+" dolares");
            System.out.println("=======");

            if(jugador1.getDinero()>0 && crupier.getDinero()>0) { //SI ALGUNO DE LOS DOS TIENE DINERO, SE PEDIRA SI QUIERE SEGUIR JUGANDO
                System.out.println("Quieres terminar? (-1:Acabar   CualquierNum:Seguir)");
                //bucle=sc.nextInt(); sc.nextLine();

                //=======================================================
                // AQUI TAMBIEN USAMOS NUESTRO METODO ANTI LETRAS

                bucle=leerEntero(sc);


                //===================================================
                if(bucle!=-1){    
                    jugador1.limpiarMano(); // LUEGO DE TERMINAR EL PROCESO DEL JUEGO, SE REINICIAN LAS MANOS
                    // PARA EMPEZAR CON UN NUEVO PAR DE CARTAS
                    crupier.limpiarMano(); // LO MISMO PARA CUPRIER
                }
            }
            
            
            
            
            
        }while(jugador1.getDinero()>0 && crupier.getDinero()>0 && bucle!=-1);
    }
        

        
        // ======MAIN DE PRUEBAS======

        public static void main(String[] args) {
        Partida p1 = new Partida();
        //p1.imprimirBaraja(); //LA BARAJA ORDENADA Y CREADA


        //p1.Barajear(); // SE BARAJEA LA BARAJA --- YA NO ES NECESARIO
        //System.out.println("==========================="); // PARA SEPARAR LAS CARTAS ORDENADAS Y LAS BARAJEADAS

        p1.imprimirBaraja(); // LA BARAJA YA BARAJEADA

        System.out.println("==========");
        Jugador j1 = new Jugador("Pepe", 100);
        Jugador cuprier = new Jugador("Cuprier", 100);

        // LE REPARTO DOS CARTAS A CADA UNO

        // p1.repartirCarta(j1);
        // p1.repartirCarta(cuprier);

        // p1.repartirCarta(j1);
        // p1.repartirCarta(cuprier);

        // IMPRIMIR LAS CARTAS DE LOS DOS JUGADORES

        //j1.ImprimirCartaJugador();


        System.out.println("========");

        //cuprier.ImprimirCartaJugador();

        System.out.println("========");

        //System.out.println("Posicion de la baraja: " + p1.posicionBaraja);

        p1.juego(j1, cuprier, p1);
    }
}
