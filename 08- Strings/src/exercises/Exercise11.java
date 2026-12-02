void main() {
    String password = IO.readln("Contraseña: ");

    boolean hasUppercase = false;
    boolean hasLowercase = false;
    boolean hasDigit = false;

    for (int i = 0; i < password.length(); i++) {
        char ch = password.charAt(i);

        if (ch >= 'A' && ch <= 'Z' ||
            "ÁÉÍÓÚÜ".indexOf(ch) >= 0 ||
            ch == 'Ñ') {
            hasUppercase = true;
        }

        if (ch >= 'a' && ch <= 'z') {
            hasLowercase = true;
        }

        if (ch >= '0' && ch <= '9') {
            hasDigit = true;
        }
    }

    boolean hasMinimumLength = password.length() >= 8;

    boolean isValid = hasMinimumLength
                      && hasUppercase
                      && hasLowercase
                      && hasDigit;

    if (isValid) {
        IO.println("Contraseña valida");
    } else {
        if (!hasMinimumLength) {
            IO.println("La longitud debe ser al menos 8 caracteres");
        } else if (!hasUppercase) {
            IO.println("Debe contener al menos una mayúscula");
        } else if (!hasLowercase) {
            IO.println("Debe contener al menos una minúscula");
        } else {
            IO.println("Debe contener al menos un digito");
        }
    }
}
