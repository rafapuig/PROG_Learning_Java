/**
 * En un videojuego, los jugadores lanzan un dado.
 * El jugador que consigue la tirada más alta suma un punto.
 * Después de 10 tiradas, el jugador con más puntos es el ganador.
 */

/**
 * Diseño Modular
 * <p>
 * Las funciones de utilidad general están en un módulo distinto Helpers
 * <p>
 * dentro del subpaquete helpers
 */

import java.lang.reflect.Array;
import java.util.Arrays;

import static exercises.others.exercise_05.arrays.helpers.Helpers.indexOfMax;
import static exercises.others.exercise_05.arrays.helpers.Helpers.random;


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
 *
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
 *
 * @param playerInfo información del jugador
 */
void printPlayerPoints(PlayerInfo playerInfo) {
    IO.println(playerInfo.player + " tiene " + playerInfo.points + " puntos");
}

/**
 * Determina que jugador ha sido el vencedor
 * a partir de sus puntuaciones
 *
 * @param scores array de puntuaciones de cada jugador
 * @return el índice de posición del jugador considerado como ganador o -1 si empate
 */
int findWinnerBy(final int[] scores) {
    return indexOfMax(scores, true);
}

@FunctionalInterface
interface Mapper<T, R> {
    R map(T value);
}

/*<R> int findWinnerBy(final PlayerInfo[] playerInfos, Mapper<PlayerInfo, R> mapper) {
    R elem = mapper.map(playerInfos[0]);
    R[] elems = (R[]) Array.newInstance(elem.getClass(), playerInfos.length);
    for (int i = 0; i < playerInfos.length; i++) {
        elems[i] = mapper.map(playerInfos[i]);
    }
    return findWinnerBy(elems);
}*/

int findWinnerBy(final PlayerInfo[] playerInfos, Mapper<PlayerInfo, Integer> mapper) {
    Integer elem = mapper.map(playerInfos[0]);
    //Integer[] elems = (Integer[]) Array.newInstance(elem.getClass(), playerInfos.length);
    int[] elems = new int[playerInfos.length];
    for (int i = 0; i < playerInfos.length; i++) {
        elems[i] = mapper.map(playerInfos[i]);
    }
    return findWinnerBy(elems);
}

/**
 * Aquí hay duplicación de código, pero para resolverlo hay
 * que usar funciones de orden superior (programación funcional)
 */

int findWinnerByPoints(final PlayerInfo[] playerInfos) {
    int[] points = new int[playerInfos.length];
    for (int i = 0; i < playerInfos.length; i++) {
        points[i] = playerInfos[i].points;
    }
    return findWinnerBy(points);
}

int findWinnerByDice(final PlayerInfo[] playerInfos) {
    int[] dices = new int[playerInfos.length];
    for (int i = 0; i < playerInfos.length; i++) {
        dices[i] = playerInfos[i].dice;
    }
    return findWinnerBy(dices);
}


// --------- ESTADO del programa (variables globales) --------------

/**
 * Variables "globales"
 * Mantienen el estado general / global del programa
 */

record PlayerInfo(String player, int points, int dice) {

    PlayerInfo withPoints(int points) {
        return new PlayerInfo(player, points, dice);
    }

    PlayerInfo withDice(int dice) {
        return new PlayerInfo(player, points, dice);
    }
}

final int NUM_PLAYERS = 2;

//Jugadores

final PlayerInfo[] playersInfo = new PlayerInfo[NUM_PLAYERS];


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
        String playerName = IO.readln("Player " + (i + 1) + ": ");
        playersInfo[i] = new PlayerInfo(playerName, 0, 0);
    }
}


/**
 * playRound modifica el estado global del programa,
 * modifica el array global: playersDice
 */
void playRound(int round) {
    IO.println("Ronda " + round);
    for (int i = 0; i < NUM_PLAYERS; i++) {
        int dice = rollPlayerDice(playersInfo[i].player);
        playersInfo[i] = playersInfo[i].withDice(dice);
    }
}


int determineRoundWinner() {
    return findWinnerBy(
            playersInfo,
            new Mapper<PlayerInfo, Integer>() {
                @Override
                public Integer map(PlayerInfo value) {
                    return value.dice;
                }
            });
}


void printRoundWinner(int roundWinner) {
    if (roundWinner == -1) {
        IO.println("La ronda acaba en empate");
    } else {
        IO.println("Gana la ronda " + playersInfo[roundWinner].player);
    }
}


/**
 * UpdateScores modifica el estado global del programa,
 * modifica el array global: playerPoints
 */
void updateScores(int roundWinner) {
    if (roundWinner != -1) {
        PlayerInfo winner = playersInfo[roundWinner];
        playersInfo[roundWinner] = winner.withPoints(winner.points + 1);
    }
}


void printPlayersScore() {
    IO.println();
    for (int i = 0; i < NUM_PLAYERS; i++) {
        /** Concentrado en un solo argumento */
        printPlayerPoints(playersInfo[i]);
    }
    IO.println();
}


int determineFinalWinner() {
    return findWinnerBy(playersInfo, playerInfo -> playerInfo.points);
}


void printFinalWinner() {
    int winner = determineFinalWinner();

    if (winner == -1) {
        IO.println("Empate a puntos");
    } else {
        IO.println("Ganador: " + playersInfo[winner].player);
    }
}



