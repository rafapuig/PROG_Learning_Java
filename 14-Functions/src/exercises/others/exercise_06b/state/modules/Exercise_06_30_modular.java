import exercises.others.exercise_06b.state.modules.MaskedTextHelper;
import org.jetbrains.annotations.NotNull;

import static exercises.others.exercise_06b.state.modules.IOHelper.printCharacters;
import static exercises.others.exercise_06b.state.modules.MaskedTextHelper.generateMask;
import static exercises.others.exercise_06b.state.modules.MaskedTextHelper.generateMaskedText;
import static exercises.others.exercise_06b.state.modules.StringHelper.contains;
import static exercises.others.exercise_06b.state.modules.StringHelper.matchesCount;

/**
 * El ahorcado
 * <p>
 * Implementación usando la función charAt de los String
 *
 * Modularización
 */


final int MAX_LIVES = 5;

// ----------------- ESTADO DEL JUEGO ------------------------------------------

int lives;

// Letras ya probadas que no se usan en la frase secreta
String notInSecretTextLetters;

// Letras ya probadas durante la partida (correctas o no)
String usedLetters;

// Frase secreta a adivinar antes de que se acaben las vidas
String secretText;

// Mascara de la frase secreta para generar la versión enmascarada
String mask;

// ------------------ PROGRAMA PRINCIPAL --------------------------------------

void main() {

    // Inicializar el juego a su estado inicial
    initGame();

    // Imprimir la frase enmascarada
    printMaskedText();

    // Inicializar si la frase secreta ha sido adivinada
    boolean isSecretTextGuessed = false;

    // Bucle principal del juego
    do {
        // Pedir una letra al jugador
        char letter = askForLetter();

        // Comprobar si la letra ya ha sido usada o no
        boolean isLetterUsed = checkLetterUsed(letter);

        // Si la letra ya se ha dicho anteriormente
        if (isLetterUsed) {

            // Imprimir que ya ha sido usada anteriormente
            printUsedLetter(letter);

            // El jugador pierde una vida
            lostLife();

            // Sí se han acabado las vidas del jugador terminar el juego
            if (!hasLives()) break;

        } else { // Si la letra no ha sido usada aún

            // Añadir la letra a la lista de letras usadas
            addToUsedLetters(letter);

            // Buscar la letra en la frase secreta
            // contar cuantas coincidencias
            int matchCount = matchesCountInSecretText(letter);

            // Si no se ha encontrado la letra en la frase secreta ni una vez
            if (matchCount == 0) {

                // Imprimir que no se ha encontrado la letra en la frase secreta
                printLetterNotFoundInSecretText(letter);

                // Añadir la letra
                // a la lista de letras no encontradas en la frase secreta
                addToNotInSecretLetters(letter);

                // El jugador pierde una vida
                lostLife();

                // Sí se han acabado las vidas del jugador terminar el juego
                if (!hasLives()) continue;

            } else { // Sí se ha encontrado la letra al menos una vez

                //Imprimir cuantas veces se ha encontrado la letra
                printTimesLetterFound(matchCount, letter);

                // Actualizar la máscara
                updateMask(letter);

                // Comprobar si ha adivinado la frase completa
                // La frase ha sido adivinada si la mascara está totalmente despejada
                isSecretTextGuessed = checkMaskCleared();
            }

        }

        // Imprimir la frase enmascarada
        printMaskedText();

        // Si la frase ha sido adivinada, terminar
        if (isSecretTextGuessed) break; // termina el juego directamente

        // Imprimir letras que no están en la frase secreta (ya no pasa notInSecretTextLetters)
        printNotInSecretTextLetters();

        // Imprimir vidas restantes (ya no necesita pasar lives)
        printRemainingLives();


    } while (hasLives()); // mientras el juego no tenga que finalizar

    // Fin del juego
    endGame(isSecretTextGuessed);
}


char askForLetter() {
    return Character.toLowerCase(readLetter());
}


void lostLife() {
    // Restar una vida al jugador
    loseALife();

    // Imprimir que el jugador ha pedido una vida
    printLostLife();
}


void initGame() {
    // Iniciar número de vidas
    initLives();

    // Inicializar letras no encontradas
    initNotInSecretTextLetters();

    // Inicializar letras usadas durante la partida
    initUsedLetters();

    // Pedir frase secreta al administrador
    initSecretText();

    // Inicializar la máscara
    initMask();
}


void endGame(boolean isSecretTextGuessed) {
    // Si el jugador ha descubierto la frase imprimir mensaje de ganador
    if (isSecretTextGuessed) {
        // Imprimir que el jugador ha adivinado la frase secreta
        printSecretTextGuessed();
    }

    // Imprimir que has perdido si se te acabaron las vidas
    if (!hasLives()) printNoLivesLeft();
}


//----------------------- INICIALIZACIONES -----------------------------

void initLives() {
    lives = MAX_LIVES;
}

