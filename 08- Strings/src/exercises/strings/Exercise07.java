void main() {

    String sentence = IO.readln("Introduce una frase: ");
    String input = IO.readln("Introduce el carácter a sustituir: ");

    char charToReplace = input.charAt(0);

    input = IO.readln("Introduce el carácter sustituto: ");
    char charForReplace = input.charAt(0);

    // Primera forma
    String result = sentence.replace(charToReplace, charForReplace);
    IO.println(result);

    // Forma sin replace
    result = "";
    for (int i = 0; i < sentence.length(); i++) {
        if(sentence.charAt(i) == charToReplace) {
            result += charForReplace;
        } else {
        result += sentence.charAt(i);
        }
    }
    IO.println(result);

    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < sentence.length(); i++) {
        if(sentence.charAt(i) == charToReplace) {
            builder.append(charForReplace);
        } else {
            builder.append(sentence.charAt(i));
        }
    }
    IO.println(builder.toString());

    // Forma 2
    StringBuilder builder2 = new StringBuilder(sentence);
    for (int i = 0; i < sentence.length(); i++) {
        if(sentence.charAt(i) == charToReplace) {
            builder2.setCharAt(i, charForReplace);
        }
    }
    IO.println(builder2.toString());
}
