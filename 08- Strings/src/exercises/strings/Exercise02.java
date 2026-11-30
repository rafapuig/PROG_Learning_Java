void main() {
    String word = IO.readln("Introduce una palabra: ");

    if (word.isEmpty() /* word.length() == 0 */) {
        IO.println("La palabra está vacía");
    } else {
        IO.println("Primer carácter: " + word.charAt(0));
        IO.println("Ultimo carácter: " + word.charAt(word.length() - 1));
    }
}