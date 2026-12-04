void main() {

    String text = "   Perico Palotes, tiene 34 años y 3 perros y 12 gatos.   ";

    text = text.replaceAll("\\d+","");

    IO.println(text);

    text = text.trim();

    IO.println(text);

    text = text.replaceAll("\\s+", " ");

    IO.println(text);

    text = text.replaceAll("[,.]", ";");

    IO.println(text);

}
