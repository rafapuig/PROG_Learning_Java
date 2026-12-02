void main() {
    String text = IO.readln("Introduce una frase: ");

    char oldChar = IO.readln("Carácter que quieres sustituir: ")
            .charAt(0);

    char newChar = IO.readln("Nuevo carácter: ").charAt(0);

    // Forma 2
    StringBuilder result = new StringBuilder(text);
    for (int i = 0; i < result.length(); i++) {
        if(result.charAt(i) == oldChar) {
            result.setCharAt(i, newChar);
        }
    }
    IO.println("Resultado: " + result);
}
