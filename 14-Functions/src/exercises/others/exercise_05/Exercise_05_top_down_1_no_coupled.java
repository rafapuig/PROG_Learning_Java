/**
 * En un videojuego, los jugadores lanzan un dado.
 * El jugador que consigue la tirada más alta suma un punto.
 * Después de 10 tiradas, el jugador con más puntos es el ganador.
 *
 * En esta versión realizamos un top down
 *
 * Con métodos que solo utilizan datos recibidos mediante parámetros de entrada.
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


//------------ funciones para DRY --------------------------------------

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
    } else if (player1Points < player2Points) {
        IO.println("Ganador: " + player2);
    } else {
        IO.println("Empate a puntos");
    }
}

//------------------- PROGRAMA PRINCIPAL ---------------------------

void main() {

    // Inicializar los jugadores pidiendo el nombre de cada jugador
    String player1 = IO.readln("Player 1: ");
    String player2 = IO.readln("Player 2: ");

    // Inicializar los marcadores de puntuación de cada jugador
    int player1Points = 0;
    int player2Points = 0;

    final int NUM_RONDAS = 10;

    // Repetir para cada ronda de la partida de NUM_RONDAS
    for (int i = 1; i <= NUM_RONDAS; i++) {

        // Imprimir la ronda actual
        IO.println("Ronda " + i);

        // Lanzar los dados cada jugador en la ronda actual
        var player1Dice = rollPlayerDice(player1);
        var player2Dice = rollPlayerDice(player2);

        // Determinar que jugador ha ganado la ronda
        // (ha obtenido la tirada más alta)

        /**
         * Ahora, por un lado, imprimimos el ganador de la ronda
         */
        // imprimir el ganador de la ronda
        printRoundWinner(player1, player1Dice, player2, player2Dice);

        /**
         * Y por otro, actualizamos los marcadores
         */
        // y actualizar el marcador de puntos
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