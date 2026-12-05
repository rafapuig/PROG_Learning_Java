# Tema 6. Statements en Java

## 1. Introducción a los statements

Un programa Java está formado por una serie de elementos que indican al compilador qué debe hacer. Entre ellos encontramos las expresiones, las declaraciones y los *statements* o sentencias.

Un **statement** es una instrucción que indica una acción que debe realizar el programa. Las sentencias permiten, entre otras cosas:

- Declarar variables y constantes.
- Asignar valores.
- Ejecutar operaciones.
- Tomar decisiones.
- Repetir instrucciones.
- Alterar el flujo normal de ejecución.

Por ejemplo:

```java
int number = 10;

number++;

if (number > 10) {
    IO.println("El número es mayor que 10");
}
```

En este fragmento encontramos distintas sentencias:

- Una declaración de variable.
- Una sentencia de expresión que incrementa la variable.
- Una sentencia de selección `if`.

Las sentencias se ejecutan siguiendo el orden en el que aparecen, salvo que alguna estructura de control modifique ese orden.

### 1.1. Tipos de sentencias

Java dispone de diferentes tipos de sentencias. Podemos clasificarlas según su finalidad:

| Tipo | Finalidad | Ejemplos |
|---|---|---|
| Declaraciones | Declarar variables locales y constantes | `int number = 10;` |
| Sentencias de expresión | Ejecutar una expresión | `number++;` |
| Sentencias de bloque | Agrupar varias sentencias | `{ ... }` |
| Sentencias de selección | Elegir qué instrucciones ejecutar | `if`, `switch` |
| Sentencias de iteración | Repetir instrucciones | `while`, `do-while`, `for` |
| Sentencias de salto | Alterar el flujo de ejecución | `break`, `continue` |

También existen otras sentencias, como `return`, `throw`, `try` o `synchronized`, que estudiaremos cuando sean necesarias.

---

## 2. Declaraciones

Una declaración permite introducir una variable o constante en un ámbito determinado del programa.

En Java, las variables locales deben declararse antes de utilizarlas.

### 2.1. Declaración de variables

La forma general de declarar una variable es:

```java
tipo identificador;
```

Por ejemplo:

```java
int age;
double price;
boolean active;
```

También podemos declarar una variable e inicializarla en la misma sentencia:

```java
int age = 20;
double price = 15.75;
boolean active = true;
```

La inicialización consiste en proporcionar el primer valor de una variable.

Una variable local no puede utilizarse antes de haber recibido un valor.

```java
int number;

IO.println(number); // Error: la variable no está inicializada
```

En cambio:

```java
int number = 10;

IO.println(number); // Correcto
```

### 2.2. Declaración de varias variables

Podemos declarar varias variables del mismo tipo en una única sentencia:

```java
int first = 10, second = 20, third = 30;
```

También podemos declarar varias variables sin inicializarlas:

```java
int first, second, third;
```

Cada variable puede inicializarse posteriormente:

```java
first = 10;
second = 20;
third = 30;
```

Aunque es posible declarar varias variables en una misma sentencia, suele ser más legible declararlas por separado cuando tienen finalidades diferentes.

### 2.3. Declaración de constantes

Podemos declarar una variable cuyo valor no pueda modificarse utilizando el modificador `final`.

```java
final double PI = 3.141592653589793;
final int MAX_ATTEMPTS = 3;
```

Una variable `final` debe recibir un valor una única vez.

Podemos inicializarla en el momento de la declaración:

```java
final int LIMIT = 100;
```

O asignarle el valor posteriormente, siempre que se inicialice antes de utilizarla:

```java
final int LIMIT;

LIMIT = 100;
```

Una vez inicializada, no podemos modificarla:

```java
final int LIMIT = 100;

LIMIT = 200; // Error
```

### 2.4. Inferencia de tipos con `var`

Java permite utilizar `var` para que el compilador deduzca el tipo de una variable local a partir del valor con el que se inicializa.

```java
var age = 20;          // int
var price = 15.75;     // double
var active = true;     // boolean
var name = "Ana";      // String
```

El tipo se determina durante la compilación. No significa que la variable pueda cambiar de tipo posteriormente.

```java
var number = 10;

number = 20;     // Correcto
number = 15.5;   // Error: number sigue siendo int
```

No podemos utilizar `var` sin inicializar la variable:

```java
var number; // Error
```

Tampoco podemos utilizarlo para declarar variables sin un tipo inicial que permita deducirlo.

`var` no es un tipo de dato, sino una forma alternativa de declarar variables locales.

---

## 3. Sentencias de expresión (Expression Statements)

Una expresión es una construcción del lenguaje que puede producir un valor.

Por ejemplo:

```java
10 + 20
number * 2
Math.sqrt(25)
```

Sin embargo, no todas las expresiones pueden utilizarse directamente como sentencias.

En Java, las expresiones que pueden formar una sentencia de expresión son:

- Asignaciones.
- Incrementos y decrementos.
- Invocaciones de métodos.
- Creación de objetos.

Una sentencia de expresión termina con un punto y coma.

### 3.1. Asignaciones

Una asignación almacena un valor en una variable.

```java
int number = 10;

number = 20;
```

