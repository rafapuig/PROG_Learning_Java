# Tema 14. Funciones y modularización en Java

## 1. Introducción a las funciones

Hasta ahora hemos escrito programas que contienen todas las instrucciones necesarias para resolver un problema dentro del método `main`.

A medida que los programas crecen, esta forma de trabajar presenta algunos inconvenientes:

- El código puede llegar a ser muy extenso.
- Algunas operaciones se repiten en diferentes partes del programa.
- Resulta más difícil localizar errores.
- Es complicado entender qué hace cada parte del programa.
- Los cambios pueden obligarnos a modificar muchas instrucciones.

Para solucionar estos problemas podemos dividir un programa en partes más pequeñas e independientes.

Una de las herramientas fundamentales para conseguirlo son las **funciones**.

Una función es un bloque de código que realiza una tarea concreta y al que podemos dar un nombre para ejecutarlo cuando lo necesitemos.

Por ejemplo, podemos crear una función que calcule el área de un rectángulo:

```java
double calculateArea(double width, double height) {
    return width * height;
}
```

Podemos utilizarla desde el programa principal:

```java
void main() {
    double area = calculateArea(5, 3);

    IO.println("El área es: " + area);
}
```

La función recibe dos valores, realiza un cálculo y devuelve el resultado.

Las funciones permiten:

- Reutilizar código.
- Dividir problemas complejos en tareas más sencillas.
- Facilitar la lectura y comprensión de los programas.
- Localizar y corregir errores con mayor facilidad.
- Organizar el código de forma estructurada.

En Java, las funciones definidas dentro de una clase se denominan técnicamente **métodos**. En este tema utilizaremos habitualmente el término función para referirnos a ellas.

---

## 2. La pila de llamadas

Cuando un programa ejecuta una función, necesita recordar determinada información para poder continuar correctamente cuando termine su ejecución.

Para ello, utiliza una estructura de datos denominada **pila de llamadas** (*call stack*).

Una pila es una estructura de datos que funciona siguiendo el principio LIFO (*Last In, First Out*): el último elemento que entra es el primero que sale.

Podemos imaginarla como una pila de platos:

- Cada vez que colocamos un plato, lo ponemos encima de los anteriores.
- Cuando retiramos un plato, retiramos primero el que está arriba.

La pila de llamadas funciona de una manera similar.

### 2.1. Marcos de activación

Cada vez que se invoca una función, se reserva un espacio en la pila para almacenar la información necesaria durante su ejecución.

Este espacio se denomina **marco de activación** o *stack frame*.

Entre la información asociada a una llamada podemos encontrar:

- Los parámetros de la función.
- Las variables locales.
- La información necesaria para regresar al punto desde el que se realizó la llamada.

Cada invocación de una función dispone de su propio marco de activación.

Veamos un ejemplo:

```java
void showMessage() {
    IO.println("Inicio de showMessage");

    showNumber();

    IO.println("Fin de showMessage");
}

void showNumber() {
    IO.println("Número: 10");
}

void main() {
    IO.println("Inicio del programa");

    showMessage();

    IO.println("Fin del programa");
}
```

La ejecución sigue este orden:

1. Comienza `main()`.
2. `main()` invoca `showMessage()`.
3. `showMessage()` invoca `showNumber()`.
4. `showNumber()` termina.
5. Se reanuda `showMessage()` justo después de la llamada a `showNumber()`.
6. `showMessage()` termina.
7. Se reanuda `main()` justo después de la llamada a `showMessage()`.
8. Termina el programa.

Podemos representar la evolución de la pila de llamadas de la siguiente manera:

<figure>
</figure>

| Momento | Contenido de la pila |
| --- | --- |
| Comienza `main()` | `main` |
| `main()` llama a `showMessage()` | `main`, `showMessage` |
| `showMessage()` llama a `showNumber()` | `main`, `showMessage`, `showNumber` |
| Termina `showNumber()` | `main`, `showMessage` |
| Termina `showMessage()` | `main` |
| Termina `main()` | Vacía |

La función que se está ejecutando en cada momento es la que se encuentra en la parte superior de la pila.

Cuando una función termina, su marco de activación se retira de la pila y la ejecución continúa en la función que realizó la llamada.

### 2.2. Variables locales y llamadas independientes

Cada llamada a una función tiene sus propias variables locales.

Por ejemplo:

