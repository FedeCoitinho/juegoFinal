import java.util.Scanner;
import java.util.Random;

public class App {

    String debilidad = "";
    String fortaleza = "";

    String[] recursos = {
            "Poción", "Fuego", "Báculo", "Espada", "Escudo",
            "Camuflaje", "Botiquín", "Bomba de Humo", "Comida",
            "Agua", "Energía", "Stormbreaker"
    };

    public void recursoAleatorio() {
        Random azar = new Random();
        int numero = azar.nextInt(recursos.length);
        debilidad = recursos[numero];
        do {
            numero = azar.nextInt(recursos.length);
            fortaleza = recursos[numero];
        } while (fortaleza.equals(debilidad));
    
    }

    public static void main(String[] args) {

        String nombreJugador = "";
        int salud = 100;
        int energia = 100;
        String[] inventario = new String[5];
        Scanner input = new Scanner(System.in);
        App juego = new App();
        System.out.println("¡Guerrero! Debemos enfrentar las fuerzas del ejército troll.");
        System.out.println("Pero primero debemos prepararnos, ¿cuál es tu nombre, guerrero?:");
        nombreJugador = input.nextLine();

        System.out.println(
                "----------------------------------------------------------------------------------------------------------------");
        System.out.println("Muy bien " + nombreJugador + ", tu salud es de " + salud + " puntos y tu energía es de "
                + energia + " puntos.");
        System.out.println(
                "Debemos reunir algunos recursos para la batalla, hablemos con el sabio de la tribu; quizá pueda ayudarnos.");
        System.out.println(
                "----------------------------------------------------------------------------------------------------------------");

        System.out.println("Sabio: Hola " + nombreJugador + ", he estado esperando por ti.");
        System.out.println(
                "Sabio: Para enfrentar a los trolls necesitarás algunos recursos; debes elegir entre estos 12 recursos.");
        System.out.println("Sabio: Pero elige con cuidado, recuerda que cada enemigo tiene debilidades y fortalezas.");
        System.out.println("Sabio: Estos son los recursos disponibles:");
        // Mostrar recursos disponibles
        for (int i = 0; i < juego.recursos.length; i++) {
            System.out.println((i + 1) + " . " + juego.recursos[i]);
        }
        System.out.println(
                "----------------------------------------------------------------------------------------------------------------");
        System.out.println("Sabio: Elige con sabiduría 5 recursos para tu inventario.");
        for (int i = 0; i < inventario.length; i++) {
            System.out.println("Selecciona el recurso " + (i + 1) + " entre el 1 y el 12: ");
            int eleccion = input.nextInt();
            // Validar la eleccion
            if (eleccion < 1 || eleccion > juego.recursos.length) {
                System.out.println("Selección inválida, elige un número entre 1 y " + juego.recursos.length);
                i--;
                continue;
            }
            // Asignar el recurso al inventario
            inventario[i] = juego.recursos[eleccion - 1];

            // Verificar que no se repita el recurso*
            if (i > 0 && i < inventario.length) {
                for (int j = 0; j < i; j++) {
                    if (inventario[i].equals(inventario[j])) {
                        System.out.println("Ya has seleccionado este recurso, elige otro.");
                        i--;
                        break;
                    }
                }
            }
        }

        System.out.println("Excelente " + nombreJugador + ", has reunido los siguientes recursos para la batalla:");
        for (int i = 0; i < inventario.length; i++) {
            System.out.println((i+1) + "- " + inventario[i]);
        }
        System.out.println(
                "----------------------------------------------------------------------------------------------------------------");
        System.out.println("Sabio: Que la fuerza de los ancestros te acompañe en la batalla, " + nombreJugador + "!!");

        System.out.println(
                "-------------------------------------------------------------------------------------------------------------------");

        System.out.println("Preparándose para la batalla...");
        System.out.println("Elige una ruta para avanzar a la batalla:");
        System.out.println("1. Camino a través del bosque oscuro. Difícil pero rápido");
        System.out.println("2. Navegar por la cascada encantada. Riesgoso pero lento");
        System.out.println("3. Cruzar el Puente de los Susurros. Peligroso pero directo");
        int ruta = input.nextInt();

        while (ruta < 1 || ruta > 3) {
            System.out.println("Selección inválida, elige un número entre 1 y 3");
            ruta = input.nextInt();
        }
        switch (ruta) {

            case 1:
                System.out.println("Tu salud es de: " + salud + " puntos.");
                System.out.println("Tu energía es de: " + energia + " puntos.");
                System.out.println("Has elegido el camino a través del bosque oscuro. ¡Cuidado con los elfos que se esconden entre la hierba y las sombras!");
                System.out.println("Debes enfrentar un grupo de elfos que te toma por sorpresa y te ha descontado 20 puntos de salud y 15 puntos de energía.");
                salud -= 20;
                energia -= 15;

                System.out.println("Recuerda que entre tus recursos puede existir su debilidad o su fortaleza; elige con sabiduría.");
                    juego.recursoAleatorio();
                for (int ronda = 1; ronda <= 3; ronda++) {

                    int eleccionAccion = 0;
                    System.out.println("Ronda " + ronda + " : Digita 1 para atacar o 2 para defenderte y recuerda, cada ronda te quita salud y energía:");
                    
                    System.out.println("------------------------------------------------");
                    System.out.println("Tu salud es de: " + salud + " puntos.");
                    System.out.println("Tu energía es de: " + energia + " puntos.");
                    System.out.println("------------------------------------------------");
                    eleccionAccion = input.nextInt();

                    while (eleccionAccion < 1 || eleccionAccion > 2) {
                        System.out.println("Selección inválida, digita 1 para atacar o 2 para defenderte:");
                        eleccionAccion = input.nextInt();
                    }    
                    if (eleccionAccion == 2) {
                    System.out.println("Has decidido defenderte esta ronda. Sólo recibes 5 de daño pero pierdes 25 puntos de energía.");
                        energia -= 25;
                        salud -= 5;
                    } else {
                        System.out.println("Ronda " + ronda + ": Elige un recurso de tu inventario para atacar:");

                        for (int i = 0; i < inventario.length; i++) {
                            System.out.println((i+1) + "- " + inventario[i]);
                        }
                        int eleccionRecurso = input.nextInt()-1;
                        // Validar la eleccion
                        if (eleccionRecurso < 0 || eleccionRecurso >= inventario.length) {
                            System.out.println("Selección inválida, elige un número entre 1 y " + inventario.length);
                            continue;
                        }

                        String recursoElegido = inventario[eleccionRecurso];
                        if (recursoElegido.equals(juego.debilidad)) {
                            System.out.println("Has usado " + recursoElegido + " y has logrado defenderte esta ronda; has salido ileso.");
                        } else if (recursoElegido.equals(juego.fortaleza)) { 
                            System.out.println("Has usado " + recursoElegido + " pero los elfos se han defendido; pierdes esta ronda.");
                            salud -= 25;
                            energia -= 20;
                        } else {
                            System.out.println("Has usado " + recursoElegido + " pero no es efectivo; pierdes esta ronda.");
                            salud -= 10;
                            energia -= 10;
                        }
                        
                }
            }
                            
                break;

                case 2:
                System.out.println("Tu salud es de: " + salud + " puntos.");
                System.out.println("Tu energía es de: " + energia + " puntos.");
                System.out.println("Has elegido navegar por la cascada misteriosa. ¡Cuidado con las ninfas malvadas que se esconden entre las rocas y la espuma!");
                System.out.println("Debes enfrentar un grupo de ninfas que te toma por sorpresa y te ha descontado 15 puntos de salud y 20 puntos de energía.");
                salud -= 15;
                energia -= 20;

                System.out.println("Recuerda que entre tus recursos puede existir su debilidad o su fortaleza; elige con sabiduría.");
                juego.recursoAleatorio();
                for (int ronda = 1; ronda <= 3; ronda++) {

                    int eleccionAccion = 0;
                    System.out.println("Ronda " + ronda + " : Digita 1 para atacar o 2 para defenderte y recuerda, cada ronda te quita salud y energía:");
                    System.out.println("------------------------------------------------");
                    System.out.println("Tu salud es de: " + salud + " puntos.");
                    System.out.println("Tu energía es de: " + energia + " puntos.");
                    System.out.println("------------------------------------------------");
                    eleccionAccion = input.nextInt();

                    while (eleccionAccion < 1 || eleccionAccion > 2) {
                        System.out.println("Selección inválida, digita 1 para atacar o 2 para defenderte:");
                        eleccionAccion = input.nextInt();
                    }           
                    if (eleccionAccion == 2) {
                        System.out.println("Has decidido defenderte esta ronda. Sólo recibes 5 de daño pero pierdes 25 puntos de energía.");
                        energia -= 25;
                        salud -= 5; 
                    } else {
                        System.out.println("Ronda " + ronda + ": Elige un recurso de tu inventario para atacar:");

                        for (int i = 0; i < inventario.length; i++) {
                            System.out.println((i+1) + "- " + inventario[i]);
                        }
                        int eleccionRecurso = input.nextInt()-1;
                        // Validar la eleccion
                        if (eleccionRecurso < 0 || eleccionRecurso >= inventario.length) {
                            System.out.println("Selección inválida, elige un número entre 1 y " + (inventario.length));
                            continue;
                        }

                        String recursoElegido = inventario[eleccionRecurso];
                        if (recursoElegido.equals(juego.debilidad)) {
                            System.out.println("Has usado " + recursoElegido + " y has logrado esquivar el ataque de esta ronda; has salido ileso.");
                        } else if (recursoElegido.equals(juego.fortaleza)) {
                            System.out.println("Has usado " + recursoElegido + " pero las ninfas se han defendido; han logrado contraatacar.");
                            salud -= 20;
                            energia -= 15;
                        } else {
                            System.out.println(
                                    "Has usado " + recursoElegido + " pero no es efectivo; pierdes esta ronda.");
                            salud -= 10;
                            energia -= 10;
                        }
                }

            }
                break;

            case 3:
            
                System.out.println("Tu salud es de: " + salud + " puntos.");
                System.out.println("Tu energía es de: " + energia + " puntos.");
                System.out.println("Has elegido cruzar el Puente de los Susurros. El camino está lleno de sorpresas y puedes cruzarte con el orco infernal que fue devuelto a la vida junto con su demonio aliado!");
                
                System.out.println("Debes enfrentar al orco que te ataca junto a su demonio por sorpresa y te ha hecho demasiado daño; descontado 25 puntos de salud y 10 puntos de energía.");
                salud -= 25;
                energia -= 10;

                System.out.println("Recuerda que entre tus recursos puede existir su debilidad o su fortaleza; elige con sabiduría.");
                juego.recursoAleatorio();
                System.out.println("El enfrentamiento es a tres rondas; cada ronda debes elegir un recurso de tu inventario para atacar o defenderte");

                for ( int ronda = 1; ronda <= 3; ronda++){

                    int eleccionAccion = 0;
                    System.out.println("Ronda " + ronda + " : Digita 1 para atacar o 2 para defenderte y recuerda, cada ronda te quita salud y energía:");
                    System.out.println("------------------------------------------------");
                    System.out.println("Tu salud es de: " + salud + " puntos.");
                    System.out.println("Tu energía es de: " + energia + " puntos.");
                    System.out.println("------------------------------------------------");
                    eleccionAccion = input.nextInt();

                    while (eleccionAccion < 1 || eleccionAccion > 2){
                        System.out.println("Selección inválida, digita 1 para atacar o 2 para defenderte:");
                        eleccionAccion = input.nextInt();   
                    }        

                    if (eleccionAccion == 2){   
                        System.out.println("Has decidido defenderte esta ronda. Sólo recibes 5 de daño pero pierdes 25 puntos de energía.");
                        energia -= 25;
                        salud -= 5;
                    } else if (eleccionAccion == 1){ 
                        System.out.println("Ronda " + ronda + ": Elige un recurso de tu inventario para atacar:");
                
                    for ( int i = 0; i < inventario.length; i++){
                        System.out.println((i+1) + "- " + inventario[i]);
                    }
                    int eleccionRecurso = input.nextInt()-1;

                    // Validar la eleccion
                    if (eleccionRecurso < 0 || eleccionRecurso >= inventario.length){
                        System.out.println("Selección inválida, elige un número entre 1 y " + (inventario.length));
                        continue;
                    }

                    String recursoElegido = inventario[eleccionRecurso];
                    if (recursoElegido.equals(juego.debilidad)){
                            System.out.println("Has usado " + recursoElegido + " y has logrado esquivar el ataque de esta ronda; has salido ileso.");
                            } else if (recursoElegido.equals(juego.fortaleza)){
                        System.out.println("Has usado " + recursoElegido + " pero el orco se ha defendido; con un contraataque te hizo mucho daño.");
                        salud -= 20;
                        energia -= 15;
                    } else {
                        System.out.println("Has usado " + recursoElegido + " pero no es efectivo.");
                        salud -= 10;
                        energia -= 10;
                    }
                }
            }
                        break;

        default:
            System.out.println("Ruta inválida, elige una ruta válida.");
            break;
        }

        System.out.println( "-------------------------------------------------------------------------------------------------------------------");

        if (salud > 0 && energia > 0) {
            input.nextLine();
            System.out.println("Luego de la batalla continuas tu camino hacia la montaña Kaizen para la batalla final, pero te encuentras por el camino a las hadas guardianas de los caminos.");
            System.out.println("Ellas pueden ayudarte a recuperar salud y energía si logras pasar su prueba.");
            System.out.println("Como todo ser místico, les encantan las adivinanzas; debes responder correctamente a su adivinanza para que ellas te ayuden.");
            Random azar = new Random();
            int numeroHada = azar.nextInt(5)+1;

            switch (numeroHada) {
                    case 1:
                    System.out.println("Adivinanza: ¿Qué cosa vuela sin tener alas y corre sin tener pies?");
            String respuesta = input.nextLine();
            if (respuesta.equalsIgnoreCase("El tiempo") || respuesta.equalsIgnoreCase("tiempo")) {
                System.out.println("¡Correcto! ¡El tiempo! Has pasado la prueba de las hadas guardianas.");
                System.out.println("Ellas te han curado y te han dado energía extra para la batalla final.");
                salud += 30;
                energia += 30;
            } else {
                System.out.println("Incorrecto. Era 'el tiempo'. No has pasado la prueba de las hadas guardianas.");
                System.out.println("Ellas no pueden ayudarte en esta ocasión.");
            }
                System.out.println("Y hablando del tiempo... No lo pierdas, " + nombreJugador + ". La batalla final contra el ejército troll te espera en la montaña Kaizen. ¡¡CORRE!!");
            
            System.out.println("------------------------------------------------------------------------------------------------------------------");
                    break;
                
                    case 2:
                    System.out.println("¿Qué tiene ríos pero no agua, bosques pero no árboles y ciudades pero no gente?");
                    String respuesta2 = input.nextLine();
                    if (respuesta2.equalsIgnoreCase("Un mapa") || respuesta2.equalsIgnoreCase("mapa")) {
                        System.out.println("¡Correcto! ¡Un mapa! Has pasado la prueba de las hadas guardianas.");
                        System.out.println("Ellas te han curado y te han dado energía extra para la batalla final.");
                        salud += 30;
                        energia += 30;
                    } else {
                        System.out.println("Incorrecto. Era 'un mapa'. No has pasado la prueba de las hadas guardianas.");
                        System.out.println("Ellas no pueden ayudarte en esta ocasión.");
                    }
                    
                    System.out.println("Y hablando de mapas.... No pierdas el rumbo, " + nombreJugador + ". La batalla final contra el ejército troll te espera en la montaña Kaizen. ¡¡CORRE!!");
                    System.out.println("------------------------------------------------------------------------------------------------------------------");
                    break;
                
                    case 3:
                    System.out.println("Entro al agua pero no me mojo, entro al fuego pero no me quemo. ¿Qué soy?");
                    String respuesta3 = input.nextLine();
                    if (respuesta3.equalsIgnoreCase("La sombra") || respuesta3.equalsIgnoreCase("sombra")) {
                        System.out.println("¡Correcto! ¡La sombra! Has pasado la prueba de las hadas guardianas.");
                        System.out.println("Ellas te han curado y te han dado energía extra para la batalla final.");
                        salud += 30;
                        energia += 30;
                    } else {
                        System.out.println("Incorrecto. Era 'la sombra'. No has pasado la prueba de las hadas guardianas.");
                        System.out.println("Ellas no pueden ayudarte en esta ocasión.");
                    }
                    System.out.println("Y hablando de sombras... No dejes que las sombras de tu pasado te consuman, " + nombreJugador + ". La batalla final contra el ejército troll te espera en la montaña Kaizen. ¡¡CORRE!!");
                    System.out.println("------------------------------------------------------------------------------------------------------------------");
                    break;

                case 4:
                    System.out.println("Si me nombras me rompes. ¿Qué soy?");
                    String respuesta4 = input.nextLine();
                    if (respuesta4.equalsIgnoreCase("El silencio") || respuesta4.equalsIgnoreCase("silencio")) {
                        System.out.println("¡Correcto! ¡El silencio! Has pasado la prueba de las hadas guardianas.");
                        System.out.println("Ellas te han curado y te han dado energía extra para la batalla final.");
                        salud += 30;
                        energia += 30;
                    } else {
                        System.out.println("Incorrecto. Era 'el silencio'. No has pasado la prueba de las hadas guardianas.");
                        System.out.println("Ellas no pueden ayudarte en esta ocasión.");
                    }
                    System.out.println("Y este silencio que nos rodea es solo la calma antes de la tormenta, " + nombreJugador + ". La batalla final contra el ejército troll te espera en la montaña Kaizen. ¡¡CORRE!!");
                    System.out.println("------------------------------------------------------------------------------------------------------------------");
                    break;
                default:
                    System.out.println("Sus raíces no se pueden ver y son más altas que un árbol. Arriba muy arriba sube; sin embargo, nunca crece");
                    String respuesta5 = input.nextLine();
                    if (respuesta5.equalsIgnoreCase("Una montaña") || respuesta5.equalsIgnoreCase("montaña")) {
                        System.out.println("¡Correcto! ¡Una montaña! Has pasado la prueba de las hadas guardianas.");
                        System.out.println("Ellas te han curado y te han dado energía extra para la batalla final.");
                        salud += 30;
                        energia += 30;
                    } else {
                        System.out.println("Incorrecto. Era 'una montaña'. No has pasado la prueba de las hadas guardianas.");
                        System.out.println("Ellas no pueden ayudarte en esta ocasión.");
                    }

                    System.out.println("Y hablando de montañas... La batalla final contra el ejército troll te espera en la montaña Kaizen. ¡¡CORRE!!");
                    break;
            
            
            }

        }
        System.out.println( "-------------------------------------------------------------------------------------------------------------------");
        System.out.println("El viaje ha sido largo y desafiante, te consume el cansancio restando 10 de energia.");
        energia -= 10;

        if (salud > 0 && energia > 0) {
            input.nextLine();
            System.out.println("Llegas a la montaña Kaizen y te preparas para la batalla final contra el ejército troll.");
            System.out.println("Usando todo lo que has aprendido y los recursos que has reunido, te enfrentas al ejército troll en una batalla épica.");
            System.out.println("Pero tu objetivo siempre ha sido vengarte del Gran Bill, el gran general del ejército troll, por tomar la vida de tus padres frente a ti.");
            
            //Batalla final
            System.out.println("Finalmente te enfrentas al Gran Bill en un duelo final.");
            System.out.println("Recuerda que entre tus recursos puede existir su debilidad o su fortaleza; elige con sabiduría.");
            
            juego.recursoAleatorio();

            for ( int ronda = 1; ronda <= 3; ronda++){

                int eleccionAccion = 0;
                System.out.println("Ronda " + ronda + " : Digita 1 para atacar o 2 para defenderte y recuerda, cada ronda te quita salud y energía:");
                System.out.println("------------------------------------------------");
                    System.out.println("Tu salud es de: " + salud + " puntos.");
                    System.out.println("Tu energía es de: " + energia + " puntos.");
                    System.out.println("------------------------------------------------");
                    eleccionAccion = input.nextInt();

                
                while (eleccionAccion < 1 || eleccionAccion > 2){
                    System.out.println("Selección inválida, digita 1 para atacar o 2 para defenderte:");
                    eleccionAccion = input.nextInt();   
                }        

                if (eleccionAccion == 2){
                    System.out.println("Has decidido defenderte esta ronda. Sólo recibes 5 de daño pero pierdes 25 puntos de energía.");
                        energia -= 25;
                        salud -= 5;
                } else if (eleccionAccion == 1){ 
                    System.out.println("Ronda " + ronda + ": Elige un recurso de tu inventario para atacar:");
            
                for ( int i = 0; i < inventario.length; i++){
                    System.out.println((i+1) + "- " + inventario[i]);
                }
                int eleccionRecurso = input.nextInt();
                
                // Validar la eleccion
                if (eleccionRecurso < 1 || eleccionRecurso > inventario.length){
                    System.out.println("Selección inválida, elige un número entre 1 y " + (inventario.length));
                    continue;
                }

                String recursoElegido = inventario[eleccionRecurso-1];
                if (recursoElegido.equals(juego.debilidad)){
                        System.out.println("Has usado " + recursoElegido + " y has logrado esquivar el ataque de esta ronda; has salido ileso.");
                        } else if (recursoElegido.equals(juego.fortaleza)){
                    System.out.println("Has usado " + recursoElegido + " pero el Gran Bill se ha defendido; con un contraataque te hizo mucho daño.");
                    salud -= 20;
                    energia -= 15;
                } else {
                    System.out.println("Has usado " + recursoElegido + " pero no es efectivo.");
                    salud -= 10;
                    energia -= 10;
                }

                if (salud <= 0 || energia <= 0) {
                    break;
                }
            }
            }

            if (salud > 0 && energia > 0) {
                System.out.println("Con honor y valor logras derrotar al Gran Bill y lideras a la gran victoria contra el ejército troll.");
            } else {
                System.out.println("Aunque luchaste valientemente, el Gran Bill logró derrotarte en el duelo final.");
                System.out.println("El ejército troll prevaleció y la tribu fue derrotada.");
                salud = 0;
            }
        
        }
            if (salud > 0 && energia > 0) {
            System.out.println("¡Felicidades " + nombreJugador + ", has derrotado a tus enemigos y salvado a la tribu!");
            System.out.println("Tu salud final es de: " + salud + " puntos.");
            System.out.println("Tu energía final es de: " + energia + " puntos.");
        } else {
            System.out.println("Lo siento " + nombreJugador + ", has sido derrotado en la batalla.");
            System.out.println("Mejor suerte la próxima vez.");
            
        }

        input.close();

    }
}
