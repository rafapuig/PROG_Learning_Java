record Rectangle(float width, float height) {
}

void main() {
    Rectangle[] rectangles = {
            new Rectangle(2.5f, 3f),
            new Rectangle(3.5f, 4.5f),
            new Rectangle(4.5f, 5.5f),
    };

    for (Rectangle rectangle : rectangles) {
        IO.println("Ancho: %.1f - Alto: %.1f"
                .formatted(rectangle.width, rectangle.height)
        );
    }

    for (Rectangle rectangle : rectangles) {
        final float area = rectangle.width * rectangle.height;
        final float perimeter = (rectangle.width + rectangle.height) * 2;

        IO.println("Area: %.2f - Perimetro: %.2f"
                .formatted(area, perimeter)
        );
    }

    int maxIndex = -1;
    float maxArea = Float.MIN_VALUE;
    for (int i = 0; i < rectangles.length; i++) {
        final float area = rectangles[i].width * rectangles[i].height;
        if (area > maxArea) {
            maxIndex = i;
            maxArea = area;
        }
    }

    IO.println("El rectángulo de mayor area es el %d con %.2f"
            .formatted(maxIndex, maxArea)
    );

}
