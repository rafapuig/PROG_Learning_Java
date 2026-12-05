# Ejercicios: Clases envoltorio (Wrapper Classes)

Los ejercicios están ordenados por dificultad creciente. Cada uno incluye una solución y una explicación de los conceptos que se trabajan.

## 1. Identificar las clases envoltorio

Escribe el nombre de la clase envoltorio correspondiente a cada tipo primitivo:

1. `int`
2. `double`
3. `char`
4. `boolean`
5. `long`
6. `float`
7. `byte`
8. `short`

### Solución

| Tipo primitivo | Clase envoltorio |
|---|---|
| `int` | `Integer` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |
| `long` | `Long` |
| `float` | `Float` |
| `byte` | `Byte` |
| `short` | `Short` |

### Explicación

Cada tipo primitivo de Java tiene una clase envoltorio asociada. Estas clases permiten representar valores primitivos mediante objetos y proporcionan métodos y constantes para trabajar con ellos.

Las seis clases envoltorio numéricas (`Byte`, `Short`, `Integer`, `Long`, `Float` y `Double`) heredan de `Number`.

`Character` y `Boolean` no heredan de `Number`.

---

## 2. Reconocer la jerarquía de clases

Indica si las siguientes afirmaciones son verdaderas o falsas. Justifica las respuestas.

1. `Integer` hereda de `Number`.
2. `Double` hereda directamente de `Object`.
3. `Character` hereda de `Number`.
4. `Boolean` hereda de `Object`.
5. `Number` es una clase abstracta.
6. `Long` y `Integer` son clases hermanas dentro de la jerarquía de `Number`.

### Solución

1. Verdadera.
2. Falsa.
3. Falsa.
4. Verdadera.
5. Verdadera.
6. Verdadera.

### Explicación

La jerarquía simplificada es:

```text
Object
   |
   +-- Number (abstract)
   |      |
   |      +-- Byte
   |      +-- Short
   |      +-- Integer
   |      +-- Long
   |      +-- Float
   |      +-- Double
   |
   +-- Character
   |
   +-- Boolean
```

`Number` es una clase abstracta que sirve como superclase común para las clases envoltorio numéricas.

Una clase abstracta no se puede instanciar directamente, pero puede utilizarse como tipo de una referencia.

---

## 3. Consultar constantes de Integer

Escribe un programa que muestre:

- El valor entero mínimo representable por `int`.
- El valor entero máximo representable por `int`.
- El número de bits utilizados para representar un `int`.
- El número de bytes utilizados para representar un `int`.

### Solución

```java
IO.println("Valor mínimo: " + Integer.MIN_VALUE);
IO.println("Valor máximo: " + Integer.MAX_VALUE);
IO.println("Número de bits: " + Integer.SIZE);
IO.println("Número de bytes: " + Integer.BYTES);
```

### Explicación

`Integer` proporciona varias constantes estáticas:

- `MIN_VALUE`: valor entero mínimo.
- `MAX_VALUE`: valor entero máximo.
- `SIZE`: número de bits utilizados.
- `BYTES`: número de bytes utilizados.

Son campos estáticos porque pertenecen a la clase y no a un objeto concreto.

Por eso se accede a ellos utilizando el nombre de la clase:

```java
Integer.MAX_VALUE
```

No necesitamos crear ningún objeto `Integer`.

---

## 4. Utilizar métodos estáticos de Character

Escribe un programa que solicite un carácter y determine:

- Si es una letra.
- Si es un dígito.
- Si es una letra mayúscula.
- Si es una letra minúscula.
- Si es un espacio en blanco.

### Solución

```java
IO.print("Introduce un carácter: ");
char character = IO.readln().charAt(0);

IO.println("¿Es una letra? " + Character.isLetter(character));
IO.println("¿Es un dígito? " + Character.isDigit(character));
IO.println("¿Es mayúscula? " + Character.isUpperCase(character));
IO.println("¿Es minúscula? " + Character.isLowerCase(character));
IO.println("¿Es un espacio? " + Character.isWhitespace(character));
```

