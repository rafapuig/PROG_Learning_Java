void main() {
    String sentence = IO.readln("Introduce una frase: ");
    String input = IO.readln("Introduce una letra: ");
    char letter = input.toLowerCase().charAt(0);

    String lowerSentence = sentence.toLowerCase();
    int count = 0;
    for(int i = 0; i < lowerSentence.length(); i++) {
        if(lowerSentence.charAt(i) == letter) {
            count++;
        }
    }

    IO.println("Ocurrencias: " + count);
}
