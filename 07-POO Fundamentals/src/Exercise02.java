import java.util.Random;

final int SEED = 1;
final int MAX = 100;
final int MIN = 1;
final int TIMES = 5;

void main() {
    Random random1 = new Random(SEED);
    Random random2 = new Random(SEED);

    for (int i = 0; i < TIMES; i++) {
        int number = random1.nextInt(MAX - MIN + 1) + MIN;
        IO.println(number);
    }

    for (int i = 0; i < TIMES; i++) {
        int number = random2.nextInt(MAX - MIN + 1) + MIN;
        IO.println(number);
    }
}