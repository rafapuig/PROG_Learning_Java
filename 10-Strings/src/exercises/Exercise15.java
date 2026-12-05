void main() {

    final String text = IO.readln("Introduce una frase: ");

    int words = 0;
    boolean insideWord = false;

    for (int i = 0; i < text.length(); i++) {

        final char current = text.charAt(i);

        if(current == ' ') {
            insideWord = false;
            continue;
        }

        if(!insideWord) {
            words++;
            insideWord = true;
        }
    }

    IO.println("Número de palabras: " + words);
}
