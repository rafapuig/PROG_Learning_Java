void main() {
    String text = "Tengo 25 años, 2 hermanos y 150 euros.";

    String[] elements = text.strip().split("\\s+");

    int count = 0;
    int sum = 0;

    for (String element : elements) {
        if(element.matches("\\d+")) {
            int number = Integer.parseInt(element);
            IO.println(number);
            sum += number;
            count++;
        }
    }
    IO.println("Cantidad: " + count);
    IO.println("Suma: " + sum);

}
