final int NAME_COLUMN_WIDTH = 20;
final int PRICE_COLUMN_WIDTH = 10;
final int NUM_COLUMNS = 2;
final int SEPARATOR_LENGTH =
        NAME_COLUMN_WIDTH + PRICE_COLUMN_WIDTH + NUM_COLUMNS;


final String separatorLine = "%s%n"
        .formatted("-".repeat(SEPARATOR_LENGTH));

final String headerFormat = "%%-%dS %%%dS%n"
        .formatted(NAME_COLUMN_WIDTH, PRICE_COLUMN_WIDTH);

final String rowFormat = "%%-%ds %%%d.2f%n"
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

    StringBuilder builder = new StringBuilder();

    builder.append(headerFormat.formatted("producto", "precio"));
    builder.append(separatorLine);

    for (Product product : products) {
        builder.append(rowFormat.formatted(product.name, product.price));
    }

    builder.append(separatorLine);

    String result = builder.toString();

    IO.println(result);
}