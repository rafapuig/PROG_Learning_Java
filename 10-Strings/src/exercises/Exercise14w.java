void main() {
    IO.println("Codificación de entrada: " + System.getProperty("stdin.encoding"));

    String text = IO.readln("Introduce el texto: ");

    StringBuilder builder = new StringBuilder();

    for(int i = 0; i < text.length(); i++) {
        // Version en minúscula del carácter i-estimo del texto
        char current = Character.toLowerCase(text.charAt(i));

        if("aeiouáéíóúü".indexOf(current) >= 0) continue;
        builder.append(current);
    }

    IO.println(builder.toString());
}
