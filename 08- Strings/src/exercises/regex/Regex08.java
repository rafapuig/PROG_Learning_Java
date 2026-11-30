// ============================================================
// EJERCICIO 8. Sustituir todas las vocales por *
// ============================================================

void main() {

    String text = IO.readln("Introduce un texto: ");

    String result = text.replaceAll("[aeiouAEIOU]", "*");

    IO.println(result);
}