La primera instrucción es una declaración con inicialización. La segunda es una sentencia de expresión que realiza una asignación.

También podemos utilizar operadores de asignación compuesta:

```java
number += 5;
number -= 2;
number *= 3;
number /= 2;
number %= 4;
```

Estos operadores realizan una operación y almacenan el resultado en la misma variable.

Por ejemplo:

```java
int number = 10;

number += 5; // Equivale a number = number + 5
```

### 3.2. Incrementos y decrementos

Los operadores `++` y `--` permiten incrementar o decrementar una variable en una unidad.

```java
int number = 10;

number++;
number--;
```

Podemos utilizar estos operadores antes o después de la variable:

```java
++number; // Preincremento
number++; // Postincremento

--number; // Predecremento
number--; // Postdecremento
```

Cuando se utilizan como sentencias independientes, ambas formas producen el mismo efecto: modificar la variable en una unidad.

La diferencia entre prefijo y sufijo aparece cuando el operador forma parte de una expresión:

```java
int number = 10;

int first = ++number;
```

En este caso, primero se incrementa `number` y después se utiliza su nuevo valor. Por tanto, `first` y `number` valen 11.

En cambio:

```java
int number = 10;

int first = number++;
```

Primero se utiliza el valor original de `number` y después se incrementa. Por tanto, `first` vale 10 y `number` vale 11.

### 3.3. Invocaciones de métodos

Una invocación de método también puede utilizarse como sentencia.

```java
IO.println("Hola");
IO.print("Introduce un número: ");
IO.readln();
```

No importa que el método devuelva un valor. Si no necesitamos utilizarlo, podemos invocarlo como una sentencia independiente.

Por ejemplo:

```java
Math.sqrt(25);
```

La expresión devuelve un valor, pero en este caso no hacemos nada con él.

En cambio, podemos utilizar ese resultado en una asignación:

```java
double result = Math.sqrt(25);
```

### 3.4. Creación de objetos

La creación de un objeto también puede aparecer como una sentencia de expresión.

```java
new StringBuilder();
```

En este caso se crea un objeto, pero no almacenamos su referencia en ninguna variable.

Lo habitual será guardar la referencia para poder utilizar posteriormente el objeto:

```java
StringBuilder builder = new StringBuilder();
```

### 3.5. Expresiones que no pueden utilizarse como sentencias

No podemos escribir cualquier expresión seguida de un punto y coma.

Por ejemplo:

```java
number + 10;
number * 2;
Math.sqrt(25) + 10;
```

Estas instrucciones no son válidas como sentencias independientes.

Aunque las expresiones producen valores, Java solamente permite utilizar determinados tipos de expresiones como sentencias.

---

## 4. Sentencias de bloque (Block Statements)

Una sentencia de bloque permite agrupar varias sentencias utilizando llaves `{ }`.

```java
{
    int number = 10;
    number++;

    IO.println(number);
}
```

Un bloque puede contener declaraciones, sentencias de expresión, otras sentencias de bloque y estructuras de control.

Los bloques se utilizan principalmente para:

- Agrupar instrucciones que deben ejecutarse juntas.
- Delimitar el ámbito de las variables locales.
- Definir el cuerpo de estructuras de control.

### 4.1. Bloques en estructuras de control

Las estructuras de control permiten asociar varias instrucciones mediante un bloque.

```java
int number = 10;

if (number > 0) {
    IO.println("El número es positivo");
    IO.println("Su valor es " + number);
}
```

Las llaves delimitan las instrucciones que forman parte del `if`.

### 4.2. Ámbito de las variables

Una variable local solamente puede utilizarse dentro del bloque en el que se declara y en los ámbitos interiores que correspondan.

```java
{
    int number = 10;

    IO.println(number); // Correcto
}

IO.println(number); // Error: number está fuera de su ámbito
```

Cada bloque establece un ámbito para las variables locales declaradas en él.

Podemos tener bloques anidados:

```java
{
    int first = 10;

    {
        int second = 20;

        IO.println(first);  // Correcto
        IO.println(second); // Correcto
    }

    IO.println(first);  // Correcto
    IO.println(second); // Error
}
```

Un bloque interior puede acceder a las variables declaradas en los bloques exteriores, pero no al contrario.

### 4.3. Bloques y sentencias individuales

Algunas estructuras de control permiten ejecutar una única sentencia sin necesidad de utilizar llaves.

```java
if (number > 0)
    IO.println("Positivo");
```

Sin embargo, es recomendable utilizar siempre bloques, incluso cuando solamente haya una sentencia:

```java
if (number > 0) {
    IO.println("Positivo");
}
```

Esto mejora la legibilidad y evita errores cuando posteriormente se añaden nuevas instrucciones.

### 4.4. Sentencia vacía

Java permite utilizar el punto y coma como una sentencia vacía.

```java
;
```

Esta sentencia no realiza ninguna operación.

Puede aparecer accidentalmente cuando escribimos un punto y coma después de una estructura de control:

```java
if (number > 0); {
    IO.println("Positivo");
}
```

En este ejemplo, el `if` tiene como cuerpo una sentencia vacía. El bloque que aparece a continuación se ejecuta siempre, independientemente de la condición.

