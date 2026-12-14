void main() {
    int first = Integer.parseInt("10");
    Integer second = Integer.valueOf(25);

    int sum = first + second.intValue();

    IO.println(sum);
}