void initNotInSecretTextLetters() {
    notInSecretTextLetters = "";
}

void initUsedLetters() {
    usedLetters = "";
}

void initSecretText() {
    secretText = readSecretText();
}

void initMask() {
    mask = createMask();
}



// ----------------- NOT IN SECRET TEXT STATE -----------------------------


String append(String text, char letter) {
    return text + letter;
}

void addToNotInSecretLetters(char letter) {
    notInSecretTextLetters = append(notInSecretTextLetters, letter);
}

void addToUsedLetters(char letter) {
    usedLetters = append(usedLetters, letter);
}

// ----------------- LIVES STATE --------------------------------------------

void loseALife() {
    lives--;
}

boolean hasLives() {
    return lives > 0;
}


//-------------------- MENSAJES SALIDA -------------------------------

void printUsedLetter(char letter) {
    IO.println("❗La letra '" + letter + "' ya ha sido usada!");
}

void printLetterNotFoundInSecretText(char letter) {
    IO.println("❌ No se ha encontrado la letra '" + letter + "' " +
            "en la frase secreta");
}


void printLostLife() {
    IO.println("👋🏼 Pierdes una vida!");
}


void printTimesLetterFound(int matchCount, char letter) {
    IO.println("👀 Se ha" + (matchCount > 1 ? "n" : "") +
            " encontrado " +
            (matchCount > 1 ? matchCount : "una") + " " +
            Character.toUpperCase(letter) + (matchCount > 1 ? "'s" : ""));
}


/**
 * Ahora está acoplada con la variable de estado lives
 */
void printRemainingLives() {
    IO.println("💗 Te queda" + (lives > 1 ? "n " : " ") + lives +
            " vida" + (lives > 1 ? "s" : ""));
}


void printSecretTextGuessed() {
    IO.println("🎉 Has descubierto la frase secreta!!!");
}


void printNoLivesLeft() {
    IO.println("💀 Se te acabaron las vidas");
}


//----------- ENTRADA DEL USUARIO ------------------------------------


String readSecretText() {
    do {
        String input = IO.readln("📜 Dime la frase secreta a adivinar: ");

        if (input == null || input.length() == 0) {
            IO.println("No has introducido nada");
            continue;
        }
        return input;

    } while (true);
}


char readLetter() {
    do {
        String input = IO.readln("🔤 Dime una letra: ");

        if (input.isEmpty()) {
            IO.println("Introduce una letra!");
            continue;
        }

        if (input.length() > 1) {
            IO.println("Introduce una sola letra!");
            continue;
        }
        // Llegados aquí la entrada tiene una sola letra
        return input.charAt(0);

    } while (true);
}


/**
 * Cuenta cuantas veces aparece una letra en la frase secreta
 * @param letter
 * @return
 */
int matchesCountInSecretText(char letter) {
    return matchesCount(secretText, letter, false);
}



// ---------------------------------------------------------------------------------

String createMask() {
    return generateMask(secretText);
}


/**
 * Actualizar la máscara desvelando la letra en las posiciones en las que
 * la letra se encuentra en la palabra secreta *
 * @param letter
 * @return
 */
@NotNull
void updateMask(char letter) {
    mask = MaskedTextHelper.updateMask(mask, secretText, letter);
}



/**
 * Comprueba si el carácter letter está en la String usedLetters
 * porque ya ha sido utilizado por el jugador anteriormente
 *
 * @param letter      letra a comprobar si esta en usedLetters
 * @return si está o no la letra
 */
boolean checkLetterUsed(char letter) {
    return contains(usedLetters, letter);
}


/**
 * Comprobar si la máscara está totalmente despejada
 *
 * @return si la máscara está totalmente despejada
 */
boolean checkMaskCleared() {
    return MaskedTextHelper.checkMaskCleared(mask);
}


/**
 * Imprime la frase contenida en text de forma enmascarada utilizando la máscara
 * y los caracteres de sustitución y de enmascaramiento
 *
 * @param text   texto a enmascarar
 * @param mask   máscara de enmascaramiento
 * @param spaced flag que indica si se deben intercalar espacios entre letras
 */
void printMaskedText(
        String text, String mask, boolean spaced) {
    IO.print("💭️ ");

    String maskedText = generateMaskedText(text, mask);

    if (!spaced) {
        IO.println(maskedText);
    } else {
        printCharacters(maskedText, " ");
    }
}

void printMaskedText(boolean spaced) {
    IO.print("💭️ ");

    String maskedText = generateMaskedText(secretText, mask);

    if (!spaced) {
        IO.println(maskedText);
    } else {
        printCharacters(maskedText, " ");
    }
}

void printMaskedText() {
    printMaskedText(true);
}


/**
 * Imprime las letras que no están en la frase secreta
 * y han sido utilizadas por el jugador
 */
void printNotInSecretTextLetters() {
    IO.print("🔠 Letras que no están: ");
    printCharacters(notInSecretTextLetters.toUpperCase(), ", ");
}