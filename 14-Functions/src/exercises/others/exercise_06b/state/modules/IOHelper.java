package exercises.others.exercise_06b.state.modules;

public class IOHelper {

    // ---------------------- PRINT CHARACTERS -----------------------------------------

    /**
     * Función de utilidad genérica para imprimir los caracteres de un String
     * separados entre sí por el separador
     * (Esta versión lo hace mediante llamadas sucesivas a la IO
     * llamando a IO.print carácter a carácter)
     *
     * @param text
     * @param separator
     */
    void printCharactersIOImpl(String text, String separator) {
        for (int i = 0; i < text.length(); i++) {
            if (i != 0) IO.print(separator);
            IO.print(text.charAt(i));
        }
        IO.println();
    }

    /**
     * Función de utilidad genérica para imprimir los caracteres de un String
     * separados entre sí por el separador
     * (sola una llamada final al método de I/O println)
     * Se usa la concatenación de cadenas
     *
     * @param text
     * @param separator
     */
    void printCharactersConcatImpl(String text, String separator) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            if (i != 0) result += separator;
            result += text.charAt(i);
        }
        IO.println(result);
    }

    /**
     * Función de utilidad genérica para imprimir los caracteres de un String
     * separados entre sí por el separador
     * (sola una llamada final al método de I/O println)
     * Y optimizada por usar StringBuilder
     *
     * @param text
     * @param separator
     */
    private static void printCharactersStringBuilderImpl(String text, String separator) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            if (i != 0) result.append(separator);
            result.append(text.charAt(i));
        }
        IO.println(result.toString());
    }

    /**
     * Función de utilidad genérica para imprimir los caracteres de un String
     * separados entre sí por el separador
     *
     * @param text      texto a imprimir
     * @param separator texto usado como separador de caracteres del texto
     */
    public static void printCharacters(String text, String separator) {
        printCharactersStringBuilderImpl(text, separator);
    }


}