```java
void showNumber() {
    int number = 10;

    IO.println(number);
}

void main() {
    showNumber();
    showNumber();
}
```

Aunque se invoca dos veces `showNumber()`, cada llamada tiene su propio marco de activación y su propia variable local `number`.

La variable de una llamada no es la misma que la variable de otra llamada.

Esto es especialmente importante cuando una función se llama a sí misma mediante recursividad.

---

## 3. Desbordamiento de la pila de llamadas

La pila de llamadas tiene un tamaño limitado.

Cada invocación de una función necesita espacio para almacenar su correspondiente marco de activación. Si se producen demasiadas llamadas pendientes de finalizar, la pila puede quedarse sin espacio.

Esta situación se denomina **desbordamiento de pila** (*stack overflow*).

En Java se produce una excepción de tipo `StackOverflowError`.

Una causa habitual es una función recursiva que no termina nunca.

Por ejemplo:

```java
void repeat() {
    IO.println("Repitiendo...");

    repeat();
}

void main() {
    repeat();
}
```

La función `repeat()` se invoca a sí misma indefinidamente.

Cada nueva llamada necesita un nuevo marco de activación, pero las llamadas anteriores todavía no han terminado.

Por tanto, la pila va creciendo hasta que se queda sin espacio.

El programa termina produciendo un error similar a:

```text
Exception in thread "main" java.lang.StackOverflowError
```

El desbordamiento de pila no se produce exclusivamente por la recursividad. También puede aparecer cuando unas funciones llaman a otras formando una cadena demasiado profunda.

Para evitarlo debemos controlar la profundidad de las llamadas y asegurarnos de que las funciones recursivas tienen una condición que permita finalizar.

---

## 4. Parámetros de entrada de una función

Las funciones pueden necesitar información para realizar su tarea.

Esta información se proporciona mediante los **parámetros**.

Los parámetros se declaran entre los paréntesis de la definición de una función.

Por ejemplo:

```java
double calculateArea(double width, double height) {
    return width * height;
}
```

En este ejemplo:

- `width` es un parámetro de tipo `double`.
- `height` es otro parámetro de tipo `double`.

Los parámetros se comportan como variables locales de la función y reciben sus valores cuando esta es invocada.

### 4.1. Argumentos y parámetros

Aunque habitualmente se utilizan ambos términos de manera indistinta, existe una diferencia:

- **Parámetro:** variable declarada en la definición de una función.
- **Argumento:** valor o expresión que se proporciona al invocar la función.

Por ejemplo:

```java
double calculateArea(double width, double height) {
    return width * height;
}

void main() {
    double area = calculateArea(5, 3);
}
```

En la definición:

```java
double calculateArea(double width, double height)
```

`width` y `height` son los parámetros.

En la llamada:

```java
calculateArea(5, 3)
```

`5` y `3` son los argumentos.

Los argumentos deben ser compatibles con los tipos de los parámetros correspondientes.

### 4.2. Número y orden de los parámetros

Al invocar una función debemos proporcionar los argumentos necesarios y respetar su orden.

Por ejemplo:

```java
double calculateRectangleArea(double width, double height) {
    return width * height;
}
```

Podemos invocarla así:

```java
double area = calculateRectangleArea(5, 3);
```

El primer argumento se asigna al primer parámetro y el segundo al segundo.

Por tanto:

- `width` recibe el valor `5`.
- `height` recibe el valor `3`.

Si intercambiamos los argumentos:

```java
double area = calculateRectangleArea(3, 5);
```

El resultado seguirá siendo el mismo porque estamos multiplicando ambos valores.

Sin embargo, en otras funciones el orden puede cambiar completamente el resultado.

Por ejemplo:

```java
double divide(double dividend, double divisor) {
    return dividend / divisor;
}
```

Las llamadas:

```java
divide(10, 2);
divide(2, 10);
```

producen resultados diferentes.

---

## 5. Mecanismos de paso de parámetros

Cuando invocamos una función, los argumentos se transmiten a sus parámetros.

Existen dos mecanismos que conviene distinguir:

- Paso por valor.
- Paso por referencia.

Es importante conocer la diferencia porque determina si una función puede modificar directamente una variable de quien la ha invocado.

### 5.1. Paso por valor

En el paso por valor (*pass by value*), la función recibe una copia del valor del argumento.

La función trabaja con esa copia, por lo que modificar el parámetro no modifica la variable original.

