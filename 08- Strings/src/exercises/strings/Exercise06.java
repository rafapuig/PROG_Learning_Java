void main() {
    String text = IO.readln("Introduce una frase: ");
    String word = IO.readln("Introduce una palabra: ");

    boolean containsWord = text.toLowerCase().contains(word.toLowerCase());

    if (containsWord) {
        IO.println("El texto contiene la palabra");
    } else {
        IO.println("El texto no contiene la palabra");
    }
}