/**
 * Mecanismos para el paso de parámetros
 * -----------------------------------------------------------------------------------------
 * <p>
 * Existen diferentes técnicas
 * para realizar el paso de información (datos) a una función
 * desde el llamador durante la llamada a la función.
 * <p>
 * Esa información o datos se conoce como parámetros o argumentos.
 * <p>
 * Antes de explorar los distintos mecanismos
 * vamos a aclarar los términos utilizados:
 * <p>
 * - Parametros formales (formal parameters):
 * Variables (almacén) utilizadas en la lista de parámetros de una función
 * como marcadores de posición.
 * También llamados simplemente parámetros.
 * <p>
 * - Parametros reales (actual parameters):
 * Expresiones (o valores) pasados durante la llamada a la función.
 * También llamados simplemente argumentos.
 * <p>
 * Cada lenguaje implementa algunos
 * (no siempre todos los mecanismos de paso de parámetros)
 * <p>
 * Cada mecanismo tiene sus ventajas e inconvenientes, como veremos.
 * <p>
 * Si se usa como argumento un almacén (variable)
 * y se hace una copia del valor de tal argumento (almacenado en la variable)
 * en la variable que da soporte al parámetro
 * se tiene la ventaja de que los cambios de valor en el parámetro
 * no afectan a la variable usada como argumento.
 * <p>
 * No obstante,
 * cuando esto implica copiar un dato de un tamaño considerable
 * (mucha cantidad de memoria)
 * hacer la copia no será lo más conveniente.
 * Habrá que hacer uso de algún otro mecanismo que no implique la copia
 * de un dato de gran tamaño en memoria.
 * <p>
 * <p>
 * <p>
 * <p>
 * <p>
 * Existen varios mecanismos para el paso de valores
 * a los parámetros de entrada (y para el valor de retorno)
 * <p>
 * Recordatorio:
 * Una variable (lvalue) tiene 3 componentes:
 * - nombre (identificador)
 * - dirección de memoria (localización)
 * donde empieza el espacio en bytes necesario para almacenar su valor
 * - datos (almacenados en ese espacio reservado en la memoria)
 * también conocido como 'valor' de la variable.
 * <p>
 * El nombre de una variable es el sistema por el cual el programador
 * no necesita saber la dirección de memoria donde se almacena su valor.
 * Solamente usa el nombre cuando quiere modificar o leer el valor de la variable,
 * con lo que se accede a esa zona de memoria y se leen o modifican esos bytes.
 * <p>
 * Cuando se declara una variable e inicializa,
 * en tiempo de ejecución se reserva la memoria necesaria
 * para almacenar el valor.
 * La dirección del primer byte será la dirección de la variable.
 * <p>
 * Por ejemplo:
 * <p>
 * int age = 49
 * <p>
 * variable: age (nombre) ---> 0x100000 (dirección en memoria) --> 49 (valor)
 * <p>
 * Pero podría darse el caso (no en Java) que el dato / valor guardado
 * (en la zona de la memoria indicada por la dirección)
 * sea también una dirección de memoria donde el valor está almacenado.
 * <p>
 * Este dato / valor (una dirección de memoria)
 * se denomina referencia o puntero.
 * <p>
 * Si una variable almacena (no un valor)
 * sino la referencia (o puntero) a donde se encuentra un valor,
 * se la denomina variable referencia o variable puntero.
 * <p>
 * En lenguajes como C o C++ existe la operación
 * para obtener la dirección donde se encuentra el valor --> & (referenciar)
 * <p>
 * // &age es una expresión que devuelve la dirección en memoria de la variable age
 * int* pointerToAge = &age
 * <p>
 * variable pointerToAge (nombre) ---> 0x200000 (dirección) ----> 0x100000 (valor, la dirección donde está el valor de age)
 * <p>
 * <p>
 * Del mismo modo, exite la operación de desreferenciar
 * (obtener el valor al que apunta una variable referencia) --> *
 * <p>
 * <p>
 * // *pointerToAge  es una expresión que devuelve el valor obtenido
 * // leyendo en la dirección almacenada en la variable pointerToAge
 * // Como la dirección era 0x100000
 * se habrá leído el valor 49 para inicializar copy
 * <p>
 * int copy = *pointerToAge
 * <p>
 * variable: copy (nombre) ---> 0x110000 (dirección) --> 49 (valor contenido)
 * <p>
 * <p>
 * <p>
 * En Java,
 * solamente las variables de tipos de datos primitivos
 * almacenan directamente el valor.
 * <p>
 * Las variables del resto de tipos
 * almacenan una referencia o puntero
 * a la dirección donde se encuentra el valor.
 * <p>
 * Para pasar de valores a referencias
 * las operaciones se denominan boxing y unboxing (wrappers)
 * <p>
 * // se reserva una zona de memoria en una dirección,
 * // allí se copia el valor de age y en refToAge se guarda la dirección
 * // Boxing
 * <p>
 * Integer refToAge = age
 * <p>
 * // automáticamente (sin desrefenciar manualmente)
 * // se obtiene el contenido en la dirección apuntada por refToAge
 * // y se COPIA (unboxing)
 * <p>
 * int copy = refToAge
 * <p>
 * <p>
 * La
 * <p>
 * int[] age = new int[0];
 * <p>
 * age[0] = 49;
 * <p>
 * int[] pointerToAge = age;
 * <p>
 * int copy = pointerToAge[0]; // 49
 * <p>
 * pointerToAge[0] = 50;  // age[0] es 50 tambien
 *
 *
 *
 *
 */


void pointerInJavaSimulatedByArrays() {

    int age = 49;

    // Crea un array de un solo elemento
    int[] ageArray = new int[1];
    ageArray[0] = age; // Copia del valor de age (49)

    // Copia de la referencia en la variable ageArray
    // a la variable pointerToAge
    int[] pointerToAge = ageArray;

    int copy = pointerToAge[0]; // 49

    pointerToAge[0] = 50;

    IO.println(ageArray[0]); // 50
}


void mainX() {

    int x = 15;

    Integer refToX = new Integer(x); // Boxing

    int copy = refToX.intValue(); // Unboxing

    IO.println(refToX); // 15
    IO.println(copy); // 15

    x = 20;

    IO.println(x); // 20

    // (referencia a una copia del valor de x y no directamente a x)
    IO.println(refToX); // 15
    IO.println(copy); // 15
}

void main() {
    pointerInJavaSimulatedByArrays();
}


