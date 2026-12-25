package exercises.others.exercise_06.helpers;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ArrayHelpers {

    /**
     * printCharacter
     *
     * @param items
     * @param separator
     */
    public static <T> void print(T[] items, String separator) {
        for (int i = 0; i < items.length; i++) {
            if (i != 0) IO.print(separator);
            IO.print(items[i]);
        }
        IO.println();
    }

    /**
     * replace
     *
     * @param items
     * @param replacement
     * @param ignoreSpaces
     * @return
     */
    public static <T> T[] replace(T[] items, T replacement, boolean ignoreSpaces) {
        T[] result = Arrays.copyOf(items, items.length);
        for (int i = 0; i < result.length; i++) {
            if (items[i].equals(' ')) result[i] = items[i];
            else result[i] = replacement;
        }
        return result;
    }

    /**
     * matchesCount
     *
     * @param items
     * @param element
     * @return
     */
    public static <T> int matchesCount(T[] items, T element) {
        int count = 0;
        for (int i = 0; i < items.length; i++) {
            if (items[i].equals(element)) count++;
        }
        return count;
    }

    /**
     * contains
     *
     * @param items
     * @param element
     * @return
     */
    public static <T> boolean contains(T[] items, T element) {
        for (int i = 0; i < items.length; i++) {
            if (items[i].equals(element)) return true;
        }
        return false;
    }

    /***
     * unmaskCharacter
     * @param masked
     * @param clear
     * @param element
     * @return
     */
    public static <T> T[] unmaskCharacter(T[] masked, T[] clear, T element) {
        T[] result = Arrays.copyOf(clear, clear.length);
        for (int i = 0; i < clear.length; i++) {
            if (clear[i].equals(element)) result[i] = element;
            else result[i] = masked[i];
        }
        return result;
    }


    /**
     * apppend
     * <p>
     * Crea una copia del array añadiéndole al final el elemento proporcionado
     *
     * @param items
     * @param element
     * @return
     */
    private static <T> T[] appendImpl1(T[] items, T element) {

        // Tipo de los elementos del array original
        var componentType = items.getClass().getComponentType();

        // Tamaño del array copia (1 más que el array original)
        var length = items.length + 1;

        // Crear un array del mismo tipo que el original con el tamaño adecuado
        @SuppressWarnings("unchecked")
        T[] copy = (T[]) Array.newInstance(componentType, length);

        for (int i = 0; i < items.length; i++) {
            copy[i] = items[i];
        }

        copy[items.length] = element;
        return copy;
    }


    /**
     * apppend
     * <p>
     * Crea una copia del array añadiéndole al final el elemento proporcionado
     *
     * @param items
     * @param element
     * @return
     */
    private static <T> T[] appendImpl2(T[] items, T element) {
        T[] copy = Arrays.copyOf(items, items.length + 1);
        copy[items.length] = element;
        return copy;
    }

    /**
     * apppend
     * <p>
     * Crea una copia del array añadiéndole al final el elemento proporcionado
     *
     * @param items
     * @param element
     * @return
     */
    public static <T> T[] append(T[] items, T element) {
        return appendImpl2(items, element);
    }
}
