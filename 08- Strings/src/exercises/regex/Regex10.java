// ============================================================
// EJERCICIO 10. Validar una dirección de correo electrónico
// ============================================================

void main() {
    String email = IO.readln("Introduce un correo electrónico: ");

    boolean isValidEmail = email.matches("[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}");

    String message = isValidEmail ?
            "El correo tiene un formato válido." :
            "El correo no tiene un formato válido.";

    IO.println(message);
}
