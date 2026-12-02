// ============================================================
// EJERCICIO 4. Comprobar un número entero de entre 1 y 5 cifras
// ============================================================

void main() {

    String number = IO.readln("Introduce un número entero: ");

    boolean isValid = number.matches("\\d{1,5}");

    String message = isValid ?
            "Formato correcto." :
            "Formato incorrecto.";

    IO.println(message);
}
