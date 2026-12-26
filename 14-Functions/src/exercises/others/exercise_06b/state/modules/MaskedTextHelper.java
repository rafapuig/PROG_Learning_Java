package exercises.others.exercise_06b.state.modules;

import org.jetbrains.annotations.NotNull;

import static exercises.others.exercise_06b.state.modules.StringHelper.contains;

public class MaskedTextHelper {

    // Carácter que indica que una letra aún no ha sido descubierta
    public static final char MASKED_CHAR = '#';

    // Carácter que indica que una letra ha sido descubierta
    public static final char CLEAR_CHAR = ' ';

    // Carácter para sustituir por cada letra que aún no ha sido descubierta
    public static final char SUBSTITUTION_CHAR = '_';

    // --------------------------------------------------------------------------------

    String generateMaskConcatImpl(String secretText) {
        String mask = "";
        for (int i = 0; i < secretText.length(); i++) {
            mask += secretText.charAt(i) == ' ' ? CLEAR_CHAR : MASKED_CHAR;
        }
        return mask;
    }

    static String generateMaskConcatStringBuilderImpl(String secretText) {
        StringBuilder mask = new StringBuilder();
        for (int i = 0; i < secretText.length(); i++) {
            mask.append(secretText.charAt(i) == ' ' ? CLEAR_CHAR : MASKED_CHAR);
        }
        return mask.toString();
    }


    /**
     * Crear la máscara asociada a la frase secreta
     *
     * @param text
     * @return
     */
    @NotNull
    public static String generateMask(String text) {
        return generateMaskConcatStringBuilderImpl(text);
    }


    String updateMaskConcatImpl(String mask, String secretText, char letter) {
        String newMask = "";
        for (int i = 0; i < secretText.length(); i++) {
            char current = Character.toLowerCase(secretText.charAt(i));
            // Descubrir la letra en la máscara
            // Sustituir el '#' por el ' '
            // si la letra se encuentra en esa posición en la palabra
            if (current == letter) newMask += CLEAR_CHAR;
            else newMask += mask.charAt(i);
        }
        return newMask;
    }


    private static String updateMaskStringBuilderImpl(String mask, String secretText, char letter) {
        StringBuilder newMask = new StringBuilder();
        for (int i = 0; i < secretText.length(); i++) {
            char current = Character.toLowerCase(secretText.charAt(i));
            // Descubrir la letra en la máscara
            // Sustituir el '#' por el ' '
            // si la letra se encuentra en esa posición en la palabra
            if (current == letter) newMask.append(CLEAR_CHAR);
            else newMask.append(mask.charAt(i));
        }
        return newMask.toString();
    }

    public static String updateMask(String mask, String secretText, char letter) {
        return updateMaskStringBuilderImpl(mask, secretText, letter);
    }


    public static boolean checkMaskCleared(String mask) {
        return !contains(mask, MASKED_CHAR);
    }




    String generateMaskedTextConcatImpl(String text, String mask) {
        String maskedText = "";
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            maskedText += mask.charAt(i) == MASKED_CHAR ? SUBSTITUTION_CHAR : current;
        }
        return maskedText;
    }



    static String generateMaskedTextStringBuilderImpl(String text, String mask) {
        StringBuilder maskedText = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            maskedText.append(mask.charAt(i) == MASKED_CHAR ? SUBSTITUTION_CHAR : current);
        }
        return maskedText.toString();
    }


    /**
     * Genera el texto enmascarado a mostrar al jugador durante la partida
     *
     * @param text
     * @param mask
     * @return
     */
    @NotNull
    public static String generateMaskedText(String text, String mask) {
        return generateMaskedTextStringBuilderImpl(text, mask);
    }


}