Por tanto, hay que prestar atención a la posición de los puntos y coma.

---

# 5. Estructuras de decisión

Las estructuras de decisión permiten ejecutar diferentes instrucciones dependiendo de si se cumplen determinadas condiciones.

Java dispone de dos estructuras principales de selección:

- `if` y `if-else`.
- `switch`.

## 5.1. La sentencia if

La sentencia `if` permite ejecutar una instrucción o bloque cuando una condición es verdadera.

Su sintaxis es:

```java
if (condition) {
    // Sentencias que se ejecutan si la condición es true
}
```

La condición debe ser una expresión de tipo `boolean`.

Ejemplo:

```java
int age = 20;

if (age >= 18) {
    IO.println("Eres mayor de edad");
}
```

Si la condición es verdadera, se ejecuta el bloque. Si es falsa, se continúa con la siguiente sentencia del programa.

### 5.1.1. if-else

Podemos utilizar `else` para indicar qué instrucciones deben ejecutarse cuando la condición sea falsa.

```java
if (condition) {
    // Se ejecuta si la condición es true
} else {
    // Se ejecuta si la condición es false
}
```

Ejemplo:

```java
int number = 7;

if (number % 2 == 0) {
    IO.println("El número es par");
} else {
    IO.println("El número es impar");
}
```

Solamente se ejecuta uno de los dos bloques.

### 5.1.2. if-else if-else

Podemos encadenar varias condiciones utilizando `else if`.

```java
if (condition1) {
    // Primera alternativa
} else if (condition2) {
    // Segunda alternativa
} else if (condition3) {
    // Tercera alternativa
} else {
    // Ninguna condición anterior se cumple
}
```

Las condiciones se evalúan en orden. Se ejecuta el primer bloque cuya condición sea verdadera.

Cuando se ejecuta uno de los bloques, se ignoran las alternativas restantes.

Ejemplo:

```java
int grade = 7;

if (grade < 5) {
    IO.println("Suspenso");
} else if (grade < 7) {
    IO.println("Aprobado");
} else if (grade < 9) {
    IO.println("Notable");
} else {
    IO.println("Sobresaliente");
}
```

En este ejemplo, las condiciones se evalúan de arriba abajo.

Es importante establecerlas en el orden adecuado para evitar que una condición impida alcanzar otra.

### 5.1.3. if anidados

Podemos incluir una sentencia `if` dentro de otra.

```java
if (number >= 0) {
    if (number == 0) {
        IO.println("El número es cero");
    } else {
        IO.println("El número es positivo");
    }
} else {
    IO.println("El número es negativo");
}
```

Los bloques anidados permiten comprobar condiciones adicionales cuando se cumple una condición anterior.

### 5.1.4. El problema del else ambiguo

Cuando anidamos sentencias `if`, debemos tener cuidado con la posición de `else`.

Por ejemplo:

```java
if (firstCondition)
    if (secondCondition)
        IO.println("A");
    else
        IO.println("B");
```

El `else` se asocia siempre con el `if` más cercano que todavía no tenga un `else`.

Por tanto, en el ejemplo anterior, el `else` corresponde a `secondCondition`.

Utilizar bloques evita confusiones:

```java
if (firstCondition) {
    if (secondCondition) {
        IO.println("A");
    } else {
        IO.println("B");
    }
}
```

### 5.1.5. Condiciones compuestas

Podemos utilizar operadores lógicos para combinar varias condiciones.

- `&&`: AND lógico. Ambas condiciones deben ser verdaderas.
- `||`: OR lógico. Al menos una condición debe ser verdadera.
- `!`: NOT lógico. Invierte el valor lógico.

Ejemplo:

```java
int age = 25;
boolean hasLicense = true;

if (age >= 18 && hasLicense) {
    IO.println("Puede conducir");
}
```

También podemos utilizar paréntesis para establecer explícitamente el orden de evaluación:

```java
if ((age >= 18 && hasLicense) || hasPermission) {
    IO.println("Acceso permitido");
}
```

### 5.1.6. Evaluación en cortocircuito

Los operadores `&&` y `||` utilizan evaluación en cortocircuito (*short-circuit evaluation*).

Con `&&`, si la primera condición es falsa, no es necesario evaluar la segunda, porque el resultado ya será falso.

Con `||`, si la primera condición es verdadera, no es necesario evaluar la segunda, porque el resultado ya será verdadero.

Ejemplo:

```java
int number = 0;

if (number != 0 && 100 / number > 5) {
    IO.println("Se cumple la condición");
}
```

La segunda condición solamente se evalúa si `number != 0` es verdadera.

Esto evita realizar una división entre cero.

---

## 5.2. La sentencia switch

La sentencia `switch` permite seleccionar qué bloque de instrucciones ejecutar dependiendo del valor de una expresión.

Es especialmente útil cuando queremos comparar una misma expresión con diferentes valores posibles.

Su sintaxis tradicional es:

```java
switch (expression) {
    case value1:
        // Sentencias
        break;

    case value2:
        // Sentencias
        break;

    default:
        // Sentencias si no coincide ningún caso
}
```

Ejemplo:

