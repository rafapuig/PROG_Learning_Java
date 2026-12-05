void main() {

    // Obtenemos una frase del usuario por consola
    String text = IO.readln("Introduce una frase: ");

    // Obtenemos un carácter por consola
    char letter = IO.readln("Introduce un carácter: ")
            .toLowerCase()
            .charAt(0);

    // Convertimos la frase a minúsculas para que
    // la comparación no distinga entre mayúsculas y minúsculas
    String lowerText = text.toLowerCase();

    int count = 0;
    for (int i = 0; i < lowerText.length(); i++) {
        if (lowerText.charAt(i) == letter) {
            count++;
        }
    }

    IO.println("Ocurrencias: " + count);
}
