final int NUM_PRODUCTS = 3;

void main() {

    String[] productNames = {"Teclado", "Raton", "Monitor"};
    float[] productPrices = {29.95f, 15.50f, 189.99f};

    final int NAME_COLUMN_WIDTH = 20;
    final int PRICE_COLUMN_WIDTH = 10;
    final int NUM_COLUMNS = 2;
    final int SEPARATOR_LENGTH = NAME_COLUMN_WIDTH + PRICE_COLUMN_WIDTH + NUM_COLUMNS;

    final String separatorLine = "-".repeat(SEPARATOR_LENGTH);

    IO.println("%-20S %10S".formatted("producto", "precio"));
    IO.println(separatorLine);
    for (int i = 0; i < NUM_PRODUCTS; i++) {
        IO.println("%-20s %10.2f".formatted(productNames[i], productPrices[i]));
    }
    IO.println(separatorLine);
}