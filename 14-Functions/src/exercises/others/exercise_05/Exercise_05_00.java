/**
 * En un videojuego, los jugadores lanzan un dado.
 * El jugador que consigue la tirada más alta suma un punto.
 * Después de 10 tiradas, el jugador con más puntos es el ganador.
 */

/**
 * 1) Escribe una función con nombre random que acepte dos números,
 * que serán el valor más alto y el más bajo
 * que puede generarse de manera aleatoria
 * (los límites inclusivos del intervalo)
 */

/**
 * 2) Escribe una función con nombre rollDice
 * que devuelve un número aleatorio entre 1 y 6.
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

    // Inicializar los jugadores pidiendo el nombre de cada jugador
    String player1 = IO.readln("Player 1: ");
    String player2 = IO.readln("Player 2: ");

    // Inicializar los marcadores de puntuación de cada jugador
    int player1Points = 0;
    int player2Points = 0;

    final int NUM_RONDAS = 10;

    // Repetir para cada ronda de la partida de NUM_RONDAS
    for (int round = 1; round <= NUM_RONDAS; round++) {

        // Imprimir la ronda actual
        IO.println("Ronda " + round);

        // Lanzar los dados cada jugador en la ronda actual
        int player1Dice;
        int player2Dice;

        /**
         * Como vemos el mismo código se repite dos veces
         * Una vez por cada jugador
         * Violamos el principio DRY
         */
        IO.println("Turno de " + player1);
        IO.readln("Pulsa INTRO para lanzar el dado");
        player1Dice = rollDice();
        IO.println("Has sacado un " + player1Dice);

        IO.println("Turno de " + player2);
        IO.readln("Pulsa INTRO para lanzar el dado");
        player2Dice = rollDice();
        IO.println("Has sacado un " + player2Dice);


        // Determinar que jugador ha ganado la ronda
        // (ha obtenido la tirada más alta)
        // imprimir el ganador de la ronda y actualizar el marcador de puntos
        if (player1Dice > player2Dice) {
            IO.println("Gana la ronda " + player1);
            player1Points++;
        } else if (player1Dice < player2Dice) {
            IO.println("Gana la ronda " + player2);
            player2Points++;
        } else {
            IO.println("La ronda acaba en empate");
        }

        // Imprimir los marcadores de puntos de los jugadores
        IO.println();
        /**
         * Aquí también tenemos código que se repite para cada jugador
         * (violamos el DRY don't repeat yourself)
         */
        IO.println(player1 + " tiene " + player1Points + " puntos");
        IO.println(player2 + " tiene " + player2Points + " puntos");
        IO.println();
    }

    // Determinar el ganador final e imprimir el resultado final del juego
    if (player1Points > player2Points) {
        IO.println("Ganador: " + player1);
    } else if (player1Points < player2Points) {
        IO.println("Ganador: " + player2);
    } else {
        IO.println("Empate a puntos");
    }
}