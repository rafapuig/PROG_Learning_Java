final int NAME_COLUMN_WIDTH = 20;
final int PRICE_COLUMN_WIDTH = 10;
final int NUM_COLUMNS = 2;
final int SEPARATOR_LENGTH =
        NAME_COLUMN_WIDTH + PRICE_COLUMN_WIDTH + NUM_COLUMNS;


final String separatorLine = "-".repeat(SEPARATOR_LENGTH);

final String headerFormat = "%%-%dS %%%dS"
        .formatted(NAME_COLUMN_WIDTH, PRICE_COLUMN_WIDTH);

final String rowFormat = "%%-%ds %%%d.2f"
        .formatted(NAME_COLUMN_WIDTH, PRICE_COLUMN_WIDTH);


record Product(String name, float price) {
}

void main() {

    final Product[] products = {
            new Product("Teclado", 29.95f),
            new Product("Raton", 15.5f),
            new Product("Monitor", 189.99f),
            new Product("Alfombrilla", 5.95f),
    };

    IO.println(String.format(headerFormat, "producto", "precio"));
    IO.println(separatorLine);

    for (Product product : products) {
        IO.println(rowFormat.formatted(product.name, product.price));
    }

    IO.println(separatorLine);
}