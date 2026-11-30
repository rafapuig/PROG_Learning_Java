// ============================================================
// EJERCICIO 6. Separar una lista de palabras
// ============================================================

void main() {
    String words = IO.readln("Introduce varias palabras separadas por comas: ");

    String[] parts = words.split("\\s*,\\s*");

    for (int i = 0; i < parts.length; i++) {
        IO.println(parts[i]);
    }
}
