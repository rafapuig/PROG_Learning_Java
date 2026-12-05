void main() {

    String text = IO.readln("Introduce una frase: ");

    int vowels = 0;
    int consonants = 0;

    for (int i = 0; i < text.length(); i++) {

        // Carácter i-esimo de la cadena en minúsculas
        char current = Character.toLowerCase(text.charAt(i));

        if (Character.isLetter(current)) {
            if ("aeiouáéíóúü".indexOf(current) >= 0) {
                vowels++;
            } else { // Si es una letra y no es una vocal es una consonante
                consonants++;
            }
        }
    }
    IO.println("Vocales: " + vowels);
    IO.println("Consonantes: " + consonants);
}