void main() {
    double radius = 1.0;

    double circumference = 2 * Math.PI * radius;
    double area = Math.PI * Math.pow(radius, 2);

    IO.println("Circumference: %.2f".formatted(circumference));
    IO.println("Area: %.2f".formatted(area));
}