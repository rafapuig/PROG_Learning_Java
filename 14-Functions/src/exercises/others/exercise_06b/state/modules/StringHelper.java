package exercises.others.exercise_06b.state.modules;

public class StringHelper {

    // -------------------- CONTAINS -----------------------------------------


    private static boolean containsContinueImpl(String text, char letter) {
        boolean found = false;
        for (int i = 0; i < text.length(); i++) {
            if (letter != text.charAt(i)) continue;
            found = true;
            break;
        }
        return found;
    }

    private static boolean containsBreakImpl(String text, char letter) {
        boolean found = false;
        for (int i = 0; i < text.length(); i++) {
            if (letter == text.charAt(i)) {
                found = true;
                break;
            }
        }
        return found;
    }

    private static boolean containsReturnImpl(String text, char letter) {
        for (int i = 0; i < text.length(); i++) {
            if (letter == text.charAt(i)) return true;
        }
        return false;
    }

    /**
     * Busca el carácter letter en la String text
     * y devuelve true si al menos encuentra una vez el carácter
     *
     * @param text
     * @param letter
     * @return
     */
    public static boolean contains(String text, char letter) {
        return containsReturnImpl(text, letter);
    }


    // ------------------- COUNT MATCHES ------------------------------------------

    public static int matchesCount(String text, char letter, boolean caseSensitive) {
        int matchCount = 0;
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            current = caseSensitive ? current : Character.toLowerCase(current);
            if (current == letter) matchCount++;
        }
        return matchCount;
    }
}
