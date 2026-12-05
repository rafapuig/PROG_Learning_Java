void main() {

    String text = IO.readln("Introduce un texto: ");

    // Forma 2
    StringBuilder stringBuilder = new StringBuilder(text);
    stringBuilder.reverse();
    IO.println(stringBuilder);

    String reversed = stringBuilder.toString();
    IO.println("Texto invertido: " + reversed);
}