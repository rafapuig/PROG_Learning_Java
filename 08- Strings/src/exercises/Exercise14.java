void main() {

    String text = IO.readln("Introduce el texto: ");
    String lowerText = text.toLowerCase();

    StringBuilder result = new StringBuilder();

    for(int i = 0; i < text.length(); i++) {

        // Version en minúscula del carácter i-estimo del texto
        char ch = lowerText.charAt(i);

        if(ch == 'a' ||
           ch == 'e' ||
           ch == 'i' ||
           ch == 'o' ||
           ch == 'u') continue;

        result.append(text.charAt(i));
    }

    IO.println("Resultado: " + result.toString());
}
