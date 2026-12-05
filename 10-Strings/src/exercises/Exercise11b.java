void main() {
    String password = IO.readln("Contraseña: ");

    boolean hasMinimumLength = password.length() >= 8;

    boolean hasUppercase = false;
    boolean hasLowercase = false;
    boolean hasDigit = false;

    for (int i = 0; i < password.length(); i++) {

        char ch = password.charAt(i);

        if ((ch <= 'A' || ch >= 'Z') &&
            "ÁÉÍÓÚÜ".indexOf(ch) < 0 &&
            ch != 'Ñ') continue;

        hasUppercase = true;
    }

    for (int i = 0; i < password.length(); i++) {

        char ch = password.charAt(i);

        if ((ch <= 'a' || ch >= 'z') &&
            "áéíóúü".indexOf(ch) < 0 &&
            ch != 'ñ') continue;

        hasLowercase = true;
    }

    for (int i = 0; i < password.length(); i++) {

        char ch = password.charAt(i);

        if (!(ch >= '0' && ch <= '9')) continue;

        hasDigit = true;
    }


    boolean isValid = hasMinimumLength &&
                      hasUppercase &&
                      hasLowercase &&
                      hasDigit;

    String message;
    if (isValid) {
        message = "Contraseña valida";
    } else {
        if (!hasMinimumLength) {
            message = "Longitud debe ser al menos 8 caracteres";
        } else if (!hasUppercase) {
            message = "Debe contener al menos una mayúscula";
        } else if (!hasLowercase) {
            message = "Debe contener al menos una minúscula";
        } else {
            message = "Debe contener al menos un digito";
        }
    }
    IO.println(message);
}
