final int NAME_COLUMN_WIDTH = 20;
final int PRICE_COLUMN_WIDTH = 10;
final int NUM_COLUMNS = 2;
final int SEPARATOR_LENGTH = NAME_COLUMN_WIDTH + PRICE_COLUMN_WIDTH + NUM_COLUMNS;

final int NUM_PRODUCTS = 3;

void main() {

    final String[] productNames = {"Teclado", "Raton", "Monitor"};
    final float[] productPrices = {29.95f, 15.50f, 189.99f};

    final String separatorLine = "-".repeat(SEPARATOR_LENGTH);

    final String headerFormat = "%%-%dS %%%dS"
            .formatted(NAME_COLUMN_WIDTH, PRICE_COLUMN_WIDTH);

    final String rowFormat = "%%-%ds %%%d.2f"
            .formatted(NAME_COLUMN_WIDTH, PRICE_COLUMN_WIDTH);

    IO.println(String.format(headerFormat, "producto", "precio"));
    IO.println(separatorLine);
    for (int i = 0; i < NUM_PRODUCTS; i++) {
        final String formattedRow =
                String.format(rowFormat, productNames[i], productPrices[i]);

        IO.println(formattedRow);
    }
    IO.println(separatorLine);
}