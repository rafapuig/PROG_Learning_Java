void main() {

    String text = IO.readln("Introduce una frase: ");

    char oldChar = IO.readln("Carácter que quieres sustituir: ")
            .charAt(0);

    char newChar = IO.readln("Nuevo carácter: ").charAt(0);

    StringBuilder result = new StringBuilder();
    for (int i = 0; i < text.length(); i++) {

        char current = text.charAt(i);

        if (current == oldChar) {
            result.append(newChar);
        } else {
            result.append(current);
        }
    }
    IO.println("Resultado" + result);
}
