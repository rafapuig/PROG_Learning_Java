/**
 * En un videojuego, los jugadores lanzan un dado.
 * El jugador que consigue la tirada más alta suma un punto.
 * Después de 10 tiradas, el jugador con más puntos es el ganador.
 */

/**
 * En este código vamos a hacer una transición
 * desde la versión sin arrays,
 * a una versión que en lugar de crear una variable
 * para cada jugador, su dado y sus puntos,
 * crea un array de jugadores, uno de dados y otro de puntos.
 *
 * Pero todavía no saca partido de la indexación de los array
 * que permite iterarlos.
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


//------------------- PROGRAMA PRINCIPAL ---------------------------

void main() {

    final int NUM_PLAYERS = 2;

    String[] players = new String[NUM_PLAYERS]; // String player1, player2;

    // Inicializar los jugadores pidiendo el nombre de cada jugador
    players[0] = IO.readln("Player 1: "); // player1 = IO.readln("Player 1: ");
    players[1] = IO.readln("Player 2: "); // player2 = IO.readln("Player 2: ");

    // Inicializar los marcadores de puntuación de cada jugador
    int[] playersPoints = new int[NUM_PLAYERS]; //int player1Points = 0; int player2Points = 0;

    final int NUM_RONDAS = 10;

    int[] playersDice = new int[NUM_PLAYERS]; // int player1Dice, player2Dice;

    // Repetir para cada ronda de la partida de NUM_RONDAS
    for (int round = 1; round <= NUM_RONDAS; round++) {

        // Imprimir la ronda actual
        IO.println("Ronda " + round);

        // Lanzar los dados cada jugador en la ronda actual
        IO.println("Turno de " + players[0]);
        IO.readln("Pulsa INTRO para lanzar el dado");
        playersDice[0] = rollDice();
        IO.println("Has sacado un " + playersDice[0]);

        IO.println("Turno de " + players[1]);
        IO.readln("Pulsa INTRO para lanzar el dado");
        playersDice[1] = rollDice();
        IO.println("Has sacado un " + playersDice[1]);


        //playersDice[0] = rollPlayerDice(players[0]); // player1Dice = rollPlayerDice(player1);
        //playersDice[1] = rollPlayerDice(players[1]); // player2Dice = rollPlayerDice(player2);

        // Determinar que jugador ha ganado la ronda
        // (ha obtenido la tirada más alta)
        // imprimir el ganador de la ronda y actualizar el marcador de puntos
        if (playersDice[0] > playersDice[1]) { // player1Dice > player2Dice
            IO.println("Gana la ronda " + players[0]); // player1
            playersPoints[0]++; // player1Points++;
        } else if (playersDice[0] < playersDice[1]) { // player1Dice < player2Dice
            IO.println("Gana la ronda " + players[1]); // player2
            playersPoints[1]++; // player2Points++;
        } else {
            IO.println("La ronda acaba en empate");
        }

        // Imprimir los marcadores de puntos de los jugadores
        IO.println();
        IO.println(players[0] + " tiene " + playersPoints[0] + " puntos");
        IO.println(players[1] + " tiene " + playersPoints[1] + " puntos");
        //printPlayerPoints(players[0], playersPoints[0]); // printPlayerPoints(player1, player1Points);
        //printPlayerPoints(players[1], playersPoints[1]); // printPlayerPoints(player2, player2Points);
        IO.println();
    }

    // Determinar el ganador final e imprimir el resultado final del juego
    if (playersPoints[0] > playersPoints[1]) { // player1Points > player2Points
        IO.println("Ganador: " + players[0]); // player1
    } else if (playersPoints[0] < playersPoints[1]) { // player1Points < player2Points
        IO.println("Ganador: " + players[1]); // player2
    } else {
        IO.println("Empate a puntos");
    }
}