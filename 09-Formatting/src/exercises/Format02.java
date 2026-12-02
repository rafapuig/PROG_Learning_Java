final int NUM_PRODUCTS = 3;

void main() {

    final String[] productNames = new String[NUM_PRODUCTS];
    final float[] productPrices = new float[NUM_PRODUCTS];

    for (int i = 0; i < NUM_PRODUCTS; i++) {

        final int productNumber = i + 1;

        final String productNamePrompt =
                "Introduce el nombre del producto %d: ".formatted(productNumber);

        productNames[i] = IO.readln(productNamePrompt);

        final String productPricePrompt =
                "Introduce el precio del producto %d: ".formatted(productNumber);

        productPrices[i] = Float.parseFloat(IO.readln(productPricePrompt));
    }

    IO.println("%-20S %10S".formatted("producto", "precio"));
    IO.println("-".repeat(32));

    for (int i = 0; i < NUM_PRODUCTS; i++) {
        IO.println("%-20s %10.2f".formatted(productNames[i], productPrices[i]));
    }

    IO.println("-".repeat(32));

}