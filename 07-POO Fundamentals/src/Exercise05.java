import java.awt.*;

void main() {
    Point p1 = new Point(5, 10);
    Point p2 = new Point(20, 30);

    IO.println("X=" + p1.x + ", Y=" + p1.y);
    IO.println("X=" + p2.x + ", Y=" + p2.y);

    p1.x = 15;
    p1.y = 25;

    IO.println("X=" + p1.x + ", Y=" + p1.y);
    IO.println("X=" + p2.x + ", Y=" + p2.y);
}