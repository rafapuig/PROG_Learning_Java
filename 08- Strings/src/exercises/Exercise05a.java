void main() {

    String text = IO.readln("Introduce un texto: ");

    // Forma 1
    StringBuilder reversed = new StringBuilder();
    for (int i = text.length() - 1; i >= 0; i--) {
        reversed.append(text.charAt(i));
    }

    IO.println("Texto invertido: " + reversed);
}