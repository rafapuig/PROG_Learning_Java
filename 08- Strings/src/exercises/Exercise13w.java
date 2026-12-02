void main() {
    String text = IO.readln("Introduce el texto: ");

    StringBuilder result = new StringBuilder();

    for(int i = 0; i < text.length(); i++) {

        char ch = text.charAt(i);

        if(Character.isWhitespace(ch)) continue;

        result.append(ch);
    }

    IO.println("Resultado" + result);
}
