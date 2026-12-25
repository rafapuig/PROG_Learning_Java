/**
 * Paso por valor
 * ----------------------------------------------------------------------------------
 * En la llamada a la función greet
 * el llamador tiene que evaluar la expresión usada como argumento y obtener un valor.
 * <p>
 * Ese valor se almacena en la memoria en una determinada dirección (posición)
 * (como si fuera una variable) a este almacén lo denominamos parámetro actual.
 * <p>
 * Por cada llamada a la función se crea un almacén
 * para guardar en memoria el valor del parámetro de entrada
 * denominado parámetro formal.
 * <p>
 * Cuando se utiliza el mecanismo de paso por valor,
 * se COPIA el valor que tenemos almacenado en el parámetro actual
 * en la memoria reservada para el parámetro de entrada
 * correspondiente a la llamada invocada, parámetro formal.
 */

void greet(String name) {
    IO.println("Hola, " + name + "!");
}

void testGreet() {
    String name = "Perico Palotes";
    /* Al llamar a greet se crea un parámetro actual
     con el valor del argumento de llamada,
     Llamémosle actualGreetName1
     y se asigna el valor resultante de evaluar el argumento: Perico Palotes

     También se reserva memoria
     para almacenar el valor del parámetro de entrada (parámetro formal)
     llamémosle formalGreetName1
     El valor del parámetro actual actualGreetName1
     se copia en el parámetro formal formalGreetName1
     y dentro del cuerpo de la función greet
     se accede mediante el parámetro de entrada name
     */
    greet(name);

    String pedro = "Pedro Gado";
    /* Al retornar de la llamada a greet
     se libera la memoria reservada por actualGreetName1 y formalGreetName1

     Ahora, al llamar de nuevo a greet
     se crea de nuevo un parámetro actual con el valor del argumento de llamada
     llamémosle actualGreetName2
     y se asigna el valor resultado de evaluar el argumento: Pedro Gado

     También se reserva memoria
     para almacenar el valor del parámetro de entrada en esta nueva llamada
      (parámetro formal), llamémosle formalGreetName2
     El valor del parámetro actual actualGreetName2
     se copia en el parámetro formal formalGreetName2
     y dentro del cuerpo de la función greet en esta nueva llamada
     se accede igualmente mediante el parámetro de entrada name
     */
    greet(pedro);

    /* ¡Al haberse liberado la memoria usada por actualGreetName1 y formalGreetName1
    podría ser que se volviera a utilizar otra vez, las mismas direcciones de memoria,
    pero lo normal será que no!!!
     */

    /* Esto se entiende mejor si pensamos que la primera llamada a greet
    puede no haber finalizado y mientras se realiza otra llamada a la función greet
    Cada llamada tiene su parámetro formal correspondiente e independiente
     */
}

/**
 * El parámetro number recibe su valor mediante el mecanismo de paso por valor
 * una copia del valor del argumento de llamada
 */
void triple(int number) {
    // Aunque modificamos el valor del parámetro...
    // (no afectará al argumento)
    number = number * 3;
    IO.println("Number = " + number);
}

void callTriple() {
    int value = 5;
    // El paso es por valor,
    // el valor de la variable value se copia en el parámetro number
    triple(value);
    IO.println("Value = " + value);

    value = 10;
    triple(value);
    IO.println("Value = " + value);
}


long triple(long number) {
    number = number * 3;
    return number;
}

void callTriple2() {
    var value = 20L;
    value = triple(value);
    IO.println("Value = " + value); // 60
}


//--------------------- Intercambio de valores ----------------------

void swap(int a, int b) {
    int temp = a;
    a = b;
    b = temp;
}

void callSwap() {
    int x = 2;
    int y = 3;
    swap(x, y);
    IO.println("x = " + x); // 2
    IO.println("y = " + y); // 3
}

/**
 * No funciona tampoco,
 * se intercambian las referencias, no los valores
 */
void swap2(Integer a, Integer b) {
    Integer temp = a;
    a = b;
    b = temp;
}

void callSwap2() {
    Integer x = 5;
    Integer y = 10;
    swap2(x, y);
    IO.println("x = " + x); // 5
    IO.println("y = " + y); // 10
}

/**
 * Tampoco funciona si utilizamos una lista de argumentos variable
 * En este caso el intercambio se realiza en los elementos
 * del array local creado junto con la llamada a swap3
 * @param args lista de argumentos variable
 */
void swap3(int... args) {
    int temp = args[0];
    args[0] = args[1];
    args[1] = temp;
}

void callSwap3() {
    var x = 5;
    var y = 10;
    swap3(x, y);
    IO.println("x = " + x); // 5
    IO.println("y = " + y); // 10
}

void callSwap4() {
    var values = new int[]{4, 8};
    swap3(values);
    IO.println("x = " + values[0]);
    IO.println("y = " + values[1]);
}


/**
 * Mediante un objeto envolvente (wrapper) Wrapper
 * mutable si se pueden intercambiar
 * @param <T>
 */

class Wrapper<T> {

    // Valor almacenado por la caja
    T value;

    // Constructor de cajas
    Wrapper(T value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

/**
 * No funciona porque volvemos a intercambiar referencias
 */
<T> void swapWrong(Wrapper<T> a, Wrapper<T> b) {
    Wrapper<T> temp = a;
    a = b;
    b = temp;
}

/**
 * Esta version sí que funciona porque intercambia
 * los valores almacenados en las referencias
 * Pero es un paso por valor DE referencias
 */
<T> void swap(Wrapper<T> a, Wrapper<T> b) {
    T temp = a.value;
    a.value = b.value;
    b.value = temp;
}

void callSwap5() {
    var x = new Wrapper<>(10);
    var y = new Wrapper<>(20);

    swapWrong(x, y);

    IO.println("x = " + x);
    IO.println("y = " + y);
}

void callSwap6() {
    var x = new Wrapper<>(10);
    var y = new Wrapper<>(20);

    swap(x, y);

    IO.println("x = " + x);
    IO.println("y = " + y);
}


void main() {
    //testGreet();
    //callTriple();
    //callTriple2();
    //callSwap();
    //callSwap2();
    //callSwap3();
    //callSwap4();
    //callSwap5();
    callSwap6();
}