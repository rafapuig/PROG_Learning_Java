// ============================================================
// EJERCICIO 7. Extraer los números de una frase
// ============================================================

void main() {

    String phrase = "Tengo 25 años, 2 hermanos y 150 euros.";

    String[] tokens = phrase.split("\\s+");


    for (int i = 0; i < tokens.length; i++) {

        /**
         * \D --> Cualquier carácter que no sea un dígito
         */
        String token = tokens[i].replaceAll("\\D", "");

        if (!token.isEmpty()) {
            IO.println(token);
        }
    }

}
