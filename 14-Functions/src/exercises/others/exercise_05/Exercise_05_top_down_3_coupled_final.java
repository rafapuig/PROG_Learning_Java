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
 * 1) Vamos a eliminar los parámetros de las funciones
 * que pueden obtener los valores directamente de las variables globales.
 *
 * Esto las convierte en funciones acopladas --> a las variables globales que usen
 * (Estaremos aumentando el acoplamiento)
 *
 * 2) Vamos a crear nuevas funciones que modifican variables globales
 * para reducir la duplicación de código (principio DRY)
 *
 */

int random(int minInclusive, int maxInclusive) {
    return (int) (Math.random() * (maxInclusive + 1 - minInclusive)) + minInclusive;
}

/**
 * 6 es el número cantidad posible de resultados diferentes
 * 1 es el primer valor y más bajo posible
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
int player1Dice;
int player2Dice;

//------------------- PROGRAMA PRINCIPAL ---------------------------

void main() {

    // Inicializar los jugadores pidiendo el nombre de cada jugador
    initPlayers();

    final int NUM_RONDAS = 10;

    for (int round = 1; round <= NUM_RONDAS; round++) {

        // Lanzar los dados cada jugador en la ronda actual
        playRound(round);

        // Imprimir el ganador de la ronda
        printRoundWinner();

        // Actualizar los marcadores
        updateScores();

        // Imprimir los marcadores de puntos de los jugadores
        printPlayersScore();
    }

    // Imprimir el ganador final
    printFinalWinner();
}

//---------------------- METODOS ACOPLADOS ------------------

/**
 * Los métodos acoplados con las variables "globales"
 * van después de la función main
 */

/**
 * Ahora ya puedo extraer un método que actualice los nombres de los players
 *
 * Inicializa los nombres de los jugadores
 */
void initPlayers() {
    player1 = IO.readln("Player 1: ");
    player2 = IO.readln("Player 2: ");
}

/**
 * Ahora ya puedo extraer un método que actualice los dados de los jugadores
 *
 * Jugar una ronda
 * @param round número de ronda jugada
 */
void playRound(int round) {
    IO.println("Ronda " + round);
    player1Dice = rollPlayerDice(player1);
    player2Dice = rollPlayerDice(player2);
}

/**
 * Ahora ya puedo extraer un método que actualice los player points fuera de main
 *
 * Actualizar marcadores de puntuación de los jugadores
 */
void updateScores() {
    if (player1Dice > player2Dice) {
        player1Points++;
    } else if (player1Dice < player2Dice) {
        player2Points++;
    }
}


/* Los métodos siguientes no actualizan nigun valor,
pero leen el valor de las variables globales,
es decir, consultan el estado del programa */

/**
 * Imprimir el ganador de una ronda
 *
 * (ya no necesita parámetros!
 * Obtiene la información accediendo a las variables globales)
 */
void printRoundWinner() {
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
 * (ya no necesita parámetros!
 * Obtiene la información accediendo a las variables globales)
 */
 void printPlayersScore() {
    IO.println();
    printPlayerPoints(player1, player1Points);
    printPlayerPoints(player2, player2Points);
    IO.println();
}


/**
 * Imprimir el ganador final del juego
 *
 * (ya no necesita parámetros!
 * Obtiene la información accediendo a las variables globales)
 */
 void printFinalWinner() {
    if (player1Points > player2Points) {
        IO.println("Ganador: " + player1);
    } else if (player1Points < player2Points)  {
        IO.println("Ganador: " + player2);
    } else {
        IO.println("Empate a puntos");
    }
}