/**
 * En un videojuego, los jugadores lanzan un dado.
 * El jugador que consigue la tirada más alta suma un punto.
 * Después de 10 tiradas, el jugador con más puntos es el ganador.
 */

/**
 * Realizar una refactorización a un diseño top-down
 *
 * Desde mayor grado de abstracción de detalle (tareas de alto nivel de abstracción) top
 * hasta mayor detalle (tareas de bajo nivel de abstracción) down
 *
 * Prácticamente se corresponde con crear un método
 * por cada comentario que explicaba qué hacían un grupo de instrucciones
 * (auto-documentación del código como consecuencia del top-down)
 *
 */

//------ funciones de utilidad general -----------------------------

int random(int minInclusive, int maxInclusive) {

    // En un rango inclusivo la cantidad de casos posibles es max - min + 1
    int rangeSize = (maxInclusive - minInclusive) + 1;

    // Multiplicar por el rango como factor de escala
    // y sumar el mínimo para desplazar
    return (int) (Math.random() * rangeSize) + minInclusive;
}

/**
 * Buscar en un array de valores la posicion del valor máximo
 * que no esté repetido (si está repetido no se considera un máximo)
 * @param values array de valores donde buscar el valor máximo no repetido
 * @return el índice del elemento que guarda el máximo no repetido o -1 si está repetido
 */
int indexOfMaxWithoutRepetition(final int[] values) {

    int max = Integer.MIN_VALUE;
    int posicion = -1;

    for (int i = 0; i < values.length; i++) {

        // Si el elemento i-esimo no es mayor que el máximo
        // continuamos con el elemento siguiente
        if (values[i] <= max) continue;

        // Pero si es mayor que el maximo vamos a ver si se repite
        // desde la posición siguiente al i-esimo hasta el final del array
        int contador = 0; // Vamos a contar cuantas veces aparece ese valor máximo
        for (int j = i + 1; j < values.length; j++) {
            if (values[j] == values[i]) contador++;
        }

        // Si solamente aparece una vez
        if (contador == 1) {
            max = values[i]; // Lo consideramos como nuevo máximo único
            posicion = i; // y asignamos la posicion donde lo hemos encontrado
        }

    }
    return posicion;
}


/**
 * Buscar en un array de valores la posicion del valor máximo
 * puede estar repetido, en ese caso se considera la primera vez
 * que aparece
 * @param values array de valores donde buscar el valor máximo
 * @return el índice del elemento que guarda el máximo o -1 si está vacío
 */
int indexOfMaxWithRepetition(final int[] values) {
    int position = -1;
    int max = Integer.MIN_VALUE;

    for (int i = 0; i < values.length; i++) {
        if (values[i] > max) {
            max = values[i];
            position = i;
        }
    }
    return position;
}

/**
 * Buscar en un array de valores la posicion del valor máximo
 * puede estar o no repetido según se indique
 * @param values array de valores donde buscar el valor máximo
 * @param withoutRepetition indicar si consideramos que no debe estar repetido
 * @return el índice del elemento que guarda el máximo o -1
 */
int indexOfMax(final int[] values, boolean withoutRepetition) {
    return withoutRepetition ?
            indexOfMaxWithoutRepetition(values) :
            indexOfMaxWithRepetition(values);
}





//---- funciones desacopladas (no dependen del estado) ----------------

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

/**
 * Determina que jugador ha sido el vencedor
 * a partir de sus puntuaciones
 * @param scores array de puntuaciones de cada jugador
 * @return el índice de posición del jugador considerado como ganador o -1 si empate
 */
int findWinnerBy(final int[] scores) {
    return indexOfMax(scores, true);
}


// --------- ESTADO del programa (variables globales) --------------
/**
 * Variables "globales"
 * Mantienen el estado general / global del programa
 */
final int NUM_PLAYERS = 2;

// Nombres de los jugadores
final String[] players = new String[NUM_PLAYERS];

// Puntos de los jugadores
final int[] playersPoints = new int[NUM_PLAYERS];

// Dados de los jugadores
final int[] playersDice = new int[NUM_PLAYERS];


//------------------- PROGRAMA PRINCIPAL ---------------------------

void main() {

    // Inicializar los jugadores pidiendo el nombre de cada jugador
    initPlayers();

    final int NUM_RONDAS = 10;

    // Repetir para cada ronda de la partida de NUM_RONDAS
    for (int round = 1; round <= NUM_RONDAS; round++) {

        // Lanzar los dados cada jugador en la ronda actual
        playRound(round);

        // Determinar el ganador de la ronda
        int roundWinner = determineRoundWinner();

        // Imprimir el ganador de la ronda
        printRoundWinner(roundWinner);

        // Actualizar los marcadores
        updateScores(roundWinner);

        // Imprimir los marcadores de puntos de los jugadores
        printPlayersScore();
    }

    // Imprimir el ganador final
    printFinalWinner();
}


// Todas estas funciones dependen de las variables globales (están acopladas)

/**
 * initPlayers modifica el estado global del programa,
 * modifica el array global: players
 */
void initPlayers() {
    for (int i = 0; i < NUM_PLAYERS; i++) {
        players[i] = IO.readln("Player " + (i + 1) + ": ");
    }
}


/**
 * playRound modifica el estado global del programa,
 * modifica el array global: playersDice
 */
void playRound(int round) {
    IO.println("Ronda " + round);
    for (int i = 0; i < NUM_PLAYERS; i++) {
        playersDice[i] = rollPlayerDice(players[i]);
    }
}


int determineRoundWinner() {
    return findWinnerBy(playersDice);
}


void printRoundWinner(int roundWinner) {
    if (roundWinner == -1) {
        IO.println("La ronda acaba en empate");
    } else {
        IO.println("Gana la ronda " + players[roundWinner]);
    }
}


/**
 * UpdateScores modifica el estado global del programa,
 * modifica el array global: playerPoints
 */
void updateScores(int roundWinner) {
    if (roundWinner != -1) playersPoints[roundWinner]++;
}


void printPlayersScore() {
    IO.println();
    for (int i = 0; i < NUM_PLAYERS; i++) {
        printPlayerPoints(players[i], playersPoints[i]);
    }
    IO.println();
}


int determineFinalWinner() {
    return findWinnerBy(playersPoints);
}


void printFinalWinner() {
    int winner = determineFinalWinner();

    if (winner == -1) {
        IO.println("Empate a puntos");
    } else {
        IO.println("Ganador: " + players[winner]);
    }
}