Por ejemplo:

```java
void changeNumber(int number) {
    number = 100;
}

void main() {
    int value = 10;

    changeNumber(value);

    IO.println(value);
}
```

El resultado es:

```text
10
```

¿Por qué?

1. La variable `value` contiene el valor `10`.
2. Se invoca `changeNumber(value)`.
3. El parámetro `number` recibe una copia del valor `10`.
4. La función modifica su propia variable `number`, asignándole `100`.
5. La función termina y su variable local desaparece.
6. La variable original `value` sigue conteniendo `10`.

Podemos representarlo así:

Antes de la llamada:

| Variable | Valor |
| --- | ---: |
| `value` | 10 |

Durante la ejecución de la función:

| Variable | Valor |
| --- | ---: |
| `value` | 10 |
| `number` | 100 |

Después de la llamada:

| Variable | Valor |
| --- | ---: |
| `value` | 10 |

El cambio realizado sobre el parámetro no afecta a la variable original.

**Java utiliza siempre el paso por valor.**

Sin embargo, hay una particularidad importante cuando los argumentos son arrays u otros objetos.

### 5.2. Paso por valor con arrays y objetos

Cuando pasamos un array a una función, Java también utiliza el paso por valor.

La diferencia es que el valor que se copia no es el contenido completo del array, sino una referencia que permite acceder a él.

Por ejemplo:

```java
void changeFirstElement(int[] numbers) {
    numbers[0] = 100;
}

void main() {
    int[] values = {10, 20, 30};

    changeFirstElement(values);

    IO.println(values[0]);
}
```

El resultado es:

```text
100
```

Aunque Java utiliza el paso por valor, el parámetro `numbers` recibe una copia de la referencia al mismo array.

Por tanto, tanto `values` como `numbers` permiten acceder al mismo array.

Cuando la función modifica uno de sus elementos, el cambio es visible desde el programa principal.

Podemos representar la situación de la siguiente manera:

```text
values ───────┐
              |
              v
         +---------+
         |   100   |
         |    20   |
         |    30   |
         +---------+
              ^
              |
numbers ──────┘
```

Ambas variables permiten acceder al mismo array.

### 5.3. Modificar el contenido no es lo mismo que sustituir el array

Hay que distinguir entre modificar los elementos del array y asignar otro array al parámetro.

Veamos este ejemplo:

```java
void changeArray(int[] numbers) {
    numbers = new int[]{100, 200, 300};
}

void main() {
    int[] values = {10, 20, 30};

    changeArray(values);

    IO.println(values[0]);
}
```

El resultado es:

```text
10
```

¿Por qué?

1. `values` contiene una referencia al array original.
2. `numbers` recibe una copia de esa referencia.
3. Dentro de la función, `numbers` recibe una referencia a un array nuevo.
4. La variable `values` sigue apuntando al array original.
5. Al terminar la función, la nueva referencia local desaparece.

Por tanto, asignar una nueva referencia al parámetro no modifica la variable original.

### 5.4. ¿Qué es el paso por referencia?

En el paso por referencia (*pass by reference*), la función recibe acceso a la variable original, no una copia de su valor.

Esto permite que la función pueda modificar directamente la variable que se ha utilizado como argumento.

Por ejemplo, en un lenguaje que admita paso por referencia, podríamos tener una función que modificase directamente una variable numérica:

```text
changeNumber(value)
```

Si la función asignase `100` al parámetro, la variable `value` también pasaría a contener `100`.

Java **no permite el paso por referencia de variables**.

Aunque al pasar arrays u objetos podemos modificar su contenido desde una función, esto no significa que Java utilice paso por referencia.

La referencia también se copia por valor.

| Característica | Paso por valor | Paso por referencia |
| --- | --- | --- |
| Se transmite | Una copia del valor | Acceso a la variable original |
| Modificar el parámetro | No modifica la variable original | Puede modificar la variable original |
| Java | Sí | No |

En Java siempre se utiliza el paso por valor, tanto con tipos primitivos como con arrays y objetos.

---

## 6. Funciones recursivas

Una función recursiva es aquella que se invoca a sí misma para resolver un problema.

La recursividad permite expresar determinadas soluciones de una forma sencilla, especialmente cuando un problema puede dividirse en otros problemas más pequeños del mismo tipo.

Para que una función recursiva funcione correctamente debe tener dos elementos fundamentales:

