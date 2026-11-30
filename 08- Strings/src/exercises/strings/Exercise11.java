void main() {
    String password = IO.readln("Contraseña: ");

    boolean hasAtLeast8chars = password.length() >= 8;

    boolean hasAUpperCaseLetter = false;

    for (int i = 0; i < password.length(); i++) {
        if (!Character.isUpperCase(password.charAt(i))) continue;
        hasAUpperCaseLetter = true;
    }
    boolean hasLowercaseLetter = false;
    for (int i = 0; i < password.length(); i++) {
        if (!Character.isLowerCase(password.charAt(i))) continue;
        hasLowercaseLetter = true;
    }

    boolean hasDigit = false;
    for (int i = 0; i < password.length(); i++) {
        if (!Character.isDigit(password.charAt(i))) continue;
        hasDigit = true;
    }

    boolean isValid = hasAtLeast8chars && hasAUpperCaseLetter
                      && hasLowercaseLetter && hasDigit;

    if (isValid) {
        IO.println("Contraseña valida");
    } else {
        if (!hasAtLeast8chars) {
            IO.println("Longitud debe ser al menos 8 caracteres");
        } else if (!hasAUpperCaseLetter) {
            IO.println("Debe contener al menos una mayúscula");
        } else if (!hasLowercaseLetter) {
            IO.println("Debe contener al menos una minúscula");
        } else {
            IO.println("Debe contener al menos un digito");
        }
    }
}
