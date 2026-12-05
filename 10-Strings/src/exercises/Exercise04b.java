void main() {

    String text = IO.readln("Introduce una frase: ")
            .toLowerCase();

    int vowelsCount = 0;
    int consonantsCount = 0;

    for (int i = 0; i < text.length(); i++) {

        // Carácter i-esimo de la cadena en minúsculas
        char current = text.charAt(i);

        // Si se encuentra en esta cadena de vocales el carácter current
        if ("aeiouáéíóúü".indexOf(current) >= 0) {
            vowelsCount++;
        } else if ((current >= 'a' && current <= 'z' || current == 'ñ')) { // Si es una letra y no es una vocal es una consonante
            consonantsCount++;
        }

    }
    IO.println("Vocales: " + vowelsCount);
    IO.println("Consonantes: " + consonantsCount);
}