import java.awt.*;

void main() {
    Point point = new Point(10, 20);
    IO.println("X = " + point.x);
    IO.println("Y = " + point.y);
    point.x = 30;
    point.y = 50;
    IO.println("X = " + point.x);
    IO.println("Y = " + point.y);
}