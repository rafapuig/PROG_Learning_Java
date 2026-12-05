void main() {

    String word = IO.readln("Introduce una palabra: ");

    if (word.isEmpty() /* word.length() == 0 */) {
        IO.println("La palabra está vacía");
    } else {

        char first = word.charAt(0);
        char last = word.charAt(word.length() - 1);

        IO.println("Primer carácter: " + first);
        IO.println("Ultimo carácter: " + last);
    }
}