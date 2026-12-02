void main() {

    String text = IO.readln("Introduce un texto: ");

    // Forma 1
    String reversed = "";
    for (int i = text.length() - 1; i >= 0; i--) {
        reversed += text.charAt(i);
    }

    IO.println("Texto invertido: " + reversed);
}