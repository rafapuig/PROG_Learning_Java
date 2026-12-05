record Product(String name, double price, int units) {
}

void main() {

    final Product[] products = {
            new Product("Ratón", 26.8, 5),
            new Product("Monitor", 289.99, 2),
            new Product("Teclado", 18.35, 4)
    };

    for (Product product : products) {
        IO.println(
                String.format("Nombre: %s - Precio: %.2f - Unidades: %d",
                        product.name,
                        product.price,
                        product.units
                )
        );
    }

    for (Product product : products) {
        IO.println("Total (%s): %.2f €".formatted(
                product.name,
                product.price * product.units)
        );
    }

    double total = 0;
    for (Product product : products) {
        total += product.price * product.units;
    }

    IO.println("Total inventario: %.2f €".formatted(total));
}