### Explicación

`Character` proporciona métodos estáticos que permiten comprobar las características de un carácter.

Por ejemplo:

```java
Character.isDigit('7')
```

devuelve `true`, mientras que:

```java
Character.isDigit('A')
```

devuelve `false`.

Todos estos métodos se invocan utilizando el nombre de la clase, porque son métodos estáticos.

En este ejercicio utilizamos `charAt(0)` para obtener el primer carácter de la entrada. No estamos estudiando todavía la API de `String`; simplemente aprovechamos un método que ya necesitamos para obtener el carácter.

---

## 5. Convertir cadenas a números

Escribe un programa que solicite dos números enteros y dos números decimales. Los valores se introducirán mediante el teclado y deberán convertirse a sus tipos numéricos correspondientes.

Después, muestra:

- La suma de los dos enteros.
- La suma de los dos decimales.

### Solución

```java
IO.print("Introduce el primer número entero: ");
int firstInteger = Integer.parseInt(IO.readln());

IO.print("Introduce el segundo número entero: ");
int secondInteger = Integer.parseInt(IO.readln());

IO.print("Introduce el primer número decimal: ");
double firstDecimal = Double.parseDouble(IO.readln());

IO.print("Introduce el segundo número decimal: ");
double secondDecimal = Double.parseDouble(IO.readln());

IO.println("Suma de enteros: " + (firstInteger + secondInteger));
IO.println("Suma de decimales: " + (firstDecimal + secondDecimal));
```

### Explicación

Los métodos `parseInt()` y `parseDouble()` permiten convertir una cadena en un valor primitivo.

Por ejemplo:

```java
int number = Integer.parseInt("125");
double price = Double.parseDouble("19.95");
```

El resultado de `parseInt()` es un `int`, mientras que el resultado de `parseDouble()` es un `double`.

Es importante distinguir entre convertir una cadena en un primitivo y obtener un objeto envoltorio.

---

## 6. Diferenciar parseInt() y valueOf()

Observa el siguiente código:

```java
int first = Integer.parseInt("250");
Integer second = Integer.valueOf("250");
```

Responde:

1. ¿Qué tipo tiene `first`?
2. ¿Qué tipo tiene `second`?
3. ¿Qué diferencia existe entre ambos métodos?
4. ¿Se puede utilizar `second` directamente en una operación aritmética?

### Solución

1. `first` es de tipo primitivo `int`.
2. `second` es de tipo referencia `Integer`.
3. `parseInt()` devuelve un `int`, mientras que `valueOf()` devuelve un objeto `Integer`.
4. Sí, Java realiza automáticamente el unboxing cuando necesita utilizar el valor primitivo.

Por ejemplo:

```java
IO.println(first + 10);
IO.println(second + 10);
```

Ambas instrucciones muestran `260`.

### Explicación

Los métodos `parseXxx()` convierten una cadena en un valor primitivo.

Los métodos `valueOf()` permiten obtener un objeto de la clase envoltorio correspondiente.

Por ejemplo:

```java
int number = Integer.parseInt("100");
Integer object = Integer.valueOf("100");
```

Aunque ambos representan el mismo valor numérico, sus tipos son diferentes.

---

## 7. Utilizar los métodos de Number

Escribe un programa que cree un objeto `Double` a partir del valor `125.75`.

Utiliza los métodos heredados de `Number` para obtener su valor como:

- `byte`
- `short`
- `int`
- `long`
- `float`
- `double`

### Solución

```java
Double number = 125.75;

IO.println("Como byte: " + number.byteValue());
IO.println("Como short: " + number.shortValue());
IO.println("Como int: " + number.intValue());
IO.println("Como long: " + number.longValue());
IO.println("Como float: " + number.floatValue());
IO.println("Como double: " + number.doubleValue());
```

### Explicación

