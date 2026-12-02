void main() {
    // Formateo de strings
    IO.print("%1$s, %2$s, y %3$s %n".formatted("Perico", "Lorenzo", "Belén"));
    IO.print("%3$s, %2$s, y %1$s %n".formatted("Perico", "Lorenzo", "Belén"));

    /** Formateo de números */
    // Alineados a la derecha
    IO.print(String.format("%1$4d, %2$4d, %3$4d %n", 1, 10, 100));
    IO.print(String.format("%1$4d, %2$4d, %3$4d %n", 10, 100, 1000));

    // Alineados a la izquierda
    IO.print(String.format("%1$-4d, %2$-4d, %3$-4d %n", 1, 10, 100));
    IO.print(String.format("%1$-4d, %2$-4d, %3$-4d %n", 10, 100, 1000));
}