/**
 * El ahorcado
 * <p>
 * Implementación usando la función charAt de los String
 * <p>
 * Solución inicial, con prácticamente toda la lógica dentro de `main`.
 * Guarda la frase que ve el jugador en `maskedText`
 * y la reconstruye al descubrir una letra.
 */

void main() {

    // Carácter que indica que una letra aún no ha sido descubierta
    final char MASKED_CHAR = '#';

    // Carácter que indica que una letra ha sido descubierta
    final char CLEAR_CHAR = ' ';

    // Carácter para sustituir por cada letra que aún no ha sido descubierta
    final char SUBSTITUTION_CHAR = '_';

    // Iniciar número de vidas
    int lives = 5;

    // Inicializar letras no encontradas
    String notInSecretTextLetters = "";

    // Inicializar letras usadas durante la partida
    String usedLetters = "";

    // Inicializar si la frase secreta ha sido adivinada
    boolean isSecretTextGuessed = false;

    // Pedir frase secreta al administrador
    final String secretText = IO.readln("📜 Dime la frase secreta a adivinar: ");

    // Inicializar la máscara
    String mask = "";
    for (int i = 0; i < secretText.length(); i++) {
        mask += secretText.charAt(i) == ' ' ? CLEAR_CHAR : MASKED_CHAR;
    }

    IO.print("💭️ ");
    // Imprimir la frase enmascarada (con espacios intermedios)
    for (int i = 0; i < secretText.length(); i++) {
        char current = secretText.charAt(i);
        if (i > 0) IO.print(" ");
        IO.print(mask.charAt(i) == MASKED_CHAR ? SUBSTITUTION_CHAR : current);
    }
    IO.println();

    // Bucle principal del juego
    do {
        // Pedir una letra al jugador
        String input = IO.readln("🔤 Dime una letra: ");
        char letter = Character.toLowerCase(input.charAt(0));

        // Comprobar si la letra ya ha sido usada o no
        boolean isLetterUsed = false;
        for (int i = 0; i < usedLetters.length(); i++) {
            if (letter == usedLetters.charAt(i)) {
                isLetterUsed = true;
                break;
            }
        }

        // Si la letra ya se ha dicho anteriormente
        if (isLetterUsed) {

            // Imprimir que ya ha sido usada anteriormente
            IO.println("❗La letra '" + letter + "' ya ha sido usada!");

            // Restar una vida al jugador
            lives--;

            // Imprimir que el jugador ha pedido una vida
            IO.println("🛟 Pierdes una vida!");

            // Sí se han acabado las vidas del jugador terminar el juego
            if (lives == 0) break;


        } else { // Si la letra no ha sido usada aún

            // Añadir la letra a la lista de letras usadas
            usedLetters += letter;

            // Buscar la letra en la frase secreta
            // contar cuantas coincidencias
            int matchCount = 0;
            for (int i = 0; i < secretText.length(); i++) {
                char current = Character.toLowerCase(secretText.charAt(i));
                if (current == letter) matchCount++;
            }

            // Si no se ha encontrado la letra en la frase secreta ni una vez
            if (matchCount == 0) {

                // Imprimir que no se ha encontrado la letra en la frase secreta
                IO.println("❌ No se ha encontrado la letra '" + letter + "' " +
                        "en la frase secreta");

                // Añadir la letra
                // a la lista de letras no encontradas en la frase secreta
                notInSecretTextLetters += letter;

                // quitar una vida al jugador
                lives--;

                // Imprimir que el jugador ha pedido una vida
                IO.println("👋🏼 Pierdes una vida!");

                // Sí se han acabado las vidas del jugador terminar el juego
                if (lives == 0) continue;

            } else { // Sí se ha encontrado la letra al menos una vez

                //Imprimir cuantas veces se ha encontrado la letra
                IO.println("👀 Se ha" + (matchCount > 1 ? "n" : "") +
                        " encontrado " +
                        (matchCount > 1 ? matchCount : "una") + " " +
                        Character.toUpperCase(letter) + (matchCount > 1 ? "'s" : ""));

                // Actualizar la máscara
                String newMask = "";
                for (int i = 0; i < secretText.length(); i++) {
                    char current = Character.toLowerCase(secretText.charAt(i));
                    // Descubrir la letra en la máscara
                    // Sustituir el '#' por el ' '
                    // si la letra se encuentra en esa posición en la palabra
                    if (current == letter) newMask += CLEAR_CHAR;
                    else newMask += mask.charAt(i);
                }
                mask = newMask;


                // Comprobar si ha adivinado la frase completa y actualizar
                boolean maskCleared = true;
                for (int i = 0; i < mask.length(); i++) {
                    // Si no es el carácter de máscara, seguimos con el siguiente
                    if (mask.charAt(i) != MASKED_CHAR) continue;
                    // Se ha encontrado un carácter de tipo máscara,
                    // luego la mascara no está totalmente despejada.
                    maskCleared = false;
                    break;
                }

                // La frase ha sido adivinada si la mascara está totalmente despejada
                isSecretTextGuessed = maskCleared;
            }

        }

        IO.print("💭️ ");
        // Imprimir la frase enmascarada (con espacios intermedios)
        for (int i = 0; i < secretText.length(); i++) {
            char current = secretText.charAt(i);
            if (i > 0) IO.print(" ");
            IO.print(mask.charAt(i) == MASKED_CHAR ? SUBSTITUTION_CHAR : current);
        }
        IO.println();

        // Si la frase ha sido adivinada, terminar
        if (isSecretTextGuessed) break; // termina el juego directamente

        // Imprimir letras que no están en la frase secreta
        IO.print("🔠 Letras que no están: ");
        for (int i = 0; i < notInSecretTextLetters.length(); i++) {
            if (i != 0) IO.print(", ");
            char current = notInSecretTextLetters.charAt(i);
            IO.print(Character.toUpperCase(current));
        }
        IO.println();

        // Imprimir vidas restantes
        IO.println("💗 Te queda" + (lives > 1 ? "n " : " ") + lives +
                " vida" + (lives > 1 ? "s" : ""));


    } while (lives > 0); // mientras el juego no tenga que finalizar

    // Fin del juego

    // Si el jugador ha descubierto la frase imprimir mensaje de ganador
    if (isSecretTextGuessed) {
        // Imprimir que el jugador ha adivinado la frase secreta
        IO.println("🎉 Has descubierto la frase secreta!!!");
    }

    // Imprimir que has perdido si se te acabaron las vidas
    if (lives == 0) IO.println("💀 Se te acabaron las vidas");
}
