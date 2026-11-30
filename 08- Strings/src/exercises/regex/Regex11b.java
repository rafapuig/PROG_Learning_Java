// ============================================================
// EJERCICIO 11. Encontrar palabras que empiezan por mayúscula
// ============================================================

import java.util.regex.Pattern;
import java.util.regex.Matcher;

void main() {

    String sentence = "Pedro vive en Valencia y trabaja con María.";

    /**
     * \p{Lu} letra mayúscula Unicode
     * \p{L}* cero o más letras Unicode
     */
    Pattern pattern = Pattern.compile("\\b\\p{Lu}\\p{L}*\\b");
    Matcher matcher = pattern.matcher(sentence);

    while (matcher.find()) {
        IO.println(matcher.group());
    }

}
