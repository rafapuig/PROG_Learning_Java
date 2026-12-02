void main() {

    String text = IO.readln("Introduce una frase: ");

    char oldChar = IO.readln("Carácter que quieres sustituir: ")
            .charAt(0);

    char newChar = IO.readln("Nuevo carácter: ").charAt(0);

    // Primera forma
    String result = text.replace(oldChar, newChar);
    IO.println("Resultado" + result);
}
