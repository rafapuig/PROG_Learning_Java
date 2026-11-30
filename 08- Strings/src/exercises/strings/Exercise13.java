void main() {
    String text = IO.readln("Introduce el texto: ");

    StringBuilder builder = new StringBuilder();

    for(int i = 0; i < text.length(); i++) {
        char ch = text.charAt(i);
        //Character.isWhitespace(ch);
        if(ch == ' ') continue;
        builder.append(ch);
    }

    IO.println(builder.toString());
}
