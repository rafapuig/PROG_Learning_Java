void main() {

    String text = IO.readln("Introduce una frase: ");

    int vowelsCount = 0;
    int consonantsCount = 0;

    for (int i = 0; i < text.length(); i++) {
        // Carácter i-esimo de la cadena en minúsculas
        char current = Character.toLowerCase(text.charAt(i));

        if (Character.isLetter(current)) {
            if (current == 'a' || current == 'e'
                || current == 'i' || current == 'o'
                || current == 'u') {
                vowelsCount++;
            } else { // Si es una letra y no es una vocal es una consonante
                consonantsCount++;
            }
        }
    }
    IO.println("Vocales: " + vowelsCount);
    IO.println("Consonantes: " + consonantsCount);
}