1. **Caso base:** condición que permite finalizar la recursividad.
2. **Caso recursivo:** parte en la que la función vuelve a invocarse, normalmente con un problema más pequeño.

### 6.1. Ejemplo: cuenta atrás

Podemos crear una función que muestre una cuenta atrás desde un número hasta cero:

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

Resultado:

```text
5
4
3
2
1
0
```

Analicemos su funcionamiento.

La primera llamada es:

```java
countdown(5);
```

La función muestra el número `5` y se invoca con `4`.

Después:

- `countdown(4)` muestra `4` y se invoca con `3`.
- `countdown(3)` muestra `3` y se invoca con `2`.
- `countdown(2)` muestra `2` y se invoca con `1`.
- `countdown(1)` muestra `1` y se invoca con `0`.
- `countdown(0)` muestra `0` y se invoca con `-1`.
- `countdown(-1)` cumple la condición de finalización y termina.

La condición:

```java
if (number < 0) {
    return;
}
```

es el caso base.

La llamada:

```java
countdown(number - 1);
```

es el caso recursivo.

### 6.2. Ejemplo: factorial

El factorial de un número entero positivo se calcula multiplicando todos los enteros positivos desde ese número hasta uno.

Se representa mediante el símbolo `!`.

Por ejemplo:

$$5! = 5 \cdot 4 \cdot 3 \cdot 2 \cdot 1 = 120$$

El factorial también puede definirse de forma recursiva:

$$n! = n \cdot (n-1)!$$

El caso base es:

$$0! = 1$$

Podemos implementar esta definición en Java:

```java
long factorial(int number) {
    if (number == 0) {
        return 1;
    }

    return number * factorial(number - 1);
}

void main() {
    int number = 5;

    long result = factorial(number);

    IO.println("El factorial de " + number + " es " + result);
}
```

Resultado:

```text
El factorial de 5 es 120
```

La ejecución de `factorial(5)` genera las siguientes llamadas:

```text
factorial(5)
    5 * factorial(4)
            4 * factorial(3)
                    3 * factorial(2)
                            2 * factorial(1)
                                    1 * factorial(0)
                                            1
```

Cuando se alcanza el caso base, las llamadas pendientes empiezan a terminar y se realizan las multiplicaciones:

```text
factorial(0) = 1
factorial(1) = 1 * 1 = 1
factorial(2) = 2 * 1 = 2
factorial(3) = 3 * 2 = 6
factorial(4) = 4 * 6 = 24
factorial(5) = 5 * 24 = 120
```

Observa que las llamadas no terminan inmediatamente después de realizar la llamada recursiva. Cada una debe esperar a que termine la siguiente para poder calcular su resultado.

Por eso se van acumulando marcos de activación en la pila de llamadas.

### 6.3. Recursividad frente a iteración

Muchos problemas que pueden resolverse mediante recursividad también pueden resolverse utilizando bucles.

Por ejemplo, el factorial puede calcularse mediante un bucle:

```java
long factorial(int number) {
    long result = 1;

    for (int i = 1; i <= number; i++) {
        result *= i;
    }

    return result;
}
```

Ambas soluciones calculan el mismo resultado, pero su funcionamiento es diferente:

| Recursividad | Iteración |
| --- | --- |
| Una función se invoca a sí misma | Se utiliza un bucle |
| Cada llamada necesita un marco de activación | No se acumula un marco por cada repetición |
| Puede provocar desbordamiento de pila | No suele presentar ese problema |
| Puede expresar ciertos problemas de forma más sencilla | Suele ser más eficiente en problemas repetitivos sencillos |

No siempre es necesario utilizar recursividad. Debemos elegir el mecanismo que permita resolver el problema de forma más clara y eficiente.

---

## 7. Sobrecarga de funciones

La sobrecarga (*overloading*) permite definir varias funciones con el mismo nombre siempre que tengan diferentes listas de parámetros.

Las funciones sobrecargadas pueden diferenciarse por:

- El número de parámetros.
- Los tipos de los parámetros.
- El orden de los tipos de los parámetros.

Por ejemplo:

```java
int sum(int a, int b) {
    return a + b;
}

int sum(int a, int b, int c) {
    return a + b + c;
}

double sum(double a, double b) {
    return a + b;
}
```

Podemos utilizar las tres funciones con el mismo nombre:

