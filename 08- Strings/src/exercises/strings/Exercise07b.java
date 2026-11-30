void main() {
    String sentence = IO.readln("Introduce una frase: ");
    String input = IO.readln("Introduce el carácter a sustituir: ");

    char charToReplace = input.charAt(0);

    input = IO.readln("Introduce el carácter sustituto: ");
    char charForReplace = input.charAt(0);

    // Forma 2
    StringBuilder result = new StringBuilder(sentence);
    for (int i = 0; i < sentence.length(); i++) {
        if(sentence.charAt(i) == charToReplace) {
            result.setCharAt(i, charForReplace);
        }
    }
    IO.println(result.toString());
}
