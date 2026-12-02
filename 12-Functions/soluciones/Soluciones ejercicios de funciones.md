# Soluciones: Funciones y modularización en Java

**Java 26 — 1.º DAW**

Las soluciones utilizan `void main()` como punto de entrada, métodos auxiliares y `IO.print()` / `IO.println()` para la entrada y salida.

Los métodos se muestran en el mismo archivo compacto de Java cuando es posible. En el proyecto de modularización se utilizan clases con métodos estáticos.

---

# Bloque 1. Definición e invocación de funciones

## Ejercicio 1. Operaciones matemáticas

```java
int sum(int first, int second) {
    return first + second;
}

int subtract(int first, int second) {
    return first - second;
}

int multiply(int first, int second) {
    return first * second;
}

double divide(double first, double second) {
    return first / second;
}

void main() {
    int first = Integer.parseInt(IO.readln("Introduce el primer número entero: "));
    int second = Integer.parseInt(IO.readln("Introduce el segundo número entero: "));

    IO.println("Suma: " + sum(first, second));
    IO.println("Resta: " + subtract(first, second));
    IO.println("Multiplicación: " + multiply(first, second));

    if (second != 0) {
        IO.println("División: " + divide(first, second));
    } else {
        IO.println("No se puede dividir entre cero.");
    }
}
```

La función `divide` recibe dos valores de tipo `double`, por lo que puede realizar divisiones con decimales.

La comprobación del divisor se realiza antes de invocar la función.

## Ejercicio 2. Conversor de unidades

```java
double celsiusToFahrenheit(double celsius) {
    return celsius * 9 / 5 + 32;
}

double fahrenheitToCelsius(double fahrenheit) {
    return (fahrenheit - 32) * 5 / 9;
}

double kilometersToMiles(double kilometers) {
    return kilometers * 0.621371;
}

double milesToKilometers(double miles) {
    return miles * 1.609344;
}

void main() {
    double celsius = Double.parseDouble(IO.readln("Temperatura en Celsius: "));
    double miles = Double.parseDouble(IO.readln("Distancia en millas: "));

    IO.println(celsius + " °C equivalen a "
            + celsiusToFahrenheit(celsius) + " °F");

    IO.println(miles + " millas equivalen a "
            + milesToKilometers(miles) + " kilómetros");

    double fahrenheit = Double.parseDouble(IO.readln("Temperatura en Fahrenheit: "));
    double kilometers = Double.parseDouble(IO.readln("Distancia en kilómetros: "));

    IO.println(fahrenheit + " °F equivalen a "
            + fahrenheitToCelsius(fahrenheit) + " °C");

    IO.println(kilometers + " kilómetros equivalen a "
            + kilometersToMiles(kilometers) + " millas");
}
```

Las cuatro funciones reciben un valor, realizan una operación y devuelven el resultado. No necesitan mostrar información por pantalla.

## Ejercicio 3. Números primos

```java
boolean isPrime(int number) {
    if (number < 2) {
        return false;
    }

    for (int divisor = 2; divisor <= number / divisor; divisor++) {
        if (number % divisor == 0) {
            return false;
        }
    }

    return true;
}

void main() {
    int number = Integer.parseInt(IO.readln("Introduce un número: "));

    if (isPrime(number)) {
        IO.println(number + " es primo.");
    } else {
        IO.println(number + " no es primo.");
    }

    IO.println("Números primos entre 1 y " + number + ":");

    for (int i = 1; i <= number; i++) {
        if (isPrime(i)) {
            IO.println(i);
        }
    }
}
```

La función devuelve `false` para todos los números menores que 2.

Para comprobar si un número es primo basta con buscar divisores hasta su raíz cuadrada. La condición `divisor <= number / divisor` evita tener que calcular la raíz cuadrada y evita ciertos problemas de desbordamiento que podría producir `divisor * divisor`.

El programa principal reutiliza `isPrime` para comprobar cada número del intervalo.

## Ejercicio 4. Estadísticas de un array

```java
int calculateSum(int[] numbers) {
    int sum = 0;

    for (int number : numbers) {
        sum += number;
    }

    return sum;
}

int findMinimum(int[] numbers) {
    int minimum = numbers[0];

    for (int number : numbers) {
        if (number < minimum) {
            minimum = number;
        }
    }

    return minimum;
}

int findMaximum(int[] numbers) {
    int maximum = numbers[0];

    for (int number : numbers) {
        if (number > maximum) {
            maximum = number;
        }
    }

    return maximum;
}

double calculateAverage(int[] numbers) {
    return (double) calculateSum(numbers) / numbers.length;
}

int countEven(int[] numbers) {
    int count = 0;

    for (int number : numbers) {
        if (number % 2 == 0) {
            count++;
        }
    }

    return count;
}

int countOdd(int[] numbers) {
    int count = 0;

    for (int number : numbers) {
        if (number % 2 != 0) {
            count++;
        }
    }

    return count;
}

void main() {
    int[] numbers = new int[20];

    for (int i = 0; i < numbers.length; i++) {
        numbers[i] = (int) (Math.random() * 100) + 1;
    }

    IO.println("Contenido del array:");

    for (int number : numbers) {
        IO.print(number + " ");
    }

    IO.println();
    IO.println("Suma: " + calculateSum(numbers));
    IO.println("Mínimo: " + findMinimum(numbers));
    IO.println("Máximo: " + findMaximum(numbers));
    IO.println("Media: " + calculateAverage(numbers));
    IO.println("Números pares: " + countEven(numbers));
    IO.println("Números impares: " + countOdd(numbers));
}
```

Se presupone que el array tiene al menos un elemento. Si se quisiera reutilizar estas funciones con arrays vacíos, habría que definir cómo tratar ese caso.

Observa que `calculateAverage` reutiliza `calculateSum`, evitando repetir el cálculo de la suma.

---

# Bloque 2. Pila de llamadas y paso de parámetros

## Ejercicio 5. Seguimiento de la pila de llamadas

### 1. ¿Qué función se ejecuta primero?

La primera función que comienza a ejecutarse es `main()`, porque es el punto de entrada del programa.

### 2. ¿Qué función invoca a `functionA()`?

La invoca `main()`.

### 3. ¿Qué función invoca a `functionC()`?

La invoca `functionB()`.

### 4. ¿En qué orden se muestran los mensajes?

```text
Inicio principal
Inicio A
Inicio B
Inicio C
Fin C
Fin B
Fin A
Fin principal
```

### 5. ¿Cuándo se elimina el marco de activación de `functionC()`?

Cuando `functionC()` termina su ejecución y devuelve el control a `functionB()`.

### 6. ¿Qué función está en la parte superior de la pila durante `functionC()`?

`functionC()`, porque es la última función invocada y todavía no ha terminado.

### Evolución de la pila

Se representa la parte superior de la pila arriba:

**Al entrar en `main`:**

```text
┌───────────────┐
│     main      │
└───────────────┘
```

**Después de invocar `functionA`:**

```text
┌───────────────┐
│  functionA    │
├───────────────┤
│     main      │
└───────────────┘
```

**Después de invocar `functionB`:**

```text
┌───────────────┐
│  functionB    │
├───────────────┤
│  functionA    │
├───────────────┤
│     main      │
└───────────────┘
```

**Después de invocar `functionC`:**

```text
┌───────────────┐
│  functionC    │
├───────────────┤
│  functionB    │
├───────────────┤
│  functionA    │
├───────────────┤
│     main      │
└───────────────┘
```

