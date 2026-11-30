void main() {
    String text = IO.readln("Introduce un texto: ");

    // Forma 1
    for (int i = text.length() - 1; i >= 0; i--) {
        IO.print(text.charAt(i));
    }
    IO.println();

    // Forma 2
    StringBuilder textToReverse = new StringBuilder(text);
    textToReverse.reverse();
    IO.println(textToReverse);

    String reversed = textToReverse.toString();
    IO.println(reversed);
}