Las clases envoltorio numéricas heredan de `Number`.

Esta clase proporciona métodos que permiten obtener el valor numérico representado por el objeto en diferentes tipos primitivos.

Por ejemplo:

```java
number.intValue()
```

devuelve el valor como un `int`.

Cuando se convierte un valor decimal en un tipo entero, se descarta la parte fraccionaria. No se realiza un redondeo.

Por tanto, `125.75` se convierte en `125`.

---

## 8. Conversiones entre tipos numéricos

Escribe un programa que solicite un número decimal y muestre su conversión a `int`, `long` y `float`.

### Solución

```java
IO.print("Introduce un número decimal: ");
Double number = Double.valueOf(IO.readln());

int integerValue = number.intValue();
long longValue = number.longValue();
float floatValue = number.floatValue();

IO.println("Como int: " + integerValue);
IO.println("Como long: " + longValue);
IO.println("Como float: " + floatValue);
```

### Explicación

El método `valueOf()` permite obtener un objeto `Double` a partir de una cadena.

Después podemos utilizar los métodos heredados de `Number` para convertir su contenido a otros tipos numéricos.

Hay que tener en cuenta que:

- Al convertir a `int` o `long`, se descarta la parte decimal.
- Al convertir a `float`, puede producirse una pérdida de precisión porque `float` tiene menos precisión que `double`.

---

## 9. Autoboxing y unboxing

Analiza el siguiente código y determina qué valor muestra cada instrucción.

```java
int first = 25;

Integer second = first;

Integer third = 10;

int result = second + third;

IO.println(first);
IO.println(second);
IO.println(result);
```

### Solución

La salida es:

```text
25
25
35
```

### Explicación

En esta instrucción:

```java
Integer second = first;
```

Java convierte automáticamente el valor primitivo `int` en un objeto `Integer`. Esta conversión se denomina **autoboxing**.

En cambio, en esta instrucción:

```java
int result = second + third;
```

Java necesita los valores primitivos para realizar la suma. Por eso convierte automáticamente los objetos `Integer` en valores `int`.

Esta operación se denomina **unboxing**.

El programador no necesita invocar explícitamente `valueOf()` ni `intValue()`.

---

## 10. Detectar autoboxing y unboxing

Indica qué conversiones automáticas se producen en cada instrucción. Si no se produce ninguna, indícalo también.

```java
int first = 10;
Integer second = first;
int third = second;
Double fourth = 12.5;
double fifth = fourth;
Number sixth = first;
```

### Solución

1. `int first = 10;`

   No hay conversión entre primitivo y envoltorio.

2. `Integer second = first;`

   Autoboxing: `int` a `Integer`.

3. `int third = second;`

   Unboxing: `Integer` a `int`.

4. `Double fourth = 12.5;`

   Autoboxing: el literal `12.5` es de tipo `double` y se convierte en `Double`.

5. `double fifth = fourth;`

   Unboxing: `Double` a `double`.

6. `Number sixth = first;`

   Se produce autoboxing a `Integer`, que puede utilizarse como referencia de tipo `Number`.

### Explicación

El autoboxing y el unboxing simplifican el trabajo con clases envoltorio.

También es importante observar que una referencia de tipo `Number` puede apuntar a un objeto `Integer`, porque `Integer` hereda de `Number`.

---

## 11. Comparar objetos envoltorio

Analiza el siguiente código:

```java
Integer first = 100;
Integer second = 100;

IO.println(first == second);
IO.println(first.equals(second));
```

¿Qué resultado se obtiene? ¿Por qué?

### Solución

En las implementaciones habituales de Java, ambas instrucciones muestran:

```text
true
true
```

### Explicación

El operador `==` compara referencias cuando se utiliza con objetos. En el caso de `Integer`, Java garantiza que las conversiones mediante autoboxing y las llamadas a `Integer.valueOf()` compartan instancias para determinados valores, incluyendo los comprendidos entre -128 y 127.

