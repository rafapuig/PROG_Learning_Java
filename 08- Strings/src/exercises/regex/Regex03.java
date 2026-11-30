// ============================================================
// EJERCICIO 3. Validar una contraseña
// Al menos 8 caracteres y un dígito
// ============================================================

void main() {

    String password = IO.readln("Introduce una contraseña: ");

    /**
     * El lookahead permite comprobar que existe un dígito en cualquier posición y, después,
     * comprobar independientemente la longitud total. *
     *
     * - (?=.*\d) → tiene que haber algún número.
     * - .{8,} → tiene que haber al menos 8 caracteres.
     *
     * El lookahead comprueba una condición sin avanzar la posición de búsqueda
     */

    boolean isValidPassword = password.matches("(?=.*\\d).{8,}");

    String message = isValidPassword ?
            "La contraseña es válida." :
            "La contraseña no es válida.";

    IO.println(message);
}
