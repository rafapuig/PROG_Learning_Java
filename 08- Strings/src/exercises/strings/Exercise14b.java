void main() {
    String text = IO.readln("Introduce el texto: ");

    StringBuilder builder = new StringBuilder();

    for(int i = 0; i < text.length(); i++) {
        // Version en minúscula del carácter i-estimo del texto
        char ch = text.charAt(i);

        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
        ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') continue;
        builder.append(ch);
    }

    IO.println(builder.toString());
}