Por tanto, en este ejemplo ambas referencias apuntan al mismo objeto.

En cambio:

```java
first.equals(second)
```

compara el contenido de los objetos.

Es importante recordar que `==` no es el mecanismo adecuado para comparar el valor numérico de dos objetos envoltorio.

---

## 12. Comparar valores fuera de la caché

Analiza el siguiente código:

```java
Integer first = 1000;
Integer second = 1000;

IO.println(first == second);
IO.println(first.equals(second));
```

Responde:

1. ¿Qué resultado muestra la segunda instrucción?
2. ¿Qué resultado puede mostrar la primera?
3. ¿Por qué no debemos utilizar `==` para comparar el contenido de dos objetos `Integer`?

### Solución

1. La segunda instrucción muestra `true`.
2. La primera puede mostrar `true` o `false`.
3. Porque `==` compara referencias, no el contenido de los objetos.

### Explicación

Java garantiza el uso compartido de determinadas instancias de `Integer` para valores comprendidos entre -128 y 127.

Fuera de ese intervalo no debemos asumir que dos conversiones automáticas producen la misma referencia.

La especificación no garantiza que los objetos correspondientes a valores mayores que 127 sean necesariamente distintos, porque una implementación puede ampliar la caché.

Por eso, para comparar el contenido de dos objetos envoltorio, debemos utilizar `equals()`.

---

## 13. Trabajar con Boolean

Escribe un programa que solicite al usuario una respuesta afirmativa o negativa (`true` o `false`).

Convierte la entrada a un valor `boolean` utilizando `Boolean.parseBoolean()` y muestra el resultado.

### Solución

```java
IO.print("¿Está activado el sistema? (true/false): ");
boolean enabled = Boolean.parseBoolean(IO.readln());

if (enabled) {
    IO.println("El sistema está activado.");
} else {
    IO.println("El sistema está desactivado.");
}
```

### Explicación

`Boolean.parseBoolean()` convierte una cadena en un valor primitivo `boolean`.

Devuelve `true` cuando la cadena contiene `"true"`, sin distinguir entre mayúsculas y minúsculas.

En cualquier otro caso devuelve `false`.

Por ejemplo:

```java
Boolean.parseBoolean("true")   // true
Boolean.parseBoolean("TRUE")   // true
Boolean.parseBoolean("false")  // false
Boolean.parseBoolean("hola")   // false
```

Es importante destacar que este método no comprueba si la entrada es válida. Cualquier texto distinto de `"true"` se interpreta como `false`.

---

## 14. El problema del unboxing de null

Analiza el siguiente programa:

```java
Integer number = null;

int result = number;

IO.println(result);
```

¿Qué sucede al ejecutarlo? Explica por qué.

### Solución

El programa lanza una excepción `NullPointerException` al intentar ejecutar:

```java
int result = number;
```

### Explicación

Una variable de tipo primitivo siempre contiene un valor de su tipo.

Una referencia, en cambio, puede contener `null`, que indica que no referencia ningún objeto.

Cuando Java intenta convertir automáticamente una referencia `Integer` en un `int`, realiza una operación de unboxing.

Pero no puede extraer un valor primitivo de `null`.

Por tanto, se produce una `NullPointerException`.

Una posible solución sería comprobar previamente la referencia:

```java
Integer number = null;

if (number != null) {
    int result = number;
    IO.println(result);
} else {
    IO.println("No hay ningún valor disponible.");
}
```

---

## 15. Programa integrador: análisis de números

Escribe un programa que solicite al usuario un número entero mediante el teclado.

El programa deberá:

1. Convertir la entrada a un objeto `Integer`.
2. Mostrar el valor máximo y mínimo que puede representar un `int`.
3. Indicar si el número es positivo, negativo o cero.
4. Indicar si es par o impar.
5. Mostrar el valor convertido a `double`.
6. Comprobar si el número coincide con el valor máximo de `int`.

### Solución

