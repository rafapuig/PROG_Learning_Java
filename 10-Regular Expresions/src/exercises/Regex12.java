// ============================================================
// EJERCICIO 12. Encontrar todas las apariciones de una palabra
// ============================================================

import java.util.regex.Matcher;
import java.util.regex.Pattern;

void main() {

    String sentence = "Java es un lenguaje. Aprender Java es interesante.";
    String searched = "Java";

    // \\b es un ancla para especificar el límite de ua palabra
    Pattern pattern = Pattern.compile("\\b" + Pattern.quote(searched) + "\\b");
    Matcher matcher = pattern.matcher(sentence);

    while (matcher.find()) {
        IO.println("Encontrada en la posición " + matcher.start());
    }
}
