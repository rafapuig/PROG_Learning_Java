// ============================================================
// EJERCICIO 1. Comprobar si una cadena contiene solo dígitos
// ============================================================

void main() {
    String text = IO.readln("Introduce una cadena: ");

    boolean hasOnlyDigits = text.matches("\\d+");

    String message = hasOnlyDigits ?
            "La cadena contiene únicamente dígitos." :
            "La cadena contiene otros caracteres.";

    IO.println(message);
}