void main() {
    String sentence = IO.readln("Introduce una frase: ");

    int vowelsCount = 0;
    int consonantsCount = 0;
    for (int i = 0; i < sentence.length(); i++) {
        // Carácter i-esimo de la cadena en minúsculas
        char letter = Character.toLowerCase(sentence.charAt(i));

        if (Character.isLetter(letter)) {
            if (letter == 'a' || letter == 'e'
                || letter == 'i' || letter == 'o'
                || letter == 'u') {
                vowelsCount++;
            } else { // Si es una letra y no es una vocal es una consonante
                consonantsCount++;
            }
        }
    }
    IO.println("Vocales: " + vowelsCount);
    IO.println("Consonantes: " + consonantsCount);
}