```java
void main() {
    IO.println(sum(5, 3));
    IO.println(sum(5, 3, 2));
    IO.println(sum(2.5, 3.5));
}
```

Resultado:

```text
8
10
6.0
```

Cuando encuentra una llamada, Java determina qué versión debe ejecutar teniendo en cuenta los argumentos proporcionados.

### 7.1. La sobrecarga no depende del valor devuelto

No podemos definir dos funciones que solamente se diferencien por su tipo de retorno.

Por ejemplo, esto no es válido:

```java
int calculate(int number) {
    return number * 2;
}

double calculate(int number) {
    return number * 2.0;
}
```

Ambas funciones tienen exactamente el mismo nombre y los mismos parámetros.

El tipo de retorno no permite distinguirlas.

### 7.2. Ejemplo práctico

Podemos crear varias funciones `calculateArea` para calcular áreas de diferentes figuras:

```java
double calculateArea(double width, double height) {
    return width * height;
}

double calculateArea(double radius) {
    return Math.PI * radius * radius;
}
```

La primera calcula el área de un rectángulo y la segunda el área de un círculo.

Podemos utilizarlas así:

```java
void main() {
    double rectangleArea = calculateArea(5, 3);
    double circleArea = calculateArea(2.5);

    IO.println("Área del rectángulo: " + rectangleArea);
    IO.println("Área del círculo: " + circleArea);
}
```

La sobrecarga permite utilizar un mismo nombre para operaciones relacionadas, evitando tener que crear nombres diferentes para cada variante.

---

## 8. Acoplamiento y cohesión

Cuando dividimos un programa en diferentes funciones, no basta con conseguir que el código esté separado en bloques.

También debemos procurar que esos bloques estén bien diseñados.

Dos conceptos fundamentales para evaluar el diseño de un programa son el **acoplamiento** y la **cohesión**.

### 8.1. Acoplamiento

El acoplamiento (*coupling*) mide el grado de dependencia que existe entre diferentes partes de un programa.

Una función está acoplada a otra cuando necesita conocer detalles de su funcionamiento o depende de ella para realizar su tarea.

En general, interesa que el acoplamiento sea bajo.

Un acoplamiento bajo significa que las funciones pueden modificarse con pocas consecuencias sobre el resto del programa.

Por ejemplo, imaginemos una función que calcula el área de un rectángulo:

```java
double calculateArea(double width, double height) {
    return width * height;
}
```

Esta función tiene pocas dependencias:

- Recibe los datos que necesita.
- Realiza el cálculo.
- Devuelve el resultado.

No necesita conocer dónde se han obtenido los datos ni qué se hará posteriormente con el resultado.

Por tanto, puede utilizarse desde diferentes partes del programa.

En cambio, una función que depende de numerosas variables globales, de otras funciones concretas o de detalles internos de otras partes del programa presenta un acoplamiento mayor.

### 8.2. Cohesión

La cohesión (*cohesion*) mide el grado en que las tareas que realiza una función están relacionadas entre sí.

Interesa que la cohesión sea alta.

Una función con alta cohesión realiza una tarea concreta y bien definida.

Por ejemplo:

```java
double calculateAverage(double grade1, double grade2, double grade3) {
    return (grade1 + grade2 + grade3) / 3;
}
```

Esta función tiene una responsabilidad clara: calcular una media.

En cambio, imaginemos una función que:

1. Lee datos por teclado.
2. Calcula una media.
3. Busca el valor máximo.
4. Ordena un array.
5. Muestra los resultados.

Esta función realiza tareas muy diferentes y presenta una cohesión baja.

Sería mejor dividirla en varias funciones, cada una especializada en una tarea.

### 8.3. Relación entre acoplamiento y cohesión

Un buen diseño de software busca:

- **Bajo acoplamiento:** reducir las dependencias entre las diferentes partes del programa.
- **Alta cohesión:** conseguir que cada función tenga una responsabilidad clara y relacionada.

| Concepto | Qué mide | Qué interesa |
| --- | --- | --- |
| Acoplamiento | Dependencias entre partes del programa | Bajo |
| Cohesión | Relación entre las tareas de una parte del programa | Alta |

Estos dos principios ayudan a crear programas más fáciles de comprender, mantener, modificar y probar.

---

## 9. Programación procedural: divide y vencerás

La programación procedural consiste en organizar un programa mediante procedimientos y funciones que realizan diferentes tareas.

