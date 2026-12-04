void main() {
    String text = "  Erase  uno, dos, tres; Y luego  4.. Y luego 5.  ";

    String[] words = text.strip().split("[,.;\\s]+");

    IO.println(words.length);

    String longest = words[0];
    String shortest = words[0];

    for(int i = 0; i < words.length; i++) {
        IO.println(words[i]);

        if(words[i].length() > longest.length()) {
            longest = words[i];
        }
        if(words[i].length() < shortest.length()) {
            shortest = words[i];
        }
    }

    IO.println("Palabra más corta: %s".formatted(shortest));
    IO.println("Palabra más larga: %s".formatted(longest));
}
