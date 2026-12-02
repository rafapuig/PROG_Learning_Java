void main() {
    String text = IO.readln("Introduce el texto: ");

    StringBuilder result = new StringBuilder();

    for(int i = 0; i < text.length(); i++) {

        // Carácter i-esimo del texto
        char current = text.charAt(i);

        // Si es una vocal continuamos con el siguiente carácter
        if("aeiouáéíóúüAEIOUÁÉÍÓÚÜ".indexOf(current) >= 0) continue;

        // Si no añadimos el carácter al resultado
        result.append(current);
    }

    IO.println("Resultado: " + result.toString());
}