Cuando termina `functionC`, se elimina su marco de activación. Después sucede lo mismo con `functionB` y `functionA`, hasta que termina `main`.

## Ejercicio 6. Analizando los marcos de activación

### 1. ¿Cuántas veces se invoca `showNumber()`?

Dos veces.

### 2. ¿Cuántos marcos de activación se crean?

Se crean dos marcos de activación diferentes, uno por cada invocación.

No existen simultáneamente: la primera llamada termina antes de comenzar la segunda.

### 3. ¿Qué valor recibe `number`?

- Primera llamada: `5`.
- Segunda llamada: `6`.

### 4. ¿Qué valor tiene `result`?

- Primera llamada: `10`.
- Segunda llamada: `12`.

### 5. ¿Comparten la misma variable local?

No. Cada invocación tiene su propio marco de activación y, por tanto, su propia variable local `result`.

### 6. Pila durante la primera llamada

```text
┌────────────────────────┐
│ showNumber             │
│ number = 5             │
│ result = 10            │
├────────────────────────┤
│ process                │
│ number = 5             │
├────────────────────────┤
│ main                   │
│ value = 5              │
└────────────────────────┘
```

La segunda llamada tendrá un marco diferente:

```text
┌────────────────────────┐
│ showNumber             │
│ number = 6             │
│ result = 12            │
├────────────────────────┤
│ process                │
│ number = 5             │
├────────────────────────┤
│ main                   │
│ value = 5              │
└────────────────────────┘
```

## Ejercicio 7. Paso por valor

### Respuestas

1. Antes de invocar la función se muestra `10`.
2. El parámetro `number` recibe una copia del valor `10`.
3. La instrucción `number = 50` modifica únicamente la variable local del método.
4. La variable `value` conserva el valor `10`.
5. Java utiliza paso por valor. El parámetro recibe una copia del contenido de la variable original.

### Modificación para devolver el nuevo valor

```java
int changeNumber(int number) {
    number = 50;
    return number;
}

void main() {
    int value = 10;

    IO.println("Antes: " + value);

    value = changeNumber(value);

    IO.println("Después: " + value);
}
```

Ahora el resultado es:

```text
Antes: 10
Después: 50
```

La función no modifica directamente la variable original. Devuelve un valor y el programa principal lo asigna a `value`.

## Ejercicio 8. Modificación de arrays

### 1. ¿Qué resultado produce el programa?

```text
100
200
30
```

### 2. ¿Por qué se modifican los elementos del array original?

Porque el parámetro `numbers` recibe una copia del valor de referencia que permite acceder al mismo array que utiliza `values`.

Ambas referencias permiten modificar los mismos elementos.

### 3. ¿Java está utilizando paso por referencia?

No. Java siempre utiliza paso por valor.

Lo que se copia en este caso es el valor de la referencia al array.

### 4. ¿Qué recibe exactamente `numbers`?

Recibe una copia del valor de referencia que contiene `values`.

### 5. ¿Qué sucede si asignamos otro array al parámetro?

```java
numbers = new int[]{1, 2, 3};
```

El parámetro `numbers` pasa a referenciar un array nuevo, pero `values` continúa apuntando al array original.

La asignación no sustituye el array original.

### Comprobación experimental

```java
void modifyArray(int[] numbers) {
    numbers[0] = 100;
    numbers[1] = 200;

    numbers = new int[]{1, 2, 3};

    numbers[2] = 300;

    IO.println("Dentro de la función:");

    for (int number : numbers) {
        IO.println(number);
    }
}

void main() {
    int[] values = {10, 20, 30};

    modifyArray(values);

    IO.println("Array original:");

    for (int number : values) {
        IO.println(number);
    }
}
```

Resultado:

```text
Dentro de la función:
1
2
300
Array original:
100
200
30
```

Las primeras modificaciones afectan al array original. Después, el parámetro comienza a referenciar otro array y las modificaciones posteriores afectan únicamente a ese nuevo array.

## Ejercicio 9. Intercambiar dos valores

### 1. Intento utilizando dos parámetros `int`

```java
void swap(int first, int second) {
    int temporary = first;
    first = second;
    second = temporary;
}

void main() {
    int first = 10;
    int second = 20;

    swap(first, second);

    IO.println("Primero: " + first);
    IO.println("Segundo: " + second);
}
```

Resultado:

```text
Primero: 10
Segundo: 20
```

### 2. ¿Por qué no funciona?

Porque los parámetros `first` y `second` reciben copias de los valores originales.

El intercambio modifica únicamente esas copias.

### 3. Solución utilizando un array

```java
void swap(int[] numbers) {
    int temporary = numbers[0];
    numbers[0] = numbers[1];
    numbers[1] = temporary;
}

void main() {
    int[] values = {10, 20};

    swap(values);

    IO.println("Primero: " + values[0]);
    IO.println("Segundo: " + values[1]);
}
```

Resultado:

```text
Primero: 20
Segundo: 10
```

### 4. Diferencia entre las dos soluciones

En el primer caso se reciben dos valores enteros. Cada parámetro contiene una copia independiente.

En el segundo caso se recibe una copia de la referencia a un array. La función puede modificar los elementos del array original.

No es un paso por referencia: sigue siendo paso por valor.

## Ejercicio 10. Devolver varios resultados

```java
record Statistics(int sum, int minimum, int maximum, double average) {}

Statistics calculateStatistics(int[] numbers) {
    int sum = 0;
    int minimum = numbers[0];
    int maximum = numbers[0];

    for (int number : numbers) {
        sum += number;

        if (number < minimum) {
            minimum = number;
        }

        if (number > maximum) {
            maximum = number;
        }
    }

    double average = (double) sum / numbers.length;

    return new Statistics(sum, minimum, maximum, average);
}

void main() {
    int[] numbers = {8, 3, 12, 5, 9};

    Statistics statistics = calculateStatistics(numbers);

    IO.println("Suma: " + statistics.sum());
    IO.println("Mínimo: " + statistics.minimum());
    IO.println("Máximo: " + statistics.maximum());
    IO.println("Media: " + statistics.average());
}
```

Resultado:

```text
Suma: 37
Mínimo: 3
Máximo: 12
Media: 7.4
```

La función devuelve un único registro `Statistics` que contiene los cuatro resultados.

Los componentes del registro se consultan mediante sus métodos de acceso: `sum()`, `minimum()`, `maximum()` y `average()`.

---

# Bloque 3. Recursividad

## Ejercicio 11. Cuenta atrás recursiva

```java
void countdown(int number) {
    if (number < 0) {
        return;
    }

    IO.println(number);

    countdown(number - 1);
}

void main() {
    countdown(5);
}
```

### Caso base

El caso base se alcanza cuando `number` es menor que cero. En ese momento, la función termina sin realizar otra llamada recursiva.

### Caso recursivo

Mientras el número sea cero o positivo, se muestra y se invoca de nuevo la función con `number - 1`.

### Pila de llamadas para `countdown(3)`

Las llamadas se producen en este orden:

```text
countdown(3)
countdown(2)
countdown(1)
countdown(0)
countdown(-1)
```

Cuando se alcanza `countdown(-1)`, comienza el retorno:

```text
countdown(-1) termina
countdown(0) termina
countdown(1) termina
countdown(2) termina
countdown(3) termina
```

Los marcos se crean desde la primera llamada hasta alcanzar el caso base. Se eliminan en orden inverso.

## Ejercicio 12. Cuenta progresiva

```java
void countUp(int start, int end) {
    if (start > end) {
        return;
    }

    IO.println(start);

    countUp(start + 1, end);
}

void main() {
    countUp(3, 7);
}
```

