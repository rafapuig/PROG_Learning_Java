void main() {

    String text = IO.readln("Introduce una frase: ");

    char oldChar = IO.readln("Carácter que quieres sustituir: ")
            .charAt(0);

    char newChar = IO.readln("Nuevo carácter: ").charAt(0);


    // Forma sin replace
    String result = "";

    for (int i = 0; i < text.length(); i++) {
        char current =  text.charAt(i);
        if (current == oldChar) {
            result += newChar;
        } else {
            result += text.charAt(i);
        }
    }
    IO.println("Resultado" + result);
}
