void main() {
    IO.println("Codificación de entrada: " + System.getProperty("stdin.encoding"));

    String text = IO.readln("Introduce el texto: ");

    StringBuilder builder = new StringBuilder();

    for(int i = 0; i < text.length(); i++) {
        // Version en minúscula del carácter i-estimo del texto
        char ch = Character.toLowerCase(text.charAt(i));

        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') continue;
        builder.append(ch);
    }

    IO.println(builder.toString());
}