```java
int option = 2;

switch (option) {
    case 1:
        IO.println("Crear");
        break;

    case 2:
        IO.println("Modificar");
        break;

    case 3:
        IO.println("Eliminar");
        break;

    default:
        IO.println("Opción no válida");
}
```

La expresión se evalúa una sola vez y se compara con los diferentes valores `case`.

Si coincide con alguno, se ejecutan las instrucciones correspondientes.

### 5.2.1. La sentencia break en switch tradicional

En la sintaxis tradicional, `break` permite finalizar la ejecución del `switch`.

Si no utilizamos `break`, la ejecución continúa con las instrucciones de los siguientes casos, aunque sus valores no coincidan.

Este comportamiento se denomina *fall-through*.

Ejemplo:

```java
int option = 1;

switch (option) {
    case 1:
        IO.println("Uno");

    case 2:
        IO.println("Dos");

    case 3:
        IO.println("Tres");
}
```

La salida será:

```text
Uno
Dos
Tres
```

Esto sucede porque no hay ninguna sentencia que interrumpa la ejecución después del primer caso.

Podemos aprovechar este comportamiento cuando varios casos deben realizar las mismas operaciones:

```java
int month = 2;

switch (month) {
    case 12:
    case 1:
    case 2:
        IO.println("Invierno");
        break;

    case 3:
    case 4:
    case 5:
        IO.println("Primavera");
        break;

    default:
        IO.println("Otra estación");
}
```

En este ejemplo, los meses de diciembre, enero y febrero comparten el mismo bloque.

### 5.2.2. La etiqueta default

La etiqueta `default` permite especificar qué instrucciones se ejecutan cuando ninguno de los casos anteriores coincide.

Es opcional y puede aparecer en cualquier posición, aunque normalmente se coloca al final.

```java
switch (option) {
    case 1:
        IO.println("Opción 1");
        break;

    default:
        IO.println("Opción desconocida");
        break;
}
```

### 5.2.3. Varios valores en un mismo caso

Java permite utilizar varios valores en una misma etiqueta `case`, separándolos mediante comas.

```java
int month = 2;

switch (month) {
    case 12, 1, 2:
        IO.println("Invierno");
        break;

    case 3, 4, 5:
        IO.println("Primavera");
        break;

    case 6, 7, 8:
        IO.println("Verano");
        break;

    case 9, 10, 11:
        IO.println("Otoño");
        break;
}
```

Esta sintaxis evita tener que escribir varias etiquetas consecutivas.

### 5.2.4. Sintaxis moderna de switch

Java permite utilizar una sintaxis más moderna para escribir las alternativas de un `switch`.

En lugar de utilizar `case` seguido de dos puntos, podemos utilizar `case` seguido de una flecha `->`.

```java
int option = 2;

switch (option) {
    case 1 -> IO.println("Crear");
    case 2 -> IO.println("Modificar");
    case 3 -> IO.println("Eliminar");
    default -> IO.println("Opción no válida");
}
```

Esta sintaxis presenta varias ventajas:

- No necesita `break`.
- No existe el comportamiento *fall-through*.
- Cada alternativa tiene una ejecución independiente.
- Si una alternativa contiene varias instrucciones, podemos utilizar un bloque.

```java
switch (option) {
    case 1 -> {
        IO.println("Has seleccionado crear");
        IO.println("Preparando la operación...");
    }

    case 2 -> {
        IO.println("Has seleccionado modificar");
        IO.println("Buscando los datos...");
    }

    default -> IO.println("Opción no válida");
}
```

La flecha `->` indica que las instrucciones de esa alternativa se ejecutan sin continuar automáticamente con las siguientes.

---

## 5.3. Switch como expresión

Además de utilizarse como sentencia, `switch` puede utilizarse como expresión para producir un valor.

En este caso, el resultado puede asignarse a una variable o utilizarse dentro de otra expresión.

```java
int option = 2;

String message = switch (option) {
    case 1 -> "Crear";
    case 2 -> "Modificar";
    case 3 -> "Eliminar";
    default -> "Opción no válida";
};

IO.println(message);
```

La diferencia fundamental es que una sentencia `switch` ejecuta instrucciones, mientras que una expresión `switch` produce un valor.

### 5.3.1. Bloques y yield

Cuando una alternativa de una expresión `switch` necesita ejecutar varias instrucciones, podemos utilizar un bloque.

Para indicar el valor que debe producir ese bloque utilizamos `yield`.

```java
int option = 2;

String message = switch (option) {
    case 1 -> {
        IO.println("Has seleccionado crear");
        yield "Crear";
    }

    case 2 -> {
        IO.println("Has seleccionado modificar");
        yield "Modificar";
    }

    default -> {
        IO.println("Opción no válida");
        yield "Desconocida";
    }
};

IO.println(message);
```

`yield` proporciona el valor que devuelve la expresión `switch`.

No debe confundirse con `break`: `yield` proporciona un resultado, mientras que `break` permite abandonar una sentencia `switch` tradicional o un bucle.

### 5.3.2. Tipos de valores admitidos

La expresión utilizada en un `switch` debe ser de un tipo compatible con las alternativas admitidas por Java.

Entre los tipos habituales encontramos:

