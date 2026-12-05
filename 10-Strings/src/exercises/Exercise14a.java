/**
 * La codificación de la entrada de la JVM
 * debe coincidir con la codificación de la consola UTF-8
 *
 * Poner esto en la plantilla Application de la run configuration en la VM options
 * -Dstdin.encoding=UTF-8
 */

void main() {
    IO.println("Codificación de entrada: " + System.getProperty("stdin.encoding"));

    String text = IO.readln("Introduce el texto: ");
    String lowerText = text.toLowerCase();

    StringBuilder result = new StringBuilder();

    for(int i = 0; i < text.length(); i++) {

        // Version en minúscula del carácter i-estimo del texto
        char current = lowerText.charAt(i);

        // Si es una vocal continuamos con el siguiente carácter
        if("aeiouáéíóúü".indexOf(current) >= 0) continue;

        // Si no añadimos el carácter al resultado
        result.append(text.charAt(i));
    }

    IO.println("Resultado: " + result.toString());
}