En lugar de escribir todas las instrucciones de forma consecutiva dentro de `main`, dividimos el problema en tareas más pequeñas.

Esta forma de trabajar está relacionada con la estrategia **divide y vencerás** (*divide and conquer*).

La idea consiste en:

1. Dividir un problema complejo en problemas más pequeños.
2. Resolver cada uno de esos problemas.
3. Combinar sus resultados para obtener la solución completa.

### 9.1. Ejemplo: calcular estadísticas de un array

Imaginemos que queremos desarrollar un programa que calcule diferentes estadísticas de un conjunto de números:

- El valor mínimo.
- El valor máximo.
- La suma.
- La media.

Podríamos escribir todas las instrucciones dentro de `main`, pero resultaría más sencillo dividir el problema en diferentes funciones.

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

void main() {
    int[] numbers = {8, 3, 12, 5, 9, 2};

    int sum = calculateSum(numbers);
    int minimum = findMinimum(numbers);
    int maximum = findMaximum(numbers);
    double average = calculateAverage(numbers);

    IO.println("Suma: " + sum);
    IO.println("Mínimo: " + minimum);
    IO.println("Máximo: " + maximum);
    IO.println("Media: " + average);
}
```

Cada función realiza una tarea concreta.

La función principal se encarga de coordinar las diferentes operaciones y mostrar los resultados.

Podemos representar la estructura del programa de la siguiente manera:

```text
                  main()
                     |
        +------------+------------+
        |            |            |
   calculateSum  findMinimum  findMaximum
        |
   calculateAverage
        |
   calculateSum
```

La función `calculateAverage` reutiliza `calculateSum` para obtener la suma de los elementos.

Esto evita duplicar código.

### 9.2. Ventajas de dividir un problema

La estrategia de dividir un problema en tareas más pequeñas presenta varias ventajas:

- Cada función es más sencilla de desarrollar.
- Podemos probar cada función de manera independiente.
- Si aparece un error, resulta más fácil localizarlo.
- Podemos reutilizar funciones en diferentes partes del programa.
- El programa principal resulta más sencillo de entender.
- Los cambios en una tarea concreta afectan menos al resto del programa.

Es importante que cada función tenga una responsabilidad clara y que la comunicación entre ellas se realice mediante parámetros y valores de retorno siempre que sea posible.

---

## 10. Programación modular

La programación procedural permite organizar un programa mediante funciones.

Sin embargo, cuando un proyecto crece, podemos necesitar un nivel adicional de organización.

La **programación modular** consiste en dividir un programa en módulos, agrupando en ellos funciones relacionadas entre sí.

Un módulo representa una parte del programa que se encarga de una responsabilidad concreta.

Por ejemplo, en una aplicación de gestión de una tienda podríamos tener:

- Un módulo de productos.
- Un módulo de clientes.
- Un módulo de pedidos.
- Un módulo de facturación.

Cada módulo contendría las funciones necesarias para realizar las operaciones relacionadas con su responsabilidad.

### 10.1. Agrupar funciones relacionadas

Imaginemos que desarrollamos una aplicación para gestionar productos.

Podríamos tener las siguientes funciones:

```java
void showProduct(String name, double price) {
    IO.println("Producto: " + name);
    IO.println("Precio: " + price);
}

double calculateTotal(double price, int units) {
    return price * units;
}

double applyDiscount(double price, double discount) {
    return price * (1 - discount / 100);
}
```

Las tres funciones están relacionadas con la gestión de productos y precios.

Podemos agruparlas en un módulo denominado `ProductModule`.

De forma similar, podríamos tener un módulo `CustomerModule` para agrupar funciones relacionadas con los clientes.

La estructura conceptual sería:

```text
Aplicación
    |
    +-- ProductModule
    |       |
    |       +-- showProduct()
    |       +-- calculateTotal()
    |       +-- applyDiscount()
    |
    +-- CustomerModule
            |
            +-- registerCustomer()
            +-- searchCustomer()
            +-- showCustomer()
```

La idea fundamental es que cada módulo agrupe funciones que trabajan sobre una misma área del programa.

### 10.2. Modularización en Java

En Java, las funciones se definen dentro de clases.

Por tanto, una forma habitual de agrupar funciones relacionadas es crear clases que contengan métodos estáticos.

Por ejemplo, podemos crear un archivo llamado `ProductModule.java`:

```java
class ProductModule {

