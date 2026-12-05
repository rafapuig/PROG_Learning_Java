void main() {
    String password = IO.readln("Introduce una contraseña: ");

    boolean hasUppercase = false;
    for (int i = 0; i < password.length(); i++) {
        if (!Character.isUpperCase(password.charAt(i))) continue;
        hasUppercase = true;
    }
    boolean hasLowercase = false;
    for (int i = 0; i < password.length(); i++) {
        if (!Character.isLowerCase(password.charAt(i))) continue;
        hasLowercase = true;
    }

    boolean hasDigit = false;
    for (int i = 0; i < password.length(); i++) {
        if (!Character.isDigit(password.charAt(i))) continue;
        hasDigit = true;
    }

    boolean hasMinimumLength = password.length() >= 8;

    boolean isValid = password.length() >= 8
                      && hasUppercase
                      && hasLowercase
                      && hasDigit;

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
