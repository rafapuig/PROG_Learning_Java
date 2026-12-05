void main() {

    float[] numbers = {1, 2, 3, 5, 7, 11, 13};

    // Desplazar elementos a la derecha
    float temp = numbers[numbers.length - 1];
    for (int i = numbers.length - 1; i > 0; i--) {
        numbers[i] = numbers[i - 1];
    }
    numbers[0] = temp;



    // Imprimir el array
    for (int i = 0; i < numbers.length; i++) {
        if (i > 0) IO.print(", ");
        IO.print(numbers[i]);
    }
    IO.println();
}