Resultado:

```text
3
4
5
6
7
```

Si el valor inicial es mayor que el final, la función no muestra nada y termina inmediatamente.

Esto se consigue con el caso base:

```java
if (start > end) {
    return;
}
```

## Ejercicio 13. Suma de los primeros N números

### Versión recursiva

```java
int sumNumbers(int number) {
    if (number == 0) {
        return 0;
    }

    return number + sumNumbers(number - 1);
}
```

### Versión iterativa

```java
int sumNumbersIterative(int number) {
    int sum = 0;

    for (int i = 1; i <= number; i++) {
        sum += i;
    }

    return sum;
}
```

### Programa principal

```java
void main() {
    int number = Integer.parseInt(IO.readln("Introduce un número: "));

    if (number < 0) {
        IO.println("El número debe ser positivo o cero.");
        return;
    }

    IO.println("Resultado recursivo: " + sumNumbers(number));
    IO.println("Resultado iterativo: " + sumNumbersIterative(number));
}
```

Para `number = 5`, ambas funciones devuelven `15`.

La versión recursiva realiza llamadas sucesivas y utiliza la pila de llamadas. La versión iterativa utiliza un bucle y no necesita crear una llamada por cada número.

## Ejercicio 14. Factorial

```java
long factorial(int number) {
    if (number == 0) {
        return 1;
    }

    return number * factorial(number - 1);
}

void main() {
    int number = Integer.parseInt(IO.readln("Introduce un número entre 0 y 20: "));

    if (number < 0 || number > 20) {
        IO.println("El número debe estar entre 0 y 20.");
        return;
    }

    IO.println("Factorial: " + factorial(number));
}
```

El caso base es:

```java
if (number == 0) {
    return 1;
}
```

El caso recursivo es:

```java
return number * factorial(number - 1);
```

El límite superior es 20 porque `20!` cabe en un `long`, pero `21!` supera su capacidad.

## Ejercicio 15. Potencia recursiva

```java
long power(int base, int exponent) {
    if (exponent == 0) {
        return 1;
    }

    return base * power(base, exponent - 1);
}

void main() {
    int base = Integer.parseInt(IO.readln("Introduce la base: "));
    int exponent = Integer.parseInt(IO.readln("Introduce el exponente: "));

    if (exponent < 0) {
        IO.println("El exponente debe ser no negativo.");
        return;
    }

    IO.println("Resultado: " + power(base, exponent));
}
```

Para calcular `2^5`, se producen las siguientes llamadas:

```text
power(2, 5)
    2 * power(2, 4)
        2 * power(2, 3)
            2 * power(2, 2)
                2 * power(2, 1)
                    2 * power(2, 0)
```

La última llamada devuelve `1`. A partir de ahí, se resuelven las operaciones pendientes:

```text
2 * 1  = 2
2 * 2  = 4
2 * 4  = 8
2 * 8  = 16
2 * 16 = 32
```

Esta implementación puede producir desbordamiento numérico si el resultado no cabe en un `long`.

## Ejercicio 16. Suma de los dígitos

```java
int sumDigits(int number) {
    if (number < 10) {
        return number;
    }

    return number % 10 + sumDigits(number / 10);
}

void main() {
    int number = Integer.parseInt(IO.readln("Introduce un número positivo: "));

    if (number < 0) {
        IO.println("El número debe ser positivo.");
        return;
    }

    IO.println("Suma de los dígitos: " + sumDigits(number));
}
```

Para `5832`:

```text
sumDigits(5832)
    2 + sumDigits(583)
        3 + sumDigits(58)
            8 + sumDigits(5)
```

El caso base devuelve `5`.

Por tanto:

```text
2 + 3 + 8 + 5 = 18
```

La solución también devuelve correctamente `0` cuando el número introducido es cero.

## Ejercicio 17. Máximo de un array mediante recursividad

```java
int findMaximum(int[] numbers, int position) {
    if (position == numbers.length - 1) {
        return numbers[position];
    }

    int maximumRest = findMaximum(numbers, position + 1);

    if (numbers[position] > maximumRest) {
        return numbers[position];
    }

    return maximumRest;
}

void main() {
    int[] numbers = {8, 3, 12, 5, 9};

    IO.println("Máximo: " + findMaximum(numbers, 0));
}
```

Resultado:

```text
Máximo: 12
```

### Caso base

Cuando `position` alcanza la última posición del array, se devuelve ese elemento.

### Caso recursivo

Se calcula el máximo del resto del array y se compara con el elemento actual.

La función devuelve el mayor de ambos valores.

Se presupone que el array no está vacío y que la posición inicial es válida.

## Ejercicio 18. Desbordamiento de pila

### 1. ¿Cuál de los dos programas termina correctamente?

El programa B termina correctamente porque tiene un caso base que detiene las llamadas recursivas.

### 2. ¿Cuál puede producir un `StackOverflowError`?

El programa A.

### 3. ¿Por qué?

Porque realiza llamadas recursivas sin una condición que permita detenerlas.

Cada llamada genera un nuevo marco de activación y los anteriores permanecen pendientes de finalizar.

Finalmente, la pila puede quedarse sin espacio.

### 4. ¿Qué función desempeña la condición `number == 0`?

Es el caso base. Cuando se alcanza, la función ejecuta `return` y deja de realizar nuevas llamadas.

### 5. ¿Qué sucedería si eliminásemos esa condición?

El programa B también realizaría llamadas recursivas indefinidamente:

```text
repeat(5)
repeat(4)
repeat(3)
repeat(2)
repeat(1)
repeat(0)
repeat(-1)
repeat(-2)
...
```

### Modificación del programa A

```java
void repeat(int number) {
    if (number > 10) {
        return;
    }

    IO.println(number);
    repeat(number + 1);
}

void main() {
    repeat(1);
}
```

Ahora el programa termina cuando alcanza el valor 11.

---

# Bloque 4. Sobrecarga de funciones

## Ejercicio 19. Sobrecarga de operaciones

```java
int sum(int first, int second) {
    return first + second;
}

int sum(int first, int second, int third) {
    return first + second + third;
}

double sum(double first, double second) {
    return first + second;
}

int sum(int[] numbers) {
    int result = 0;

    for (int number : numbers) {
        result += number;
    }

    return result;
}

void main() {
    IO.println(sum(5, 3));
    IO.println(sum(5, 3, 2));
    IO.println(sum(5.5, 3.2));

    int[] numbers = {1, 2, 3, 4, 5};

    IO.println(sum(numbers));
}
```

Resultado:

```text
8
10
8.7
15
```

Java selecciona la versión adecuada atendiendo a la lista de parámetros de cada llamada:

- Dos argumentos `int`: primera versión.
- Tres argumentos `int`: segunda versión.
- Dos argumentos `double`: tercera versión.
- Un argumento de tipo `int[]`: cuarta versión.

La sobrecarga permite utilizar un mismo nombre para operaciones relacionadas que reciben distintos tipos o cantidades de parámetros.

## Ejercicio 20. Sobrecarga de áreas

El ejercicio tiene una dificultad importante: un rectángulo y un triángulo necesitan dos valores reales, por lo que no se pueden distinguir mediante una sobrecarga que reciba únicamente dos `double`.

Una solución consiste en utilizar registros diferentes para representar las figuras.