```java
IO.print("Introduce un número entero: ");
Integer number = Integer.valueOf(IO.readln());

IO.println("Valor introducido: " + number);

IO.println("Valor mínimo de int: " + Integer.MIN_VALUE);
IO.println("Valor máximo de int: " + Integer.MAX_VALUE);

if (number > 0) {
    IO.println("El número es positivo.");
} else if (number < 0) {
    IO.println("El número es negativo.");
} else {
    IO.println("El número es cero.");
}

if (number % 2 == 0) {
    IO.println("El número es par.");
} else {
    IO.println("El número es impar.");
}

double decimalValue = number.doubleValue();

IO.println("Como double: " + decimalValue);

if (number.equals(Integer.MAX_VALUE)) {
    IO.println("Se ha introducido el valor máximo de int.");
}
```

### Explicación

Este ejercicio combina varios conceptos:

- `Integer.valueOf()` convierte la entrada en un objeto `Integer`.
- `Integer.MIN_VALUE` y `Integer.MAX_VALUE` son campos estáticos.
- Los operadores de comparación y aritméticos pueden utilizarse con objetos `Integer` gracias al unboxing automático.
- `doubleValue()` permite obtener el valor como `double`.
- `equals()` permite comparar el contenido de dos objetos envoltorio.

Observa que el programa utiliza tanto métodos y campos estáticos como métodos de instancia.

---

# Preguntas de comprensión

Estas preguntas pretenden comprobar que se han entendido los conceptos, no solamente que se sabe escribir el código.

## 1. Jerarquía de clases

¿Cuál de las siguientes afirmaciones es correcta?

a) `Integer` y `Character` heredan de `Number`.

b) `Number` hereda de `Integer`.

c) `Integer` y `Double` heredan de `Number`.

d) `Boolean` hereda de `Number`.

### Solución

**Respuesta correcta: c)**

`Integer` y `Double` son clases envoltorio numéricas y heredan de `Number`.

`Character` y `Boolean` heredan directamente de `Object`.

---

## 2. Métodos estáticos

¿Cuál de las siguientes instrucciones utiliza un método estático?

a) `number.intValue()`

b) `number.doubleValue()`

c) `Integer.parseInt("25")`

d) `number.equals(other)`

### Solución

**Respuesta correcta: c)**

`parseInt()` es un método estático de `Integer`, por lo que se invoca utilizando el nombre de la clase.

Los demás métodos se invocan sobre objetos.

---

## 3. Autoboxing

¿Qué sucede al ejecutar la siguiente instrucción?

```java
Integer number = 50;
```

a) Se produce un error porque no se puede asignar un `int` a un `Integer`.

b) Java realiza automáticamente un autoboxing.

c) Java realiza automáticamente un unboxing.

d) Se crea una referencia `null`.

### Solución

**Respuesta correcta: b)**

El literal `50` es de tipo `int`. Java lo convierte automáticamente en un objeto `Integer`.

Esta conversión se denomina autoboxing.

---

## 4. Comparación de objetos

¿Qué compara el operador `==` cuando se utiliza con dos referencias `Integer`?

a) Los valores numéricos.

b) El número de bits de cada objeto.

c) Las referencias, es decir, si apuntan al mismo objeto.

d) El tipo primitivo original.

### Solución

**Respuesta correcta: c)**

El operador `==` compara las referencias de los objetos.

Para comparar su contenido debemos utilizar `equals()`.

---

## 5. Null y unboxing

¿Qué sucede al ejecutar el siguiente código?

```java
Integer number = null;
IO.println(number + 10);
```

a) Muestra `10`.

b) Muestra `null10`.

c) Se produce una `NullPointerException`.

d) Se produce un error de compilación.

### Solución

**Respuesta correcta: c)**

El operador `+` necesita realizar una operación numérica. Para ello, Java intenta convertir automáticamente la referencia `Integer` en un `int`.

Como la referencia contiene `null`, el unboxing provoca una `NullPointerException`.