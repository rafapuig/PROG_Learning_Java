void main() {
    String sentence = IO.readln("Introduce una frase: ");
    String input = IO.readln("Introduce una letra: ");
    char letter = Character.toLowerCase(input.charAt(0));

    int count = 0;
    for(int i = 0; i < sentence.length(); i++) {
        if(Character.toLowerCase(sentence.charAt(i)) == letter) {
            count++;
        }
    }

    IO.println("Ocurrencias: " + count);
}