```java
record Circle(double radius) {}

record Triangle(double base, double height) {}

double calculateArea(double side) {
    return side * side;
}

double calculateArea(double width, double height) {
    return width * height;
}

double calculateArea(Circle circle) {
    return Math.PI * circle.radius() * circle.radius();
}

double calculateArea(Triangle triangle) {
    return triangle.base() * triangle.height() / 2;
}

void main() {
    double side = 5;

    double rectangleWidth = 6;
    double rectangleHeight = 4;

    Circle circle = new Circle(3);

    Triangle triangle = new Triangle(8, 5);

    IO.println("Área del cuadrado: " + calculateArea(side));

    IO.println("Área del rectángulo: "
            + calculateArea(rectangleWidth, rectangleHeight));

    IO.println("Área del círculo: " + calculateArea(circle));

    IO.println("Área del triángulo: " + calculateArea(triangle));
}
```

Las listas de parámetros son diferentes:

- `calculateArea(double)`
- `calculateArea(double, double)`
- `calculateArea(Circle)`
- `calculateArea(Triangle)`

Por tanto, las cuatro funciones constituyen una sobrecarga válida.

## Ejercicio 21. ¿Es válida esta sobrecarga?

### Caso A

<ins>Válida.</ins>

Las funciones tienen el mismo nombre, pero reciben parámetros de tipos diferentes:

```java
calculate(int)
calculate(double)
```

### Caso B

<ins>Válida.</ins>

Las funciones tienen diferente número de parámetros:

```java
calculate(int)
calculate(int, int)
```

### Caso C

<ins>No válida.</ins>

Las dos funciones tienen exactamente la misma lista de parámetros:

```java
calculate(int)
calculate(int)
```

El tipo de retorno no permite distinguir dos funciones sobrecargadas.

### Caso D

<ins>Válida.</ins>

Las listas de parámetros son diferentes:

```java
calculate(int, double)
calculate(double, int)
```

El orden y el tipo de los parámetros forman parte de la firma utilizada para distinguir las sobrecargas.

### Caso E

<ins>No válida.</ins>

Las dos funciones reciben dos parámetros `int`.

Cambiar los nombres de los parámetros no crea una sobrecarga diferente.

La firma no incluye los nombres de los parámetros.

---

# Bloque 5. Diseño procedural: divide y vencerás

## Ejercicio 22. Analizador de números

```java
boolean isEven(int number) {
    return number % 2 == 0;
}

boolean isPrime(int number) {
    if (number < 2) {
        return false;
    }

    for (int divisor = 2; divisor <= number / divisor; divisor++) {
        if (number % divisor == 0) {
            return false;
        }
    }

    return true;
}

int sumDigits(int number) {
    number = Math.abs(number);

    int sum = 0;

    while (number > 0) {
        sum += number % 10;
        number /= 10;
    }

    return sum;
}

int countDigits(int number) {
    number = Math.abs(number);

    if (number == 0) {
        return 1;
    }

    int count = 0;

    while (number > 0) {
        count++;
        number /= 10;
    }

    return count;
}

int reverseNumber(int number) {
    int sign = number < 0 ? -1 : 1;
    number = Math.abs(number);

    int reversed = 0;

    while (number > 0) {
        reversed = reversed * 10 + number % 10;
        number /= 10;
    }

    return reversed * sign;
}

long factorial(int number) {
    long result = 1;

    for (int i = 2; i <= number; i++) {
        result *= i;
    }

    return result;
}

void main() {
    int number = Integer.parseInt(IO.readln("Introduce un número entero positivo: "));

    if (number < 0) {
        IO.println("El número debe ser positivo.");
        return;
    }

    IO.println("¿Es par?: " + isEven(number));
    IO.println("¿Es primo?: " + isPrime(number));
    IO.println("Suma de sus dígitos: " + sumDigits(number));
    IO.println("Número de dígitos: " + countDigits(number));
    IO.println("Número invertido: " + reverseNumber(number));

    if (number <= 20) {
        IO.println("Factorial: " + factorial(number));
    } else {
        IO.println("No se calcula el factorial: el número supera el límite admitido.");
    }
}
```

Cada función tiene una responsabilidad concreta:

- `isEven`: comprueba si el número es par.
- `isPrime`: comprueba si es primo.
- `sumDigits`: suma sus dígitos.
- `countDigits`: cuenta sus dígitos.
- `reverseNumber`: invierte sus cifras.
- `factorial`: calcula el factorial.

El programa principal coordina las operaciones y muestra los resultados.

La función `factorial` utiliza un bucle, aunque también podría implementarse de forma recursiva.

## Ejercicio 23. Gestión de notas

Una posible solución utiliza un array de estudiantes y un array de calificaciones por estudiante.

Se presupone que todos los estudiantes tienen el mismo número de asignaturas y que cada estudiante tiene al menos una calificación.

```java
record Student(String name, double[] grades) {}

double calculateStudentAverage(Student student) {
    double sum = 0;

    for (double grade : student.grades()) {
        sum += grade;
    }

    return sum / student.grades().length;
}

double calculateClassAverage(Student[] students) {
    double sum = 0;

    for (Student student : students) {
        sum += calculateStudentAverage(student);
    }

    return sum / students.length;
}

int findBestStudent(Student[] students) {
    int bestIndex = 0;

    for (int i = 1; i < students.length; i++) {
        if (calculateStudentAverage(students[i])
                > calculateStudentAverage(students[bestIndex])) {
            bestIndex = i;
        }
    }

    return bestIndex;
}

int findWorstStudent(Student[] students) {
    int worstIndex = 0;

    for (int i = 1; i < students.length; i++) {
        if (calculateStudentAverage(students[i])
                < calculateStudentAverage(students[worstIndex])) {
            worstIndex = i;
        }
    }

    return worstIndex;
}

int countPassedStudents(Student[] students) {
    int count = 0;

    for (Student student : students) {
        if (calculateStudentAverage(student) >= 5) {
            count++;
        }
    }

    return count;
}

double[] calculateSubjectAverages(Student[] students) {
    int subjectCount = students[0].grades().length;

    double[] averages = new double[subjectCount];

    for (int subject = 0; subject < subjectCount; subject++) {
        double sum = 0;

        for (Student student : students) {
            sum += student.grades()[subject];
        }

        averages[subject] = sum / students.length;
    }

    return averages;
}

void showStudents(Student[] students) {
    for (Student student : students) {
        IO.println(student.name());

        for (double grade : student.grades()) {
            IO.print(grade + " ");
        }

        IO.println();
        IO.println("Media: " + calculateStudentAverage(student));
    }
}

void main() {
    Student[] students = {
        new Student("Ana", new double[]{7, 8, 6}),
        new Student("Luis", new double[]{4, 5, 3}),
        new Student("Marta", new double[]{9, 8, 10}),
        new Student("Pablo", new double[]{6, 5, 7}),
        new Student("Lucía", new double[]{3, 4, 5}),
        new Student("Carlos", new double[]{8, 7, 9}),
        new Student("Elena", new double[]{5, 6, 5}),
        new Student("Mario", new double[]{2, 3, 4}),
        new Student("Sara", new double[]{10, 9, 8}),
        new Student("David", new double[]{6, 7, 6})
    };

    showStudents(students);

    IO.println("Media de la clase: " + calculateClassAverage(students));

    int best = findBestStudent(students);
    int worst = findWorstStudent(students);

    IO.println("Mejor estudiante: " + students[best].name());
    IO.println("Peor estudiante: " + students[worst].name());

    IO.println("Estudiantes aprobados: " + countPassedStudents(students));

    double[] subjectAverages = calculateSubjectAverages(students);

    IO.println("Asignaturas con media inferior a 5:");

    for (int i = 0; i < subjectAverages.length; i++) {
        if (subjectAverages[i] < 5) {
            IO.println("Asignatura " + (i + 1) + ": " + subjectAverages[i]);
        }
    }
}
```

