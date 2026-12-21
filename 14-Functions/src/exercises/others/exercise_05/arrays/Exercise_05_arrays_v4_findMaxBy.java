/**
 * En un videojuego, los jugadores lanzan un dado.
 * El jugador que consigue la tirada más alta suma un punto.
 * Después de 10 tiradas, el jugador con más puntos es el ganador.
 */

/** En esta versión
 * utilizamos una búsqueda de la posición del valor máximo no repetido
 * en un array de valores.
 *
 * Lo usamos para reimplementar la función findWinnerBy.
 *
 * ya que de lo que se trata es de encontrar la posición del máximo
 * (tirada de dado, puntos) sin que haya empates,
 * es decir, que sea el máximo y sea único (no se repita)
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





//------ funciones de utilidad general -----------------------------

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


//------------ funciones para DRY --------------------------------------

/**
 * Determina que jugador ha sido el vencedor
 * a partir de sus puntuaciones
 * @param scores array de puntuaciones de cada jugador
 * @return el índice de posición del jugador considerado como ganador o -1 si empate
 */
int findWinnerBy(final int[] scores) {
    // Delegar en la función indexOfMax
    return indexOfMax(scores, true);
}


//------------------- PROGRAMA PRINCIPAL ---------------------------

void main() {

    final int NUM_PLAYERS = 2;

    String[] players = new String[NUM_PLAYERS];

    // Inicializar los jugadores pidiendo el nombre de cada jugador
    for (int i = 0; i < NUM_PLAYERS; i++) {
        players[i] = IO.readln("Player " + (i + 1) + ": ");
    }

    // Inicializar los marcadores de puntuación de cada jugador
    int[] playersPoints = new int[NUM_PLAYERS];

    final int NUM_RONDAS = 10;

    int[] playersDice = new int[NUM_PLAYERS];

    // Repetir para cada ronda de la partida de NUM_RONDAS
    for (int ronda = 1; ronda <= NUM_RONDAS; ronda++) {

        // Imprimir la ronda actual
        IO.println("Ronda " + ronda);

        // Lanzar los dados cada jugador en la ronda actual
        for (int i = 0; i < NUM_PLAYERS; i++) {
            IO.println("Turno de " + players[i]);
            IO.readln("Pulsa INTRO para lanzar el dado");
            playersDice[i] = rollDice();
            IO.println("Has sacado un " + playersDice[i]);
        }

        // Determinar el ganador de la ronda
        int roundWinner = findWinnerBy(playersDice);

        // Imprimir el ganador de la ronda
        if (roundWinner == -1) {
            IO.println("La ronda acaba en empate");
        } else {
            IO.println("Gana la ronda " + players[roundWinner]);
        }

        // y actualizar los marcadores
        if(roundWinner != -1) {
            playersPoints[roundWinner]++;
        }

        // Imprimir los marcadores de puntos de los jugadores
        IO.println();
        for (int i = 0; i < NUM_PLAYERS; i++) {
            IO.println(players[i] + " tiene " + playersPoints[i] + " puntos");
        }
        IO.println();
    }

    // Determinar el ganador final del juego
    int winner = findWinnerBy(playersPoints);

    // Imprimir el ganador
    if (winner == -1) {
        IO.println("Empate a puntos");
    } else {
        IO.println("Ganador: " + players[winner]);
    }

}