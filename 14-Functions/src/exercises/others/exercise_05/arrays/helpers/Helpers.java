package exercises.others.exercise_05.arrays.helpers;

public class Helpers {

    private Helpers() {
    }

    public static int random(int minInclusive, int maxInclusive) {

        // En un rango inclusivo la cantidad de casos posibles es max - min + 1
        int rangeSize = (maxInclusive - minInclusive) + 1;

        // Multiplicar por el rango como factor de escala
        // y sumar el mínimo para desplazar
        return (int) (Math.random() * rangeSize) + minInclusive;
    }


    /**
     * Buscar en un array de valores la posición del valor máximo
     * que no esté repetido (si está repetido no se considera un máximo)
     *
     * @param values array de valores donde buscar el valor máximo no repetido
     * @return el índice del elemento que guarda el máximo no repetido o -1
     * si está repetido o el array está vacío
     */
    private static int indexOfMaxWithoutRepetition(final int[] values) {

        // Si el array está vacío no hay máximo
        if (values.length == 0) return -1;

        // Inicializamos la posición del máximo como la primera posición
        int position = 0;

        // Consideramos el primer elemento como máximo
        int max = values[position];



        // Indicamos si el máximo se repite o no
        boolean repeated = false;

        for (int i = 1; i < values.length; i++) {

            // Si el elemento i-esimo es menor que el máximo
            // continuamos con el elemento siguiente
            if (values[i] < max) continue;

            if (values[i] == max) {
                repeated = true;
                continue;
            }

            // el elemento i-esimo es mayor que máximo actual
            repeated = false;

            // Lo consideramos como nuevo máximo único
            max = values[i];

            // y asignamos la posición donde lo hemos encontrado
            position = i;
        }

        return !repeated ? position : -1;
    }


    /**
     * Buscar en un array de valores la posición del valor máximo
     * puede estar repetido, en ese caso se considera la primera vez
     * que aparece
     *
     * @param values array de valores donde buscar el valor máximo
     * @return el índice del elemento que guarda el máximo o -1 si está vacío
     */
    private static int indexOfMaxWithRepetition(final int[] values) {
        if (values.length == 0) return -1;

        // La posición del máximo inicial será la primera posición del array
        int position = 0;

        // El máximo inicial será el primer elemento del array
        int max = values[position];

        // Recorremos el array desde la segunda posición
        // para encontrar el máximo
        for (int i = 1; i < values.length; i++) {
            // Si encontramos un valor mayor que el máximo actual
            if (values[i] > max) {
                // Actualizamos el máximo
                max = values[i];

                // Actualizamos la posición del máximo
                position = i;
            }
        }
        // Devolvemos la posición del máximo
        return position;
    }

    /**
     * Buscar en un array de valores la posición del valor máximo
     * puede estar o no repetido según se indique
     *
     * @param values            array de valores donde buscar el valor máximo
     * @param withoutRepetition indicar si consideramos que no debe estar repetido
     * @return el índice del elemento que guarda el máximo o -1
     */
    public static int indexOfMax(final int[] values, boolean withoutRepetition) {
        return withoutRepetition ?
                indexOfMaxWithoutRepetition(values) :
                indexOfMaxWithRepetition(values);
    }
}