### Observaciones

`calculateClassAverage` calcula la media de las medias individuales. Esto equivale a la media de todas las notas cuando todos los estudiantes tienen el mismo número de asignaturas.

`findBestStudent` y `findWorstStudent` devuelven la posición del estudiante dentro del array. De esta manera, el programa principal puede obtener su nombre.

`calculateSubjectAverages` devuelve un array con las medias de cada asignatura.

## Ejercicio 24. Cajero automático

Como los registros no permiten modificar sus componentes, las funciones `deposit` y `withdraw` devuelven una nueva cuenta con el saldo actualizado.

```java
record Account(String number, String owner, double balance) {}

void showMenu() {
    IO.println();
    IO.println("1. Consultar saldo");
    IO.println("2. Ingresar dinero");
    IO.println("3. Retirar dinero");
    IO.println("4. Mostrar datos de la cuenta");
    IO.println("5. Salir");
}

void showBalance(Account account) {
    IO.println("Saldo disponible: " + account.balance() + " euros");
}

Account deposit(Account account, double amount) {
    if (amount <= 0) {
        IO.println("La cantidad debe ser positiva.");
        return account;
    }

    return new Account(
            account.number(),
            account.owner(),
            account.balance() + amount
    );
}

Account withdraw(Account account, double amount) {
    if (amount <= 0) {
        IO.println("La cantidad debe ser positiva.");
        return account;
    }

    if (amount > account.balance()) {
        IO.println("No hay saldo suficiente.");
        return account;
    }

    return new Account(
            account.number(),
            account.owner(),
            account.balance() - amount
    );
}

void showAccount(Account account) {
    IO.println("Número de cuenta: " + account.number());
    IO.println("Titular: " + account.owner());
    IO.println("Saldo: " + account.balance() + " euros");
}

void main() {
    Account account = new Account("ES123456", "Ana García", 500);

    int option;

    do {
        showMenu();

        option = Integer.parseInt(IO.readln("Selecciona una opción: "));

        switch (option) {
            case 1 -> showBalance(account);

            case 2 -> {
                double amount = Double.parseDouble(
                        IO.readln("Cantidad que deseas ingresar: ")
                );

                account = deposit(account, amount);
            }

            case 3 -> {
                double amount = Double.parseDouble(
                        IO.readln("Cantidad que deseas retirar: ")
                );

                account = withdraw(account, amount);
            }

            case 4 -> showAccount(account);

            case 5 -> IO.println("Hasta pronto.");

            default -> IO.println("Opción no válida.");
        }

    } while (option != 5);
}
```

La parte fundamental es esta:

```java
account = deposit(account, amount);
```

La función no modifica el registro recibido. Construye otro registro y lo devuelve.

El programa principal actualiza la variable `account` para que apunte al nuevo registro.

Lo mismo sucede con las retiradas.

---

# Bloque 6. Acoplamiento, cohesión y modularización

## Ejercicio 25. Refactorización de un programa

Una posible solución es:

```java
double calculateSum(double[] grades) {
    double sum = 0;

    for (double grade : grades) {
        sum += grade;
    }

    return sum;
}

double findMinimum(double[] grades) {
    double minimum = grades[0];

    for (double grade : grades) {
        if (grade < minimum) {
            minimum = grade;
        }
    }

    return minimum;
}

double findMaximum(double[] grades) {
    double maximum = grades[0];

    for (double grade : grades) {
        if (grade > maximum) {
            maximum = grade;
        }
    }

    return maximum;
}

double calculateAverage(double[] grades) {
    return calculateSum(grades) / grades.length;
}

int countPassed(double[] grades) {
    int count = 0;

    for (double grade : grades) {
        if (grade >= 5) {
            count++;
        }
    }

    return count;
}

int countFailed(double[] grades) {
    int count = 0;

    for (double grade : grades) {
        if (grade < 5) {
            count++;
        }
    }

    return count;
}

void main() {
    double[] grades = {7.5, 4.2, 8.0, 3.5, 9.1, 6.0};

    IO.println("Suma: " + calculateSum(grades));
    IO.println("Mínimo: " + findMinimum(grades));
    IO.println("Máximo: " + findMaximum(grades));
    IO.println("Media: " + calculateAverage(grades));
    IO.println("Aprobados: " + countPassed(grades));
    IO.println("Suspensos: " + countFailed(grades));
}
```

### 1. ¿Qué responsabilidades tenía el programa original?

- Calcular la suma.
- Buscar el mínimo.
- Buscar el máximo.
- Calcular la media.
- Contar los aprobados.
- Contar los suspensos.
- Mostrar los resultados.

### 2. ¿Por qué conviene dividirlo?

Porque cada operación puede realizarse de forma independiente y reutilizarse en otros programas.

### 3. ¿Ha aumentado la cohesión?

Sí. Cada función se ocupa de una tarea concreta y relacionada.

### 4. ¿Ha disminuido el acoplamiento?

Las funciones dependen de los datos que reciben mediante parámetros y no de variables externas.

Esto facilita su reutilización.

### 5. ¿Qué ventajas tiene ahora?

- Las funciones son más fáciles de comprender.
- Se pueden probar de forma independiente.
- Se pueden reutilizar.
- Los errores son más fáciles de localizar.
- El programa principal resulta más sencillo.

## Ejercicio 26. Detectar problemas de cohesión

### 1. ¿Qué tareas realiza la función?

Realiza tres tareas:

- Calcula y muestra la media de la clase.
- Muestra los estudiantes suspensos.
- Muestra el número de estudiantes.

### 2. ¿Están relacionadas?

Todas tienen relación con la información de los estudiantes, pero representan responsabilidades diferentes.

### 3. ¿Tiene cohesión alta o baja?

Tiene una cohesión mejorable, porque concentra varias responsabilidades que podrían separarse.

### 4. Solución refactorizada

Para que el ejemplo sea completo, definimos el registro `Student`:

```java
record Student(String name, double average) {}
```

Funciones independientes:

```java
double calculateClassAverage(Student[] students) {
    double total = 0;

    for (Student student : students) {
        total += student.average();
    }

    return total / students.length;
}

void showFailedStudents(Student[] students) {
    for (Student student : students) {
        if (student.average() < 5) {
            IO.println("Suspenso: " + student.name());
        }
    }
}

int countStudents(Student[] students) {
    return students.length;
}

void main() {
    Student[] students = {
        new Student("Ana", 7.5),
        new Student("Luis", 4.2),
        new Student("Marta", 8.0),
        new Student("Pablo", 3.5)
    };

    IO.println("Media de la clase: "
            + calculateClassAverage(students));

    showFailedStudents(students);

    IO.println("Número de estudiantes: "
            + countStudents(students));
}
```

Cada función tiene una responsabilidad concreta:

- `calculateClassAverage` calcula una media.
- `showFailedStudents` muestra los estudiantes suspensos.
- `countStudents` devuelve el número de estudiantes.

El programa principal coordina las llamadas.

## Ejercicio 27. Detectar problemas de acoplamiento

### 1. ¿De qué variable depende `calculateSum`?

Depende directamente de la variable global `numbers`.

### 2. ¿De qué variable depende `calculateAverage`?

Depende de `numbers` y también de `calculateSum`.

### 3. ¿Qué sucede si queremos utilizar otro array?

No podemos indicar directamente qué array queremos utilizar. Tendríamos que modificar la variable global o cambiar las funciones.