- Tipos enteros compatibles: `byte`, `short`, `char` e `int`.
- Tipos envoltorio correspondientes.
- `String`.
- Tipos enumerados (`enum`).

No podemos utilizar directamente valores de tipo `long`, `float`, `double` o `boolean` como expresión de un `switch`.

---

# 6. Estructuras de repetición o bucles

Las estructuras de repetición permiten ejecutar varias veces una sentencia o un bloque de sentencias.

Java dispone de tres estructuras principales de repetición:

- `while`.
- `do-while`.
- `for`.

La elección de una u otra depende de las características del problema.

## 6.1. Bucle while

El bucle `while` permite repetir una sentencia o bloque mientras una condición sea verdadera.

Su sintaxis es:

```java
while (condition) {
    // Sentencias que se repiten
}
```

La condición se evalúa antes de ejecutar el cuerpo del bucle.

Por tanto, si la condición es falsa desde el principio, el cuerpo no se ejecutará ninguna vez.

Ejemplo:

```java
int counter = 1;

while (counter <= 5) {
    IO.println(counter);
    counter++;
}
```

Salida:

```text
1
2
3
4
5
```

El funcionamiento del bucle es el siguiente:

1. Se evalúa la condición.
2. Si es verdadera, se ejecuta el cuerpo.
3. Al finalizar el cuerpo, se vuelve al paso 1.
4. Si la condición es falsa, termina el bucle y continúa la ejecución del programa.

### 6.1.1. Bucles que pueden no ejecutarse

Como la condición se evalúa antes de ejecutar el cuerpo, un bucle `while` puede no ejecutarse ninguna vez.

```java
int number = 10;

while (number < 5) {
    IO.println(number);
    number++;
}
```

En este caso, el cuerpo no llega a ejecutarse porque la condición es falsa desde el principio.

### 6.1.2. Bucles infinitos

Un bucle infinito es aquel cuya condición nunca llega a ser falsa.

```java
while (true) {
    IO.println("Ejecutando...");
}
```

También podemos provocar un bucle infinito si olvidamos modificar una variable que interviene en la condición:

```java
int counter = 1;

while (counter <= 5) {
    IO.println(counter);
}
```

En este ejemplo, `counter` nunca cambia, por lo que la condición siempre es verdadera.

Los bucles infinitos pueden ser intencionados en determinados programas, pero normalmente se producen por un error en la lógica del bucle.

---

## 6.2. Bucle do-while

El bucle `do-while` permite repetir una sentencia o bloque mientras una condición sea verdadera.

Su principal diferencia respecto a `while` es que la condición se evalúa después de ejecutar el cuerpo.

Su sintaxis es:

```java
do {
    // Sentencias que se repiten
} while (condition);
```

Ejemplo:

```java
int counter = 1;

do {
    IO.println(counter);
    counter++;
} while (counter <= 5);
```

Salida:

```text
1
2
3
4
5
```

El funcionamiento es el siguiente:

1. Se ejecuta el cuerpo del bucle.
2. Se evalúa la condición.
3. Si es verdadera, se vuelve a ejecutar el cuerpo.
4. Si es falsa, termina el bucle.

### 6.2.1. El cuerpo se ejecuta al menos una vez

Como la condición se comprueba después de ejecutar el cuerpo, un bucle `do-while` siempre se ejecuta al menos una vez.

```java
int number = 10;

do {
    IO.println(number);
    number++;
} while (number < 5);
```

Aunque la condición sea falsa desde el principio, se muestra el número 10 una vez.

### 6.2.2. Ejemplo: validar una entrada

El bucle `do-while` resulta especialmente útil cuando necesitamos ejecutar una operación al menos una vez y repetirla hasta que se cumpla una condición.

```java
int number;

do {
    number = Integer.parseInt(IO.readln("Introduce un número positivo: "));
} while (number <= 0);

IO.println("Número válido: " + number);
```

En este ejemplo, solicitamos un número al usuario y repetimos la petición mientras el valor sea menor o igual que cero.

---

## 6.3. Bucle for

El bucle `for` permite repetir un bloque de sentencias controlando la inicialización, la condición y la actualización de una variable.

Su sintaxis general es:

```java
for (initialization; condition; update) {
    // Sentencias que se repiten
}
```

Está compuesto por tres partes:

1. **Inicialización:** se ejecuta una sola vez, antes de comenzar el bucle.
2. **Condición:** se evalúa antes de cada iteración.
3. **Actualización:** se ejecuta al terminar cada iteración, antes de volver a comprobar la condición.

Ejemplo:

```java
for (int counter = 1; counter <= 5; counter++) {
    IO.println(counter);
}
```

Salida:

```text
1
2
3
4
5
```

El funcionamiento es:

1. Se ejecuta la inicialización.
2. Se evalúa la condición.
3. Si es verdadera, se ejecuta el cuerpo.
4. Se ejecuta la actualización.
5. Se vuelve al paso 2.
6. Si la condición es falsa, termina el bucle.

### 6.3.1. Declaración de la variable de control

Es habitual declarar la variable de control directamente en la inicialización del `for`.

```java
for (int counter = 0; counter < 10; counter++) {
    IO.println(counter);
}
```

