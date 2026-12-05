record Product(String name, double price, int units) {
}

void main() {
    // 1. Crea tres productos diferentes
    Product mouse = new Product("Ratón", 26.8, 5);
    Product monitor = new Product("Monitor", 289.99, 2);
    Product keyboard = new Product("Teclado", 18.35, 4);

    // 2. Muestra la información de cada producto
    IO.println("Nombre: %s - Precio: %.2f - Unidades: %d"
            .formatted(
                    mouse.name,
                    mouse.price,
                    mouse.units
            )
    );

    IO.println("Nombre: %s - Precio: %.2f - Unidades: %d"
            .formatted(
                    monitor.name,
                    monitor.price,
                    monitor.units
            )
    );

    IO.println("Nombre: %s - Precio: %.2f - Unidades: %d"
            .formatted(
                    keyboard.name,
                    keyboard.price,
                    keyboard.units
            )
    );

    // 3. Calcula y muestra el valor total del inventario de cada producto (precio multiplicado por unidades)
    IO.println("Total (%s): %.2f €".formatted(
            mouse.name,
            mouse.price * mouse.units)
    );

    IO.println("Total (%s): %.2f €".formatted(
            monitor.name,
            monitor.price * monitor.units)
    );

    IO.println("Total (%s): %.2f €".formatted(
            keyboard.name,
            keyboard.price * keyboard.units)
    );


    // 4. Calcula el valor total del inventario de los tres productos
    double total = 0;
    total += mouse.price * mouse.units;
    total += monitor.price * monitor.units;
    total += keyboard.price * keyboard.units;

    IO.println("Total inventario: %.2f €".formatted(total));
}