Esto dificulta su reutilización.

### 4. Solución utilizando parámetros

```java
int calculateSum(int[] numbers) {
    int sum = 0;

    for (int number : numbers) {
        sum += number;
    }

    return sum;
}

double calculateAverage(int[] numbers) {
    return (double) calculateSum(numbers) / numbers.length;
}

void main() {
    int[] firstNumbers = {10, 20, 30, 40, 50};
    int[] secondNumbers = {5, 15, 25};

    IO.println("Suma del primer array: "
            + calculateSum(firstNumbers));

    IO.println("Media del primer array: "
            + calculateAverage(firstNumbers));

    IO.println("Suma del segundo array: "
            + calculateSum(secondNumbers));

    IO.println("Media del segundo array: "
            + calculateAverage(secondNumbers));
}
```

Ahora las funciones pueden trabajar con cualquier array que reciban como argumento.

La segunda versión tiene menos dependencias externas y es más reutilizable.

---

# Bloque 7. Proyecto de modularización

## Ejercicio 28. Gestión de una tienda

Una solución completa puede organizarse en cuatro archivos:

- `Main.java`
- `ProductModule.java`
- `SalesModule.java`
- `ReportModule.java`

Los registros `Product` y `Sale` se declaran en archivos independientes para que puedan utilizarse desde los distintos módulos.

### Product.java

```java
public record Product(String name, double price, int stock) {}
```

### Sale.java

```java
public record Sale(String productName, int units, double amount) {}
```

### ProductModule.java

```java
public class ProductModule {

    public static void showCatalog(Product[] products) {
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null) {
                Product product = products[i];

                System.out.println(
                        i + " - " + product.name()
                        + " | Precio: " + product.price()
                        + " | Stock: " + product.stock()
                );
            }
        }
    }

    public static int findProduct(Product[] products, String name) {
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null
                    && products[i].name().equalsIgnoreCase(name)) {
                return i;
            }
        }

        return -1;
    }

    public static double calculateInventoryValue(Product[] products) {
        double total = 0;

        for (Product product : products) {
            if (product != null) {
                total += product.price() * product.stock();
            }
        }

        return total;
    }

    public static boolean addStock(
            Product[] products,
            int index,
            int units
    ) {
        if (index < 0 || index >= products.length
                || products[index] == null || units <= 0) {
            return false;
        }

        Product product = products[index];

        products[index] = new Product(
                product.name(),
                product.price(),
                product.stock() + units
        );

        return true;
    }

    public static boolean removeStock(
            Product[] products,
            int index,
            int units
    ) {
        if (index < 0 || index >= products.length
                || products[index] == null || units <= 0) {
            return false;
        }

        Product product = products[index];

        if (units > product.stock()) {
            return false;
        }

        products[index] = new Product(
                product.name(),
                product.price(),
                product.stock() - units
        );

        return true;
    }
}
```

### SalesModule.java

```java
public class SalesModule {

    public static double calculateSaleAmount(Product product, int units) {
        return product.price() * units;
    }

    public static boolean registerSale(
            Product[] products,
            Sale[] sales,
            int saleCount,
            int productIndex,
            int units
    ) {
        if (productIndex < 0 || productIndex >= products.length
                || products[productIndex] == null
                || units <= 0
                || saleCount >= sales.length) {
            return false;
        }

        Product product = products[productIndex];

        if (units > product.stock()) {
            return false;
        }

        double amount = calculateSaleAmount(product, units);

        if (!ProductModule.removeStock(products, productIndex, units)) {
            return false;
        }

        sales[saleCount] = new Sale(product.name(), units, amount);

        return true;
    }

    public static double calculateTotalSales(Sale[] sales, int saleCount) {
        double total = 0;

        for (int i = 0; i < saleCount; i++) {
            total += sales[i].amount();
        }

        return total;
    }

    public static void showSalesHistory(Sale[] sales, int saleCount) {
        for (int i = 0; i < saleCount; i++) {
            Sale sale = sales[i];

            IO.println(
                    sale.productName()
                    + " | Unidades: " + sale.units()
                    + " | Importe: " + sale.amount()
            );
        }
    }
}
```

### ReportModule.java

```java
public class ReportModule {

    public static int findProductWithMostStock(Product[] products) {
        int bestIndex = -1;

        for (int i = 0; i < products.length; i++) {
            if (products[i] != null
                    && (bestIndex == -1
                    || products[i].stock() > products[bestIndex].stock())) {
                bestIndex = i;
            }
        }

        return bestIndex;
    }

    public static int findMostExpensiveProduct(Product[] products) {
        int bestIndex = -1;

        for (int i = 0; i < products.length; i++) {
            if (products[i] != null
                    && (bestIndex == -1
                    || products[i].price() > products[bestIndex].price())) {
                bestIndex = i;
            }
        }

        return bestIndex;
    }

    public static String findBestSellingProduct(
            Sale[] sales,
            int saleCount
    ) {
        if (saleCount == 0) {
            return null;
        }

        String bestName = null;
        int bestUnits = 0;

        for (int i = 0; i < saleCount; i++) {
            String name = sales[i].productName();
            int units = 0;

            for (int j = 0; j < saleCount; j++) {
                if (sales[j].productName().equals(name)) {
                    units += sales[j].units();
                }
            }

            if (units > bestUnits) {
                bestUnits = units;
                bestName = name;
            }
        }

        return bestName;
    }

    public static double calculateAverageSale(
            Sale[] sales,
            int saleCount
    ) {
        if (saleCount == 0) {
            return 0;
        }

        return SalesModule.calculateTotalSales(sales, saleCount)
                / saleCount;
    }
}
```

### Main.java

En este ejemplo se utilizan métodos de `IO` en el programa principal. Los métodos de los módulos utilizan `System.out.println` únicamente para simplificar la separación entre archivos: si se desea mantener la entrada y salida mediante `IO`, se pueden trasladar también esas instrucciones al programa principal o adaptar los módulos al mecanismo de entrada/salida utilizado en el proyecto.

