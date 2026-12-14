void main() {

    char ch = 'A';

    // Es una letra
    IO.println(Character.isLetter(ch));

    // Es un dígito
    IO.println(Character.isDigit(ch));
    IO.println(ch >= '0' && ch <= '9');

    // Es mayúscula
    IO.println(Character.isUpperCase(ch));
    IO.println(ch >= 'A' && ch <= 'Z' || ch == 'Ñ');

    // Es minúscula
    IO.println(Character.isLowerCase(ch));

    // Es un espacio en blanco
    IO.println(Character.isWhitespace(ch));

    
}