Cuando la variable se declara en el encabezado del bucle, su ámbito se limita al propio bucle.

```java
for (int counter = 0; counter < 10; counter++) {
    IO.println(counter);
}

IO.println(counter); // Error: counter está fuera de su ámbito
```

También podemos declarar la variable antes del bucle:

```java
int counter;

for (counter = 0; counter < 10; counter++) {
    IO.println(counter);
}

IO.println(counter); // Correcto
```

En este caso, la variable sigue existiendo después de finalizar el bucle.

### 6.3.2. Varias variables de control

Podemos declarar y actualizar varias variables en el encabezado de un `for`.

```java
for (int first = 0, second = 10;
     first < second;
     first++, second--) {

    IO.println(first + " - " + second);
}
```

Cuando declaramos varias variables en la inicialización, todas deben tener el mismo tipo.

### 6.3.3. Partes opcionales del for

Las tres partes del encabezado de un `for` son opcionales.

```java
for (;;) {
    IO.println("Bucle infinito");
}
```

Si omitimos la condición, se considera que siempre es verdadera.

También podemos omitir la inicialización o la actualización:

```java
int counter = 0;

for (; counter < 5;) {
    IO.println(counter);
    counter++;
}
```

Este bucle es equivalente a:

```java
int counter = 0;

while (counter < 5) {
    IO.println(counter);
    counter++;
}
```

No debemos confundir la posibilidad de omitir una parte con la eliminación de sus separadores. Los dos puntos y coma deben mantenerse.

---

## 6.4. Comparación entre while, do-while y for

Las tres estructuras permiten repetir instrucciones, pero cada una resulta más adecuada para determinadas situaciones.

| Estructura | Cuándo se comprueba la condición | Número mínimo de ejecuciones |
|---|---|---:|
| `while` | Antes del cuerpo | 0 |
| `do-while` | Después del cuerpo | 1 |
| `for` | Antes del cuerpo | 0 |

### ¿Cuándo utilizar cada una?

**while**

Es apropiado cuando no sabemos de antemano cuántas veces tendremos que repetir una operación y queremos comprobar la condición antes de ejecutarla.

```java
while (number != 0) {
    number = Integer.parseInt(IO.readln("Introduce un número (0 para terminar): "));
}
```

**do-while**

Es apropiado cuando necesitamos ejecutar una operación al menos una vez.

```java
do {
    IO.println("1. Crear");
    IO.println("2. Modificar");
    IO.println("3. Salir");

    option = Integer.parseInt(IO.readln("Selecciona una opción: "));
} while (option < 1 || option > 3);
```

**for**

Es especialmente apropiado cuando conocemos el número de iteraciones o utilizamos una variable de control.

```java
for (int counter = 1; counter <= 10; counter++) {
    IO.println(counter);
}
```

Aunque estas son las situaciones habituales, no existe una regla que obligue a utilizar un tipo de bucle concreto. En muchos casos podemos resolver un mismo problema con cualquiera de ellos.

---

# 7. Sentencias break y continue

Las sentencias `break` y `continue` permiten alterar el flujo normal de ejecución de los bucles.

También pueden utilizarse en determinadas estructuras `switch`.

## 7.1. Sentencia break

La sentencia `break` permite finalizar inmediatamente el bucle o la sentencia `switch` en la que se encuentra.

Cuando se ejecuta, el programa continúa en la primera sentencia situada después de esa estructura.

Ejemplo:

```java
for (int counter = 1; counter <= 10; counter++) {
    if (counter == 5) {
        break;
    }

    IO.println(counter);
}

IO.println("Fin del bucle");
```

Salida:

```text
1
2
3
4
Fin del bucle
```

Cuando `counter` alcanza el valor 5, se ejecuta `break` y el bucle termina inmediatamente.

Las instrucciones posteriores al `break`, dentro del bucle, no se ejecutan.

### 7.1.1. break en bucles while y do-while

`break` no está limitado al bucle `for`. También podemos utilizarlo en `while` y `do-while`.

```java
int number;

while (true) {
    number = Integer.parseInt(IO.readln("Introduce un número (0 para terminar): "));

    if (number == 0) {
        break;
    }

    IO.println("Has introducido: " + number);
}

IO.println("Programa finalizado");
```

En este caso, el bucle se repite indefinidamente hasta que el usuario introduce el valor cero.

### 7.1.2. break en bucles anidados

Cuando utilizamos bucles anidados, una sentencia `break` sin etiqueta solamente termina el bucle más interno en el que se encuentra.

```java
for (int row = 1; row <= 3; row++) {

    for (int column = 1; column <= 3; column++) {

        if (column == 2) {
            break;
        }

        IO.println(row + ", " + column);
    }
}
```

El `break` termina el bucle de las columnas, pero el bucle de las filas continúa ejecutándose.

Por tanto, la salida será:

```text
1, 1
2, 1
3, 1
```

### 7.1.3. break con etiquetas

Java permite utilizar etiquetas para identificar sentencias y abandonar directamente un bucle exterior desde un bucle anidado.

Una etiqueta se escribe como un identificador seguido de dos puntos.

