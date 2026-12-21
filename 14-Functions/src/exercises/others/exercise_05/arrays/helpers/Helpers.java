package exercises.others.exercise_05.arrays.helpers;

public class Helpers {

    private Helpers() {
    }

    public static int random(int minInclusive, int maxInclusive) {
        return (int) (Math.random() * (maxInclusive + 1 - minInclusive)) + minInclusive;
    }

    private static int indexOfMaxWithoutRepetition(final int[] values, int lowest, int highest) {
        int[] times = new int[highest - lowest + 1];

        for (int i = 0; i < values.length; i++) {
            times[values[i] - lowest]++;
        }

        int position = -1;
        for (int max = highest; max >= lowest; max--) {
            if (times[max - lowest] != 1) continue;

            for (int i = 0; i < values.length; i++) {
                if (values[i] == max) {
                    position = i;
                    break;
                }
            }
            break;
        }
        return position;
    }

    /**
     * Buscar en un array de valores la posicion del valor máximo
     * que no esté repetido (si está repetido no se considera un máximo)
     * @param values array de valores donde buscar el valor máximo no repetido
     * @return el índice del elemento que guarda el máximo no repetido o -1 si está repetido
     */
    private static int indexOfMaxWithoutRepetition(final int[] values) {

        int max = Integer.MIN_VALUE;
        int posicion = -1;

        for (int i = 0; i < values.length; i++) {

            if (values[i] <= max) continue; // Si no es mayor que el máximo continuamos con el siguiente

            int contador = 0; // Vamos a contar cuantas veces aparece ese valor máximo
            for (int j = 0; j < values.length; j++) {
                if (values[j] == values[i]) contador++;
            }

            // Si solamente aparece una vez
            if (contador == 1) {
                max = values[i]; // Lo consideramos como nuevo máximo único
                posicion = i; // y asignamos la posicion donde lo hemos encontrado
            }

        }
        return posicion;
    }


    /**
     * Buscar en un array de valores la posicion del valor máximo
     * puede estar repetido, en ese caso se considera la primera vez
     * que aparece
     * @param values array de valores donde buscar el valor máximo
     * @return el índice del elemento que guarda el máximo o -1 si está vacío
     */
    private static int indexOfMaxWithRepetition(final int[] values) {
        int position = -1;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < values.length; i++) {
            if (values[i] > max) {
                max = values[i];
                position = i;
            }
        }
        return position;
    }


    /**
     * Buscar en un array de valores la posicion del valor máximo
     * puede estar o no repetido según se indique
     * @param values array de valores donde buscar el valor máximo
     * @param withoutRepetition indicar si consideramos que no debe estar repetido
     * @return el índice del elemento que guarda el máximo o -1
     */
    public static int indexOfMax(final int[] values, boolean withoutRepetition) {
        return withoutRepetition ?
                indexOfMaxWithoutRepetition(values) :
                indexOfMaxWithRepetition(values);
    }

}