```java
public class Main {

    static void showMenu() {
        IO.println();
        IO.println("1. Mostrar catálogo");
        IO.println("2. Buscar producto");
        IO.println("3. Añadir stock");
        IO.println("4. Registrar venta");
        IO.println("5. Valor del inventario");
        IO.println("6. Historial de ventas");
        IO.println("7. Estadísticas");
        IO.println("8. Salir");
    }

    public static void main(String[] args) {
        Product[] products = {
                new Product("Teclado", 25.50, 10),
                new Product("Ratón", 15.00, 20),
                new Product("Monitor", 180.00, 5),
                new Product("Auriculares", 35.00, 12)
        };

        Sale[] sales = new Sale[100];
        int saleCount = 0;

        int option;

        do {
            showMenu();

            option = Integer.parseInt(
                    IO.readln("Selecciona una opción: ")
            );

            switch (option) {
                case 1 -> ProductModule.showCatalog(products);

                case 2 -> {
                    String name = IO.readln("Nombre del producto: ");

                    int index = ProductModule.findProduct(products, name);

                    if (index == -1) {
                        IO.println("Producto no encontrado.");
                    } else {
                        IO.println(products[index]);
                    }
                }

                case 3 -> {
                    String name = IO.readln("Nombre del producto: ");

                    int index = ProductModule.findProduct(products, name);

                    if (index == -1) {
                        IO.println("Producto no encontrado.");
                    } else {
                        int units = Integer.parseInt(
                                IO.readln("Unidades que deseas añadir: ")
                        );

                        if (ProductModule.addStock(products, index, units)) {
                            IO.println("Stock actualizado.");
                        } else {
                            IO.println("No se ha podido actualizar el stock.");
                        }
                    }
                }

                case 4 -> {
                    ProductModule.showCatalog(products);

                    int index = Integer.parseInt(
                            IO.readln("Índice del producto: ")
                    );

                    int units = Integer.parseInt(
                            IO.readln("Unidades que deseas comprar: ")
                    );

                    if (SalesModule.registerSale(
                            products, sales, saleCount, index, units
                    )) {
                        saleCount++;
                        IO.println("Venta registrada.");
                    } else {
                        IO.println("No se ha podido registrar la venta.");
                    }
                }

                case 5 -> IO.println(
                        "Valor del inventario: "
                        + ProductModule.calculateInventoryValue(products)
                );

                case 6 -> SalesModule.showSalesHistory(sales, saleCount);

                case 7 -> {
                    int mostStock = ReportModule.findProductWithMostStock(products);
                    int mostExpensive = ReportModule.findMostExpensiveProduct(products);

                    if (mostStock != -1) {
                        IO.println(
                                "Producto con mayor stock: "
                                + products[mostStock].name()
                        );
                    }

                    if (mostExpensive != -1) {
                        IO.println(
                                "Producto más caro: "
                                + products[mostExpensive].name()
                        );
                    }

                    String bestSelling = ReportModule.findBestSellingProduct(
                            sales, saleCount
                    );

                    IO.println(
                            "Producto más vendido: "
                            + (bestSelling == null ? "Sin ventas" : bestSelling)
                    );

                    IO.println(
                            "Importe medio de las ventas: "
                            + ReportModule.calculateAverageSale(sales, saleCount)
                    );
                }

                case 8 -> IO.println("Cerrando la aplicación...");

                default -> IO.println("Opción no válida.");
            }

        } while (option != 8);
    }
}
```

### Observaciones sobre la solución

**1. Separación de responsabilidades**

- `ProductModule` contiene las operaciones relacionadas con los productos.
- `SalesModule` contiene las operaciones relacionadas con las ventas.
- `ReportModule` contiene las operaciones de consulta y estadísticas.
- `Main` coordina la aplicación.

**2. Paso de parámetros**

Las funciones reciben los arrays y los datos que necesitan. No dependen de variables globales.

**3. Inmutabilidad de los registros**

Cuando cambia el stock, se construye un nuevo registro `Product` y se sustituye el elemento correspondiente del array.

**4. Acoplamiento**

Los módulos están relacionados entre sí, pero cada uno concentra una responsabilidad. Por ejemplo, `SalesModule` utiliza `ProductModule` para actualizar el inventario.

**5. Limitaciones**

La solución es una implementación didáctica. No contempla persistencia de datos, gestión de errores de entrada, impuestos, descuentos ni identificación única de productos.

---

# Bloque 8. Retos adicionales

## Reto 1. Torres de Hanoi

```java
void hanoi(int disks, char origin, char destination, char auxiliary) {
    if (disks == 1) {
        IO.println("Mover disco de " + origin + " a " + destination);
        return;
    }

    hanoi(disks - 1, origin, auxiliary, destination);

    IO.println("Mover disco de " + origin + " a " + destination);

    hanoi(disks - 1, auxiliary, destination, origin);
}

void main() {
    int disks = Integer.parseInt(IO.readln("Número de discos: "));

    if (disks <= 0) {
        IO.println("Debe haber al menos un disco.");
        return;
    }

    hanoi(disks, 'A', 'C', 'B');
}
```

### Explicación

Para mover `n` discos:

1. Se mueven recursivamente `n - 1` discos desde el origen hasta la varilla auxiliar.
2. Se mueve el disco más grande desde el origen hasta el destino.
3. Se mueven recursivamente los `n - 1` discos desde la varilla auxiliar hasta el destino.

### Número de movimientos

La relación es:

$$M(n) = 2M(n-1) + 1$$

Con el caso base:

$$M(1) = 1$$

La fórmula general es:

$$M(n) = 2^n - 1$$

| Discos | Movimientos |
|---:|---:|
| 1 | 1 |
| 2 | 3 |
| 3 | 7 |
| 4 | 15 |
| 5 | 31 |

## Reto 2. Ordenación recursiva: Merge Sort

```java
void mergeSort(int[] numbers, int start, int end) {
    if (start >= end) {
        return;
    }

    int middle = start + (end - start) / 2;

    mergeSort(numbers, start, middle);
    mergeSort(numbers, middle + 1, end);

    merge(numbers, start, middle, end);
}

void merge(int[] numbers, int start, int middle, int end) {
    int leftSize = middle - start + 1;
    int rightSize = end - middle;

    int[] left = new int[leftSize];
    int[] right = new int[rightSize];

    for (int i = 0; i < leftSize; i++) {
        left[i] = numbers[start + i];
    }

    for (int i = 0; i < rightSize; i++) {
        right[i] = numbers[middle + 1 + i];
    }

    int leftIndex = 0;
    int rightIndex = 0;
    int resultIndex = start;

    while (leftIndex < leftSize && rightIndex < rightSize) {
        if (left[leftIndex] <= right[rightIndex]) {
            numbers[resultIndex] = left[leftIndex];
            leftIndex++;
        } else {
            numbers[resultIndex] = right[rightIndex];
            rightIndex++;
        }

        resultIndex++;
    }

    while (leftIndex < leftSize) {
        numbers[resultIndex] = left[leftIndex];
        leftIndex++;
        resultIndex++;
    }

    while (rightIndex < rightSize) {
        numbers[resultIndex] = right[rightIndex];
        rightIndex++;
        resultIndex++;
    }
}

void main() {
    int[] numbers = {8, 3, 12, 5, 9, 1, 7, 4};

    mergeSort(numbers, 0, numbers.length - 1);

    IO.println("Array ordenado:");

    for (int number : numbers) {
        IO.print(number + " ");
    }

    IO.println();
}
```

Resultado:

```text
1 3 4 5 7 8 9 12
```

### ¿Por qué utiliza divide y vencerás?

Porque el algoritmo:

1. Divide el array en dos partes.
2. Resuelve recursivamente cada parte.
3. Combina las dos partes ordenadas.

El caso base se alcanza cuando el segmento tiene cero o un elemento, porque ya está ordenado.

## Reto 3. Laberinto recursivo

Una posible solución consiste en buscar la salida mediante exploración recursiva en las cuatro direcciones.

Se utiliza una matriz auxiliar para marcar las posiciones visitadas.

```java
boolean findPath(
        char[][] maze,
        boolean[][] visited,
        int row,
        int column
) {
    if (row < 0 || row >= maze.length
            || column < 0 || column >= maze[0].length) {
        return false;
    }

    if (maze[row][column] == '#'
            || visited[row][column]) {
        return false;
    }

    if (maze[row][column] == 'E') {
        return true;
    }

    visited[row][column] = true;

    if (findPath(maze, visited, row - 1, column)) {
        return true;
    }

    if (findPath(maze, visited, row + 1, column)) {
        return true;
    }

    if (findPath(maze, visited, row, column - 1)) {
        return true;
    }

    if (findPath(maze, visited, row, column + 1)) {
        return true;
    }

    return false;
}

void showMaze(char[][] maze) {
    for (char[] row : maze) {
        for (char cell : row) {
            IO.print(cell + " ");
        }

        IO.println();
    }
}

void main() {
    char[][] maze = {
            {'#', '#', '#', '#', '#', '#'},
            {'#', 'S', '.', '.', '#', '#'},
            {'#', '#', '.', '#', '.', '#'},
            {'#', '.', '.', '#', '.', '#'},
            {'#', '.', '#', '.', 'E', '#'},
            {'#', '#', '#', '#', '#', '#'}
    };

    int startRow = -1;
    int startColumn = -1;

    for (int row = 0; row < maze.length; row++) {
        for (int column = 0; column < maze[row].length; column++) {
            if (maze[row][column] == 'S') {
                startRow = row;
                startColumn = column;
            }
        }
    }

    boolean[][] visited = new boolean[maze.length][maze[0].length];

    boolean found = findPath(
            maze,
            visited,
            startRow,
            startColumn
    );

    if (found) {
        IO.println("Se ha encontrado una salida.");
    } else {
        IO.println("No existe un camino hasta la salida.");
    }

    showMaze(maze);
}
```

