/**
 * En un videojuego, los jugadores lanzan un dado.
 * El jugador que consigue la tirada más alta suma un punto.
 * Después de 10 tiradas, el jugador con más puntos es el ganador.
 *
 * En esta versión realizamos un top down
 *
 * con métodos que no solo utilizan datos recibidos mediante parámetros de entrada
 * también usan los de las variables "globales"
 * y pueden modificar datos del estado del juego (escrituras)
 *
 * Para ello,
 * necesitamos sacar las variables locales de la función main
 * que se vayan a modificar en otras funciones
 * (Creamos el estado) --> variables globales
 *
 * Al crear variables globales
 * ya no será necesario pasar esa información como argumento de llamada
 * a algunas de las funciones que ya tenemos creadas
 * y que reciben esta información en forma de parámetros de entrada
 * porque ahora al estar en variables globales
 * la función tiene acceso directamente a ellas.
 */

int random(int minInclusive, int maxInclusive) {

    // En un rango inclusivo la cantidad de casos posibles es max - min + 1
    int rangeSize = (maxInclusive - minInclusive) + 1;

    // Multiplicar por el rango como factor de escala
    // y sumar el mínimo para desplazar
    return (int) (Math.random() * rangeSize) + minInclusive;
}

/**
 * Simular el lanzamiento de un dado
 * delegando en la función random con argumentos min 1 y max 6
 * para que devuelva un valor aleatorio entre 1 y 6
 */
int rollDice() {
    return random(1, 6);
}


/**
 * Lanzamiento del dado de un jugador
 * @param player nombre del jugador
 * @return el número obtenido en el lanzamiento del dado
 */
int rollPlayerDice(String player) {
    IO.println("Turno de " + player);
    IO.readln("Pulsa INTRO para lanzar el dado");
    var dice = rollDice();
    IO.println("Has sacado un " + dice);
    return dice;
}

/**
 * Imprimir los puntos del jugador
 * @param player nombre del jugador
 * @param points puntos del jugador
 */
void printPlayerPoints(String player, int points) {
    IO.println(player + " tiene " + points + " puntos");
}


//---- Funciones no acopladas (de solo lectura, no modifican) ------------

/**
 * Imprimir el ganador de una ronda
 *
 * (ya no necesita estos parámetros!)
 * @param player1 nombre del jugador 1
 * @param player1Dice resultado de la tirada de dado del jugador 1
 * @param player2 nombre del jugador 2
 * @param player2Dice resultado de la tirada de dado del jugador 2
 */
void printRoundWinner(
        String player1, int player1Dice,
        String player2, int player2Dice
) {
    if (player1Dice > player2Dice) {
        IO.println("Gana la ronda " + player1);
    } else if (player1Dice < player2Dice) {
        IO.println("Gana la ronda " + player2);
    } else {
        IO.println("La ronda acaba en empate");
    }
}

/**
 * Imprimir los marcadores
 *
 * (ya no necesita estos parámetros!)
 * @param player1 nombre del jugador 1
 * @param player1Points puntos del jugador 1
 * @param player2 nombre del jugador 2
 * @param player2Points puntos del jugador 1
 */
void printPlayersScore(
        String player1, int player1Points,
        String player2, int player2Points
) {
    IO.println();
    printPlayerPoints(player1, player1Points);
    printPlayerPoints(player2, player2Points);
    IO.println();
}


/**
 * Imprimir el ganador final del juego
 *
 * (ya no necesita estos parámetros!)
 * @param player1 nombre del jugador 1
 * @param player1Points puntos del jugador 1
 * @param player2 nombre del jugador 2
 * @param player2Points puntos del jugador 1
 */
void printFinalWinner(
        String player1, int player1Points,
        String player2, int player2Points
) {
    if (player1Points > player2Points) {
        IO.println("Ganador: " + player1);
    } else if (player1Points < player2Points)  {
        IO.println("Ganador: " + player2);
    } else {
        IO.println("Empate a puntos");
    }
}

// --------- ESTADO del programa (variables globales) --------------

/**
 * Variables "globales"
 * Mantienen el estado general / global del programa
 */

// Nombres de los jugadores
String player1;
String player2;

// Puntos de los jugadores
int player1Points = 0;
int player2Points = 0;

// Dados de los jugadores
int player1Dice; /** Al ser global se inicializa al valor por defecto **/
int player2Dice;

//------------------- PROGRAMA PRINCIPAL ---------------------------

void main() {

    // Inicializar los jugadores pidiendo el nombre de cada jugador
    /**
     * Instrucciones que modifican el estado
     * (cambian las variables player1 y player2)
     */
    player1 = IO.readln("Player 1: ");
    player2 = IO.readln("Player 2: ");

    final int NUM_RONDAS = 10;

    // Repetir para cada ronda de la partida de NUM_RONDA
    for (int i = 1; i <= NUM_RONDAS; i++) {

        // Imprimir la ronda actual
        IO.println("Ronda " + i);

        // Lanzar los dados cada jugador en la ronda actual
        /**
         * Instrucciones que modifican el estado
         * (cambian las variables player1Dice y player2Dice)
         */
        player1Dice = rollPlayerDice(player1);
        player2Dice = rollPlayerDice(player2);

        // imprimir el ganador de la ronda
        printRoundWinner(player1, player1Dice, player2, player2Dice);

        // y actualizar el marcador de puntos
        /**
         * Instrucciones que modifican el estado
         * (cambian las variables player1Points y player2Points)
         */
        if (player1Dice > player2Dice) {
            player1Points++;
        } else if (player1Dice < player2Dice) {
            player2Points++;
        }

        // Imprimir los marcadores de puntos de los jugadores
        printPlayersScore(player1, player1Points, player2, player2Points);
    }

    // Determinar el ganador final
    // e imprimir el resultado final del juego
    printFinalWinner(player1, player1Points, player2, player2Points);
}