```java
outerLoop:
for (int row = 1; row <= 3; row++) {

    for (int column = 1; column <= 3; column++) {

        if (row == 2 && column == 2) {
            break outerLoop;
        }

        IO.println(row + ", " + column);
    }
}
```

Cuando se ejecuta `break outerLoop`, termina directamente el bucle identificado con esa etiqueta, aunque existan otros bucles interiores.

La ejecución continúa después del bucle etiquetado.

Esta característica es útil en situaciones con varios niveles de anidamiento, aunque normalmente conviene evitar abusar de ella para mantener el código sencillo.

---

## 7.2. Sentencia continue

La sentencia `continue` permite finalizar la iteración actual de un bucle y pasar a la siguiente.

A diferencia de `break`, no termina el bucle.

Ejemplo:

```java
for (int counter = 1; counter <= 10; counter++) {

    if (counter == 5) {
        continue;
    }

    IO.println(counter);
}
```

Salida:

```text
1
2
3
4
6
7
8
9
10
```

Cuando `counter` vale 5, se ejecuta `continue` y se omiten las instrucciones restantes de esa iteración.

El bucle continúa con la siguiente iteración.

### 7.2.1. continue en bucles while

En un bucle `while`, `continue` hace que se vuelva a comprobar la condición.

Debemos tener cuidado de no omitir la actualización de las variables que controlan el bucle.

Por ejemplo, este código puede provocar un bucle infinito:

```java
int counter = 0;

while (counter < 10) {

    if (counter == 5) {
        continue;
    }

    IO.println(counter);
    counter++;
}
```

Cuando `counter` alcanza el valor 5, se ejecuta `continue` y se omite `counter++`.

Como la variable permanece en 5, la condición sigue siendo verdadera y el bucle no termina.

Una solución sería actualizar la variable antes de continuar:

```java
int counter = 0;

while (counter < 10) {

    if (counter == 5) {
        counter++;
        continue;
    }

    IO.println(counter);
    counter++;
}
```

### 7.2.2. continue en bucles for

En un bucle `for`, cuando se ejecuta `continue`, se omite el resto del cuerpo, pero sí se ejecuta la parte de actualización antes de comprobar de nuevo la condición.

```java
for (int counter = 1; counter <= 10; counter++) {

    if (counter == 5) {
        continue;
    }

    IO.println(counter);
}
```

En este caso, después de ejecutar `continue`, se realiza `counter++` y comienza la siguiente iteración.

### 7.2.3. continue en bucles anidados

Al igual que ocurre con `break`, un `continue` sin etiqueta afecta al bucle más interno en el que se encuentra.

```java
for (int row = 1; row <= 3; row++) {

    for (int column = 1; column <= 3; column++) {

        if (column == 2) {
            continue;
        }

        IO.println(row + ", " + column);
    }
}
```

En cada fila se omite la columna 2, pero el resto de columnas se procesan normalmente.

### 7.2.4. continue con etiquetas

También podemos utilizar etiquetas con `continue` para pasar a la siguiente iteración de un bucle exterior.

```java
outerLoop:
for (int row = 1; row <= 3; row++) {

    for (int column = 1; column <= 3; column++) {

        if (column == 2) {
            continue outerLoop;
        }

        IO.println(row + ", " + column);
    }
}
```

Cuando se alcanza la columna 2, se abandona la iteración actual del bucle exterior y se pasa directamente a la siguiente fila.

---

## 7.3. Diferencias entre break y continue

| Sentencia | Comportamiento |
|---|---|
| `break` | Finaliza el bucle completo. |
| `continue` | Finaliza la iteración actual y pasa a la siguiente. |

Ejemplo comparativo:

```java
for (int number = 1; number <= 10; number++) {

    if (number == 5) {
        break;
    }

    IO.print(number + " ");
}
```

Salida:

```text
1 2 3 4
```

En cambio:

```java
for (int number = 1; number <= 10; number++) {

    if (number == 5) {
        continue;
    }

    IO.print(number + " ");
}
```

Salida:

```text
1 2 3 4 6 7 8 9 10
```

---

# 8. Bucles anidados

Un bucle anidado es un bucle que se encuentra dentro del cuerpo de otro bucle.

Podemos anidar cualquier tipo de bucle dentro de otro.

Por ejemplo:

```java
for (int row = 1; row <= 3; row++) {

    for (int column = 1; column <= 4; column++) {
        IO.print("* ");
    }

    IO.println();
}
```

Salida:

```text
* * * *
* * * *
* * * *
```

El bucle exterior controla las filas y el interior controla las columnas.

Por cada iteración del bucle exterior, el bucle interior se ejecuta completamente.

### 8.1. Número de iteraciones

Si un bucle exterior realiza 3 iteraciones y el interior realiza 4 iteraciones por cada una de ellas, el cuerpo del bucle interior se ejecutará un total de:

$$3 \times 4 = 12$$

iteraciones.

Ejemplo:

```java
for (int row = 1; row <= 3; row++) {

    for (int column = 1; column <= 4; column++) {
        IO.println("Fila: " + row + ", columna: " + column);
    }
}
```

El bucle interior se ejecuta cuatro veces por cada iteración del exterior.

### 8.2. Bucles anidados con condiciones dependientes

No siempre el número de iteraciones del bucle interior es constante.

