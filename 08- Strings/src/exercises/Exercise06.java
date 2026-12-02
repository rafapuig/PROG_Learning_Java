void main() {

    String sentence = IO.readln("Introduce una frase: ");
    String word = IO.readln("Introduce una palabra: ");

    boolean containsWord = sentence.toLowerCase().contains(word.toLowerCase());

    if (containsWord) {
        IO.println("El texto contiene la palabra");
    } else {
        IO.println("El texto no contiene la palabra");
    }
}