    static void showProduct(String name, double price) {
        IO.println("Producto: " + name);
        IO.println("Precio: " + price);
    }

    static double calculateTotal(double price, int units) {
        return price * units;
    }

    static double applyDiscount(double price, double discount) {
        return price * (1 - discount / 100);
    }
}
```

Los métodos se han declarado con la palabra clave `static`.

Esto permite utilizarlos directamente desde la clase, sin necesidad de crear previamente un objeto.

Desde otro archivo Java podemos invocarlos utilizando el nombre de la clase:

```java
void main() {
    ProductModule.showProduct("Teclado", 35.5);

    double total = ProductModule.calculateTotal(35.5, 3);

    double discountedPrice = ProductModule.applyDiscount(total, 10);

    IO.println("Importe total: " + total);
    IO.println("Importe con descuento: " + discountedPrice);
}
```

Observa que utilizamos:

```java
ProductModule.calculateTotal(35.5, 3);
```

El nombre de la clase permite identificar el módulo al que pertenece la función.

### 10.3. Organización en diferentes archivos

Un proyecto puede organizarse utilizando diferentes archivos Java.

Por ejemplo:

```text
StoreApplication/
    |
    +-- Main.java
    |
    +-- ProductModule.java
    |
    +-- CustomerModule.java
    |
    +-- OrderModule.java
```

Cada archivo contiene una clase con las funciones relacionadas con una parte concreta de la aplicación.

Esta organización permite:

- Separar responsabilidades.
- Localizar rápidamente las funciones.
- Reutilizar código.
- Trabajar sobre diferentes partes del proyecto.
- Facilitar el mantenimiento y la ampliación del programa.

### 10.4. Módulos y paquetes

En Java también podemos utilizar los **paquetes** (*packages*) para organizar las clases.

Un paquete permite agrupar clases relacionadas bajo un mismo nombre.

Por ejemplo:

```text
com.example.store
    |
    +-- Main.java
    |
    +-- products
    |       |
    |       +-- ProductModule.java
    |
    +-- customers
    |       |
    |       +-- CustomerModule.java
    |
    +-- orders
            |
            +-- OrderModule.java
```

De esta forma podemos organizar proyectos grandes en diferentes paquetes y archivos.

No debemos confundir los módulos conceptuales de una aplicación con los módulos del sistema de módulos de Java (`module-info.java`).

En este tema utilizaremos el término módulo en su sentido general: una parte del programa que agrupa funciones relacionadas y tiene una responsabilidad determinada.

---

## 11. Resumen

| Concepto | Descripción |
| --- | --- |
| Función | Bloque de código que realiza una tarea concreta. |
| Pila de llamadas | Estructura que almacena la información de las llamadas a funciones pendientes de finalizar. |
| Marco de activación | Espacio asociado a una llamada de función. |
| Desbordamiento de pila | Error producido cuando la pila de llamadas se queda sin espacio. |
| Parámetro | Variable declarada en la definición de una función. |
| Argumento | Valor proporcionado al invocar una función. |
| Paso por valor | Se transmite una copia del valor del argumento. |
| Paso por referencia | Se transmite acceso a la variable original. |
| Recursividad | Técnica en la que una función se invoca a sí misma. |
| Caso base | Condición que permite finalizar una función recursiva. |
| Caso recursivo | Parte de una función que vuelve a invocarse a sí misma. |
| Sobrecarga | Definición de varias funciones con el mismo nombre y diferentes parámetros. |
| Acoplamiento | Grado de dependencia entre las diferentes partes de un programa. |
| Cohesión | Grado de relación entre las tareas realizadas por una función o módulo. |
| Programación procedural | Organización de un programa mediante funciones y procedimientos. |
| Divide y vencerás | Estrategia que consiste en dividir un problema complejo en problemas más pequeños. |
| Programación modular | Organización de un programa mediante módulos que agrupan funciones relacionadas. |

### Principios fundamentales

Un buen diseño procedural y modular busca:

1. Dividir los problemas complejos en tareas más pequeñas.
2. Crear funciones con una responsabilidad clara.
3. Evitar la duplicación de código.
4. Reducir las dependencias entre funciones.
5. Agrupar las funciones relacionadas en módulos.
6. Facilitar la comprensión, reutilización y mantenimiento del programa.

La combinación de funciones y modularización permite desarrollar programas cada vez más grandes sin perder el control sobre su estructura y funcionamiento.