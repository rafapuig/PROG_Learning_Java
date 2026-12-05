// ============================================================
// EJERCICIO 2. Validar una matrícula española
// ============================================================

void main() {
    String plate = IO.readln("Introduce una matrícula: ");

    boolean isValidPlate = plate.matches("\\d{4}[BCDFGHJKLMNPRSTVWXYZ]{3}");

    String message = isValidPlate ?
            "La matrícula tiene un formato válido." :
            "La matrícula no tiene un formato válido.";

    IO.println(message);
}