```java
for (int row = 1; row <= 5; row++) {

    for (int column = 1; column <= row; column++) {
        IO.print("* ");
    }

    IO.println();
}
```

Salida:

```text
*
* *
* * *
* * * *
* * * * *
```

En este caso, el número de iteraciones del bucle interior depende del valor de la variable del bucle exterior.

Los bucles anidados son especialmente útiles para trabajar con tablas, patrones, coordenadas y matrices.

---

# 9. Buenas prácticas al utilizar estructuras de control

El uso adecuado de las estructuras de control facilita la lectura, el mantenimiento y la corrección de los programas.

Algunas recomendaciones importantes son:

### 9.1. Utilizar bloques

Aunque una estructura de control permita utilizar una única sentencia sin llaves, es recomendable utilizar siempre bloques.

```java
if (number > 0) {
    IO.println("Positivo");
}
```

### 9.2. Evitar condiciones innecesariamente complejas

Es preferible dividir una condición demasiado larga en varias condiciones más sencillas cuando ello mejore la comprensión.

### 9.3. Evitar bucles infinitos accidentales

Debemos comprobar que las variables que intervienen en la condición del bucle se modifican correctamente.

### 9.4. Elegir el bucle adecuado

- `while`: cuando la repetición depende de una condición.
- `do-while`: cuando necesitamos ejecutar el cuerpo al menos una vez.
- `for`: cuando existe una variable de control o un número de iteraciones conocido.

### 9.5. Utilizar break y continue con moderación

Aunque pueden simplificar determinados algoritmos, un uso excesivo puede dificultar la comprensión del flujo de ejecución.

### 9.6. Evitar anidamientos excesivos

Cuando una estructura contiene demasiados niveles de anidamiento, el código puede resultar difícil de seguir.

Más adelante, cuando estudiemos funciones y modularización, aprenderemos a dividir los problemas en partes más pequeñas para simplificar estos casos.

---

# 10. Resumen

## Tipos de sentencias

| Tipo | Descripción |
|---|---|
| Declaración | Introduce una variable o constante. |
| Expresión | Ejecuta una asignación, incremento, invocación de método o creación de objeto. |
| Bloque | Agrupa varias sentencias y delimita un ámbito. |
| Selección | Permite elegir qué instrucciones ejecutar. |
| Iteración | Permite repetir instrucciones. |
| Salto | Altera el flujo normal de ejecución. |

## Estructuras de decisión

| Estructura | Descripción |
|---|---|
| `if` | Ejecuta un bloque cuando se cumple una condición. |
| `if-else` | Permite elegir entre dos alternativas. |
| `else if` | Permite comprobar varias condiciones. |
| `switch` | Selecciona una alternativa entre varios casos. |

## Estructuras de repetición

| Estructura | Descripción |
|---|---|
| `while` | Repite mientras una condición sea verdadera. |
| `do-while` | Ejecuta primero el cuerpo y después comprueba la condición. |
| `for` | Repite controlando inicialización, condición y actualización. |

## Sentencias de salto

| Sentencia | Descripción |
|---|---|
| `break` | Finaliza un bucle o un `switch`. |
| `continue` | Omite el resto de la iteración actual y pasa a la siguiente. |
| `break etiqueta` | Finaliza una estructura identificada mediante una etiqueta. |
| `continue etiqueta` | Pasa a la siguiente iteración de un bucle etiquetado. |

---

# 11. Ejemplo integrador

El siguiente programa utiliza diferentes estructuras de control para gestionar un pequeño menú de operaciones matemáticas.

El usuario puede seleccionar una operación, introducir los valores necesarios y repetir el proceso hasta seleccionar la opción de salida.

```java
int option;

do {
    IO.println("\n--- CALCULADORA ---");
    IO.println("1. Sumar");
    IO.println("2. Restar");
    IO.println("3. Multiplicar");
    IO.println("4. Dividir");
    IO.println("0. Salir");

    option = Integer.parseInt(IO.readln("Selecciona una opción: "));

    if (option >= 1 && option <= 4) {

        double first = Double.parseDouble(IO.readln("Introduce el primer número: "));
        double second = Double.parseDouble(IO.readln("Introduce el segundo número: "));

        switch (option) {
            case 1 -> IO.println("Resultado: " + (first + second));

            case 2 -> IO.println("Resultado: " + (first - second));

            case 3 -> IO.println("Resultado: " + (first * second));

            case 4 -> {
                if (second == 0) {
                    IO.println("No se puede dividir entre cero");
                } else {
                    IO.println("Resultado: " + (first / second));
                }
            }
        }

    } else if (option != 0) {
        IO.println("Opción no válida");
    }

} while (option != 0);

IO.println("Hasta pronto");
```

En este programa encontramos:

- Un bloque de sentencias.
- Una declaración de variables.
- Un bucle `do-while`.
- Una estructura `if-else if`.
- Un `switch` con sintaxis moderna.
- Una estructura `if-else` anidada.
- Operadores lógicos y relacionales.
- Invocaciones de métodos.
- Operaciones aritméticas.

El ejemplo muestra cómo podemos combinar diferentes sentencias para controlar el comportamiento de un programa.