### Observación importante

Esta versión encuentra si existe un camino, pero no conserva ni muestra el recorrido exacto.

Para mostrarlo, se puede marcar cada posición que forma parte de la solución al regresar de las llamadas recursivas.

Una modificación posible es:

```java
boolean findPath(
        char[][] maze,
        boolean[][] visited,
        int row,
        int column
) {
    if (row < 0 || row >= maze.length
            || column < 0 || column >= maze[0].length) {
        return false;
    }

    if (maze[row][column] == '#'
            || visited[row][column]) {
        return false;
    }

    if (maze[row][column] == 'E') {
        return true;
    }

    visited[row][column] = true;

    boolean found =
            findPath(maze, visited, row - 1, column)
            || findPath(maze, visited, row + 1, column)
            || findPath(maze, visited, row, column - 1)
            || findPath(maze, visited, row, column + 1);

    if (found) {
        if (maze[row][column] != 'S') {
            maze[row][column] = '*';
        }

        return true;
    }

    return false;
}
```

Las posiciones marcadas con `*` representan el recorrido encontrado.

---

# Preguntas de repaso

## 1. ¿Qué información almacena un marco de activación?

Almacena la información necesaria para gestionar una llamada a una función:

- Parámetros.
- Variables locales.
- Información necesaria para continuar la ejecución cuando la función termine.

Cada llamada tiene su propio marco de activación.

## 2. ¿Por qué una función puede tener varias llamadas pendientes de finalizar?

Porque una función puede invocar a otra, que a su vez puede invocar a una tercera.

Las funciones anteriores deben esperar a que termine la función invocada para continuar su ejecución.

## 3. ¿Qué es un desbordamiento de pila?

Es un error que se produce cuando la pila de llamadas supera la capacidad disponible.

Puede ocurrir, por ejemplo, debido a una recursividad sin caso base o con demasiados niveles de llamadas.

En Java se manifiesta mediante `StackOverflowError`.

## 4. ¿Qué diferencia existe entre un argumento y un parámetro?

Un parámetro es una variable declarada en la definición de una función.

Un argumento es el valor que se proporciona al invocar esa función.

Ejemplo:

```java
int sum(int first, int second) {
    return first + second;
}

void main() {
    int result = sum(5, 3);
}
```

- `first` y `second` son parámetros.
- `5` y `3` son argumentos.

## 5. ¿Qué mecanismo de paso de parámetros utiliza Java?

Java utiliza siempre paso por valor.

La función recibe una copia del valor del argumento.

## 6. ¿Por qué podemos modificar los elementos de un array desde una función?

Porque cuando se pasa un array se copia el valor de su referencia.

El parámetro y la variable original permiten acceder al mismo array, por lo que las modificaciones de sus elementos son visibles desde ambos.

## 7. ¿Por qué no podemos sustituir desde una función el array original asignando otro array al parámetro?

Porque el parámetro contiene una copia de la referencia.

Al asignarle otro array, solamente cambia la referencia local. La variable original sigue apuntando al array anterior.

## 8. ¿Qué diferencia existe entre el paso por valor y el paso por referencia?

En el paso por valor, la función recibe una copia del valor del argumento.

En el paso por referencia, la función recibe acceso a la variable original y puede modificarla directamente.

Java utiliza paso por valor, incluso cuando se pasan arrays u otros objetos.

## 9. ¿Qué dos elementos debe tener una función recursiva correctamente diseñada?

- Un caso base que detenga las llamadas recursivas.
- Un caso recursivo que reduzca el problema y se aproxime al caso base.

## 10. ¿Por qué las llamadas recursivas consumen espacio en la pila?

Porque cada llamada necesita un nuevo marco de activación para almacenar sus parámetros, variables locales e información de retorno.

## 11. ¿Qué diferencia existe entre recursividad e iteración?

La recursividad resuelve un problema mediante llamadas de una función a sí misma.

La iteración repite instrucciones mediante estructuras como `for` o `while`.

La recursividad utiliza la pila de llamadas y la iteración normalmente no necesita crear un nuevo marco de activación en cada repetición.

## 12. ¿Qué condiciones deben cumplir dos funciones para constituir una sobrecarga?

Deben tener el mismo nombre y listas de parámetros diferentes.

Las diferencias pueden estar en:

- El número de parámetros.
- El tipo de los parámetros.
- El orden de los tipos de los parámetros.

## 13. ¿Por qué no podemos sobrecargar funciones cambiando únicamente su tipo de retorno?

Porque el tipo de retorno no forma parte de la firma que utiliza Java para distinguir las sobrecargas.

Dos funciones con el mismo nombre y los mismos parámetros no constituyen una sobrecarga válida aunque devuelvan tipos diferentes.

## 14. ¿Qué significa que un programa tenga bajo acoplamiento?

Significa que sus funciones o módulos tienen pocas dependencias entre sí.

Esto facilita modificar, probar y reutilizar cada parte de forma independiente.

## 15. ¿Qué significa que una función tenga alta cohesión?

Significa que realiza una tarea concreta y que las operaciones que contiene están relacionadas entre sí.

## 16. ¿Qué relación existe entre la programación procedural y la estrategia divide y vencerás?

La programación procedural permite dividir un programa en funciones que resuelven tareas más pequeñas.

La estrategia divide y vencerás aplica esta idea a un problema, dividiéndolo en subproblemas más sencillos y combinando sus resultados.

## 17. ¿Qué ventajas tiene agrupar funciones relacionadas en módulos?

- Organización del código.
- Mayor facilidad de mantenimiento.
- Reutilización.
- Separación de responsabilidades.
- Menor complejidad.
- Posibilidad de trabajar en distintas partes del programa de forma independiente.

## 18. ¿Qué diferencia existe entre un módulo conceptual y un paquete Java?

Un módulo conceptual es una agrupación lógica de funciones relacionadas.

Un paquete Java es un mecanismo del lenguaje para organizar tipos y evitar conflictos de nombres.

Un módulo conceptual puede implementarse mediante una clase, varias clases o un paquete.

## 19. ¿Por qué es conveniente que una función reciba sus datos mediante parámetros?

Porque así no depende de variables externas concretas.

Puede utilizarse con diferentes datos y resulta más fácil de probar y reutilizar.

## 20. ¿Qué responsabilidades debería tener el programa principal en una aplicación modular?

El programa principal debería coordinar el funcionamiento general:

- Solicitar información al usuario.
- Mostrar los menús.
- Invocar las funciones correspondientes.
- Recoger los resultados.
- Controlar el flujo general del programa.

La lógica específica de cada operación debería estar en funciones o módulos especializados.

---

# Fin de las soluciones