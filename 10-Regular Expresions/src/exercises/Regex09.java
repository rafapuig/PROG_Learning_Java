// ============================================================
// EJERCICIO 9. Sustituir varias secuencias de espacios
// por un único guion
// ============================================================

void main() {
    String text = IO.readln("Introduce una frase: ");

    String result = text.trim().replaceAll("\\s+", "-");

    IO.println(result);
}
