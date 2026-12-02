record Rectangle(float width, float height) {
}

void main() {

    // 1. Crea tres rectángulos diferentes
    Rectangle rectangle1 = new Rectangle(2.5f, 3f);
    Rectangle rectangle2 = new Rectangle(3.5f, 4.5f);
    Rectangle rectangle3 = new Rectangle(4.5f, 5.5f);

    // 2. Muestra sus dimensiones
    IO.println("Ancho: %.1f - Alto: %.1f"
            .formatted(rectangle1.width, rectangle1.height));

    IO.println("Ancho: %.1f - Alto: %.1f"
            .formatted(rectangle2.width, rectangle2.height));

    IO.println("Ancho: %.1f - Alto: %.1f"
            .formatted(rectangle3.width, rectangle3.height));

    // 3. Calcula y muestra el área y el perímetro de cada rectángulo
    final float area1 = rectangle1.width * rectangle1.height;
    final float perimeter1 = (rectangle1.width + rectangle1.height) * 2;
    IO.println("Area: %.2f - Perimetro: %.2f".formatted(area1, perimeter1));

    final float area2 = rectangle2.width * rectangle2.height;
    final float perimeter2 = (rectangle2.width + rectangle2.height) * 2;
    IO.println("Area: %.2f - Perimetro: %.2f".formatted(area2, perimeter2));

    final float area3 = rectangle3.width * rectangle3.height;
    final float perimeter3 = (rectangle3.width + rectangle3.height) * 2;
    IO.println("Area: %.2f - Perimetro: %.2f".formatted(area3, perimeter3));

    // 4. Indica cuál de los tres tiene mayor superficie
    if (area1 >= area2 && area1 >= area3) {
        IO.println("El rectángulo de mayor area es el 1 con %.2f"
                .formatted(area1));
    } else if (area2 >= area1 && area2 >= area3) {
        IO.println("El rectángulo de mayor area es el 2 con %.2f"
                .formatted(area2));
    } else {
        IO.println("El rectángulo de mayor area es el 3 con %.2f"
                .formatted(area3));
    }

}
