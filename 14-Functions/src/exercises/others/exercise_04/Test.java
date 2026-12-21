package exercises.others.exercise_04;

/**
 * Módulo de funciones de test
 */
public class Test {

    private Test() {
    }

    /**
     * Funciones para testear el correcto funcionamiento
     * de una función que devuelve un boolean
     *
     * @param condition condición a comprobar si se cumple o no
     * @param message   mensaje que mostrar cuando NO se cumple la condición
     */

    public static void assertTrue(boolean condition, String message) {
        if (!condition) {
            IO.println(message);
        }
    }

    public static void assertFalse(boolean condition, String message) {
        assertTrue(!condition, message);
    }

    public static void assertEquals(int result, int expected, String errorMessage) {
        if (result != expected) {
            IO.println(errorMessage);
        }
    }
}
