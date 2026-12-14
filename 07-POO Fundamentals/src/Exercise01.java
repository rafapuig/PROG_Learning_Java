import java.util.Random;

final int MAX = 6;
final int MIN = 1;

void main() {
    Random random = new Random();
    for (int i = 1; i <= 20; i++) {
        int number = random.nextInt(MAX - MIN + 1) + MIN;
        IO.println(number);
    }
}
