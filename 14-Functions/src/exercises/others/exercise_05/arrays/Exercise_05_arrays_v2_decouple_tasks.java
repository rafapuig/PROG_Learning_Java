/**
 * En un videojuego, los jugadores lanzan un dado.
 * El jugador que consigue la tirada más alta suma un punto.
 * Después de 10 tiradas, el jugador con más puntos es el ganador.
 */

/** Al utilizar arrays,
 * podemos usar un bucle que itera cada elemento del array (jugador, dado, puntos)
 * en lugar de repetir el código para cada jugador
 *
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


int rollPlayerDice(String player) {
    IO.println("Turno de " + player);
    IO.readln("Pulsa INTRO para lanzar el dado");
    var dice = rollDice();
    IO.println("Has sacado un " + dice);
    return dice;
}


void printPlayerPoints(String player, int points) {
    IO.println(player + " tiene " + points + " puntos");
}


void main() {

    final int NUM_PLAYERS = 2;

    String[] players = new String[NUM_PLAYERS];

    // Inicializar los jugadores pidiendo el nombre de cada jugador
    for (int i = 0; i < NUM_PLAYERS; i++) {
        players[i] = IO.readln("Player " + (i + 1) + ": ");
    }

    int[] playersPoints = new int[NUM_PLAYERS];

    final int NUM_RONDAS = 10;

    int[] playersDice = new int[NUM_PLAYERS];

    // Repetir para cada ronda de la partida de NUM_RONDAS
    for (int ronda = 1; ronda <= NUM_RONDAS; ronda++) {

        // Imprimir la ronda actual
        IO.println("Ronda " + ronda);

        // Lanzar los dados cada jugador en la ronda actual
        for (int i = 0; i < NUM_PLAYERS ; i++) {
            IO.println("Turno de " + players[i]);
            IO.readln("Pulsa INTRO para lanzar el dado");
            playersDice[i] = rollDice();
            IO.println("Has sacado un " + playersDice[i]);
        }

        /**
         * Desacoplamos las 3 tareas que se estaban realizando conjuntamente
         */

        // 1) Determinar el ganador de la ronda
        int roundWinner = -1; // No hay ganador -1
        if (playersDice[0] > playersDice[1]) {
            roundWinner = 0;
        } else if (playersDice[0] < playersDice[1]) {
            roundWinner = 1;
        }

        // 2) Imprimir el ganador de la ronda
        if (roundWinner == -1) {
            IO.println("La ronda acaba en empate");
        } else {
            IO.println("Gana la ronda " + players[roundWinner]);
        }

        // 3) y actualizar los marcadores
        if (roundWinner != -1) {
            playersPoints[roundWinner]++;
        }

        // Imprimir los marcadores de puntos de los jugadores
        IO.println();
        for (int i = 0; i < NUM_PLAYERS; i++) {
            IO.println(players[i] + " tiene " + playersPoints[i] + " puntos");
            //printPlayerPoints(players[i], playersPoints[i]);
        }
        IO.println();
    }

    /**
     * Desacoplamos las 2 tareas que se estaban realizando conjuntamente
     */

    // 1) Determinar el ganador final del juego
    /**
     * Se repite el código que determina el ganador de la ronda
     * (solo que aquí se utilizan los puntos en lugar de los dados)
     */
    int winner = -1;
    if (playersPoints[0] > playersPoints[1]) {
        winner = 0;
    } else if (playersPoints[0] < playersPoints[1]) {
        winner = 1;
    }

    // 2) Imprimir el ganador
    if (winner == -1) {
        IO.println("Empate a puntos");
    } else {
        IO.println("Ganador: " + players[winner]);
    }

}