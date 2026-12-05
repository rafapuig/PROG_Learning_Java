# Tema 8: Clases envoltorio (Wrapper Classes)

## 1. Introducción

En Java existen ocho tipos primitivos que permiten almacenar valores simples:

- `byte`
- `short`
- `int`
- `long`
- `float`
- `double`
- `char`
- `boolean`

Estos tipos no son clases y sus variables almacenan directamente los valores.

Sin embargo, Java también proporciona clases que representan estos tipos primitivos mediante objetos. Se denominan **clases envoltorio** (*Wrapper Classes*).

| Tipo primitivo | Clase envoltorio |
|---|---|
| `byte` | `Byte` |
| `short` | `Short` |
| `int` | `Integer` |
| `long` | `Long` |
| `float` | `Float` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |

Por ejemplo, `Integer` es la clase envoltorio correspondiente al tipo primitivo `int`.

```java
int number = 25;

Integer object = 25;
```

En el primer caso, `number` es una variable de tipo primitivo que almacena directamente el valor `25`.

En el segundo caso, `object` es una variable de referencia que permite trabajar con un objeto de la clase `Integer`.

Las clases envoltorio permiten utilizar valores primitivos en contextos donde se necesitan objetos y proporcionan métodos y constantes que facilitan el trabajo con ellos.

---

## 2. Una introducción a la herencia

Antes de estudiar las clases envoltorio numéricas, necesitamos conocer un concepto básico de programación orientada a objetos: la **herencia**.

### 2.1. Concepto de herencia

La herencia permite definir una clase a partir de otra clase.

La clase original se denomina **superclase**, mientras que la clase que hereda de ella se denomina **subclase**.

Una subclase recibe los miembros heredables de su superclase y puede incorporar sus propios miembros.

En Java, la relación de herencia se establece mediante la palabra clave `extends`.

Por ejemplo:

```java
class Animal {
    void eat() {
        IO.println("El animal está comiendo.");
    }
}

class Dog extends Animal {
    void bark() {
        IO.println("Guau.");
    }
}
```

La clase `Dog` hereda de `Animal`.

Por tanto, los objetos de la clase `Dog` pueden utilizar tanto el método `bark()`, definido en su propia clase, como el método `eat()`, heredado de `Animal`.

No es necesario crear una copia del método `eat()` dentro de `Dog`.

En esta unidad no vamos a desarrollar nuestras propias jerarquías de herencia. Nos basta con comprender que una clase puede heredar características de otra y utilizar los métodos heredados.

### 2.2. Clases abstractas

Una clase puede declararse como `abstract`.

Una clase abstracta no permite crear objetos directamente mediante `new`.

Por ejemplo, no podemos hacer lo siguiente:

```java
Number number = new Number(); // Error
```

Sin embargo, sí podemos utilizar una clase abstracta como tipo de una variable de referencia:

```java
Number number;
```

Esto es posible porque una variable de referencia puede utilizar como tipo una clase abstracta, aunque no podamos crear directamente objetos de esa clase.

Más adelante veremos que las clases envoltorio numéricas heredan de `Number`.

---

## 3. La clase Number

Java proporciona la clase abstracta `Number`, que constituye la superclase de las clases envoltorio numéricas.

Su jerarquía es la siguiente:

```text
Object
   |
   +-- Number (abstract)
          |
          +-- Byte
          +-- Short
          +-- Integer
          +-- Long
          +-- Float
          +-- Double
```

Las clases `Character` y `Boolean` también son clases envoltorio, pero no heredan de `Number`. Heredan directamente de `Object`.

### 3.1. Métodos de Number

La clase `Number` proporciona métodos que permiten obtener el valor numérico de un objeto en diferentes tipos primitivos.

Los principales son:

| Método | Valor devuelto |
|---|---|
| `byteValue()` | `byte` |
| `shortValue()` | `short` |
| `intValue()` | `int` |
| `longValue()` | `long` |
| `floatValue()` | `float` |
| `doubleValue()` | `double` |

Estos métodos son heredados por las seis clases envoltorio numéricas.

Por ejemplo:

```java
Integer number = 25;

int integerValue = number.intValue();
double decimalValue = number.doubleValue();

IO.println(integerValue);
IO.println(decimalValue);
```

El método `intValue()` devuelve el valor como un `int`, mientras que `doubleValue()` lo devuelve como un `double`.

Podemos utilizar estos métodos con cualquiera de las clases envoltorio numéricas.

Por ejemplo:

```java
Double number = 25.75;

int integerValue = number.intValue();
long longValue = number.longValue();

IO.println(integerValue);
IO.println(longValue);
```

Hay que tener en cuenta que cuando se convierte un valor decimal a un tipo entero se pierde la parte decimal. No se realiza un redondeo.

### 3.2. Utilización de Number como tipo de referencia

Aunque no podemos crear directamente objetos `Number`, podemos utilizarlo como tipo de una variable que haga referencia a un objeto de alguna de sus subclases.

Por ejemplo:

```java
Number first = 25;
Number second = 12.5;

IO.println(first.intValue());
IO.println(second.doubleValue());
```

En el primer caso, el objeto es de la clase `Integer`.

En el segundo caso, el objeto es de la clase `Double`.

Ambas clases heredan de `Number`, por lo que podemos utilizar sus métodos comunes.

---

## 4. Las clases envoltorio

Vamos a estudiar las ocho clases envoltorio y las operaciones más habituales que proporcionan.

### 4.1. Clases envoltorio numéricas

Las seis clases envoltorio numéricas son:

- `Byte`
- `Short`
- `Integer`
- `Long`
- `Float`
- `Double`

Todas heredan de `Number`.

Además de los métodos heredados, cada una proporciona métodos y constantes propios.

#### Integer

La clase `Integer` representa valores del tipo primitivo `int`.

```java
Integer number = 25;

IO.println(number);
IO.println(number.intValue());
IO.println(number.doubleValue());
```

Algunas de sus constantes más importantes son:

| Constante | Significado |
|---|---|
| `Integer.MIN_VALUE` | Valor mínimo de un `int`. |
| `Integer.MAX_VALUE` | Valor máximo de un `int`. |
| `Integer.SIZE` | Número de bits utilizados para representar un `int`. |
| `Integer.BYTES` | Número de bytes utilizados para representar un `int`. |

Podemos consultar estas constantes sin crear ningún objeto:

```java
IO.println(Integer.MIN_VALUE);
IO.println(Integer.MAX_VALUE);
IO.println(Integer.SIZE);
IO.println(Integer.BYTES);
```

Estas constantes son campos estáticos de la clase.

#### Long

La clase `Long` representa valores del tipo primitivo `long`.

Sus constantes y métodos son similares a los de `Integer`.

```java
IO.println(Long.MIN_VALUE);
IO.println(Long.MAX_VALUE);
IO.println(Long.SIZE);
```

#### Double

La clase `Double` representa valores del tipo primitivo `double`.

Además de los métodos heredados de `Number`, proporciona constantes relacionadas con los valores especiales de punto flotante.

| Constante | Significado |
|---|---|
| `Double.MIN_VALUE` | Menor valor positivo distinto de cero representable. |
| `Double.MAX_VALUE` | Mayor valor positivo finito representable. |
| `Double.POSITIVE_INFINITY` | Infinito positivo. |
| `Double.NEGATIVE_INFINITY` | Infinito negativo. |
| `Double.NaN` | Valor que representa un resultado no numérico. |

Por ejemplo:

```java
double result = 0.0 / 0.0;

IO.println(Double.isNaN(result));
IO.println(Double.isFinite(result));
```

La clase `Double` proporciona también métodos estáticos para comprobar determinadas propiedades de los valores.

#### Float, Short y Byte

Las clases `Float`, `Short` y `Byte` siguen el mismo planteamiento.

Cada una representa su correspondiente tipo primitivo y proporciona constantes y métodos relacionados con él.

Por ejemplo:

```java
IO.println(Float.MAX_VALUE);
IO.println(Short.MAX_VALUE);
IO.println(Byte.MAX_VALUE);
```

### 4.2. Character

La clase `Character` representa valores del tipo primitivo `char`.

A diferencia de las clases numéricas, no hereda de `Number`.

Proporciona numerosos métodos estáticos para consultar las características de los caracteres.

Por ejemplo:

```java
char character = 'A';

IO.println(Character.isLetter(character));
IO.println(Character.isDigit(character));
IO.println(Character.isUpperCase(character));
IO.println(Character.toLowerCase(character));
```

Algunos métodos importantes son:

| Método | Función |
|---|---|
| `isLetter(char)` | Comprueba si es una letra. |
| `isDigit(char)` | Comprueba si es un dígito. |
| `isLetterOrDigit(char)` | Comprueba si es una letra o un dígito. |
| `isUpperCase(char)` | Comprueba si es una letra mayúscula. |
| `isLowerCase(char)` | Comprueba si es una letra minúscula. |
| `toUpperCase(char)` | Devuelve el carácter en mayúsculas. |
| `toLowerCase(char)` | Devuelve el carácter en minúsculas. |
| `isWhitespace(char)` | Comprueba si es un carácter de espacio en blanco. |

Por ejemplo, podemos comprobar si un carácter es una letra y convertirlo a mayúsculas:

```java
char character = 'a';

if (Character.isLetter(character)) {
    character = Character.toUpperCase(character);
}

IO.println(character);
```

### 4.3. Boolean

La clase `Boolean` representa valores del tipo primitivo `boolean`.

Permite trabajar con valores `true` y `false` como objetos.

```java
Boolean active = true;

IO.println(active);
IO.println(active.booleanValue());
```

Algunos métodos estáticos de esta clase son:

| Método | Función |
|---|---|
| `parseBoolean(String)` | Convierte una cadena en un valor primitivo `boolean`. |
| `valueOf(boolean)` | Obtiene un objeto `Boolean` a partir de un booleano. |
| `valueOf(String)` | Obtiene un objeto `Boolean` a partir de una cadena. |

Por ejemplo:

```java
boolean active = Boolean.parseBoolean("true");

IO.println(active);
```

La conversión mediante `parseBoolean()` devuelve `true` si la cadena representa el texto `"true"`, sin distinguir entre mayúsculas y minúsculas. Para otros valores devuelve `false`.

---

## 5. Creación de objetos y métodos estáticos

Las clases envoltorio son clases y, por tanto, permiten trabajar con objetos.

Sin embargo, no debemos utilizar sus constructores para crear objetos.

Por ejemplo, las siguientes instrucciones no son recomendables:

```java
Integer number = new Integer(25);
Double decimal = new Double(12.5);
```

Los constructores de las clases envoltorio están obsoletos y su utilización está desaconsejada.

En su lugar, podemos utilizar la conversión automática que estudiaremos más adelante o los métodos estáticos `valueOf()`.

### 5.1. Métodos valueOf()

Las clases envoltorio proporcionan métodos estáticos `valueOf()` que permiten obtener objetos a partir de valores primitivos o de cadenas.

Por ejemplo:

```java
Integer number = Integer.valueOf(25);
Double decimal = Double.valueOf(12.5);
Boolean active = Boolean.valueOf(true);
```

También podemos obtener objetos a partir de cadenas:

```java
Integer number = Integer.valueOf("125");
Double decimal = Double.valueOf("12.5");
Boolean active = Boolean.valueOf("true");
```

Estos métodos son estáticos, por lo que se invocan utilizando el nombre de la clase.

### 5.2. Métodos parseXxx()

Las clases envoltorio numéricas proporcionan métodos estáticos que permiten convertir cadenas en valores de tipos primitivos.

Los más habituales son:

| Método | Tipo devuelto |
|---|---|
| `Byte.parseByte()` | `byte` |
| `Short.parseShort()` | `short` |
| `Integer.parseInt()` | `int` |
| `Long.parseLong()` | `long` |
| `Float.parseFloat()` | `float` |
| `Double.parseDouble()` | `double` |
| `Boolean.parseBoolean()` | `boolean` |

Por ejemplo:

```java
String text = "125";

int number = Integer.parseInt(text);

IO.println(number * 2);
```

El método `Integer.parseInt()` convierte la cadena `"125"` en el valor primitivo `125`.

También podemos utilizarlo para obtener números decimales:

```java
String text = "12.5";

double number = Double.parseDouble(text);

IO.println(number * 2);
```

Es importante distinguir entre `parseInt()` y `valueOf()`:

```java
int first = Integer.parseInt("125");

Integer second = Integer.valueOf("125");
```

El primero devuelve un valor primitivo `int`, mientras que el segundo devuelve un objeto `Integer`.

### 5.3. Conversión a otras bases numéricas

La clase `Integer` proporciona métodos para trabajar con números representados en diferentes bases.

Por ejemplo:

```java
int number = 255;

IO.println(Integer.toBinaryString(number));
IO.println(Integer.toOctalString(number));
IO.println(Integer.toHexString(number));
```

Estos métodos devuelven cadenas que representan el número en base 2, base 8 y base 16, respectivamente.

También podemos convertir una cadena que contiene un número en una base determinada:

```java
int binary = Integer.parseInt("11111111", 2);
int hexadecimal = Integer.parseInt("FF", 16);

IO.println(binary);
IO.println(hexadecimal);
```

El segundo argumento indica la base en la que está representado el número.

---

## 6. Autoboxing y unboxing

Hasta ahora hemos visto que los tipos primitivos y sus clases envoltorio son tipos diferentes.

Por ejemplo:

```java
int number = 25;
Integer object = Integer.valueOf(number);
```

Podemos obtener un objeto `Integer` a partir de un valor `int` mediante `valueOf()`.

Sin embargo, Java permite realizar esta conversión automáticamente.

Este mecanismo se denomina **autoboxing**.

### 6.1. Autoboxing

El autoboxing es la conversión automática de un tipo primitivo en el objeto correspondiente de su clase envoltorio.

Por ejemplo:

```java
int number = 25;

Integer object = number;
```

Java realiza automáticamente la conversión necesaria.

Conceptualmente, es equivalente a:

```java
int number = 25;

Integer object = Integer.valueOf(number);
```

El autoboxing también funciona con otros tipos primitivos:

```java
Integer integer = 25;
Double decimal = 12.5;
Character character = 'A';
Boolean active = true;
```

### 6.2. Unboxing

El unboxing es la conversión automática de un objeto envoltorio en el correspondiente tipo primitivo.

Por ejemplo:

```java
Integer object = 25;

int number = object;
```

Java obtiene automáticamente el valor primitivo almacenado en el objeto.

Conceptualmente, equivale a:

```java
Integer object = 25;

int number = object.intValue();
```

También podemos realizar unboxing con los demás tipos envoltorio:

```java
Double decimal = 12.5;
double value = decimal;

Character character = 'A';
char letter = character;

Boolean active = true;
boolean enabled = active;
```

### 6.3. Autoboxing y unboxing en expresiones

Estas conversiones automáticas también pueden producirse al utilizar operadores y expresiones.

Por ejemplo:

```java
Integer first = 10;
Integer second = 20;

int result = first + second;

IO.println(result);
```

Para realizar la suma, Java obtiene los valores primitivos de los objetos mediante unboxing.

El resultado de la operación es un `int`.

Si posteriormente asignamos el resultado a un `Integer`, se producirá autoboxing:

```java
Integer first = 10;
Integer second = 20;

Integer result = first + second;
```

En este caso, el resultado de la suma se convierte automáticamente en un objeto `Integer`.

### 6.4. Cuidado con null

Una variable de tipo envoltorio es una referencia y, por tanto, puede contener `null`.

Sin embargo, una variable de tipo primitivo no puede contener `null`.

```java
Integer number = null;
```

Esta declaración es válida.

Pero si intentamos realizar un unboxing de esa referencia, se producirá una excepción `NullPointerException`.

```java
Integer number = null;

int value = number; // NullPointerException
```

Esto sucede porque Java necesita obtener el valor primitivo de un objeto que no existe.

Por tanto, debemos tener cuidado cuando utilizamos variables envoltorio que pueden contener `null`.

---

## 7. Comparación de objetos envoltorio

Cuando trabajamos con tipos primitivos, podemos utilizar el operador `==` para comparar sus valores.

Por ejemplo:

```java
int first = 25;
int second = 25;

IO.println(first == second);
```

El resultado será `true`, porque ambos valores son iguales.

Sin embargo, cuando trabajamos con objetos envoltorio debemos distinguir entre comparar referencias y comparar valores.

### 7.1. El operador ==

Cuando utilizamos `==` con referencias a objetos, se comprueba si ambas referencias apuntan al mismo objeto.

Por ejemplo:

```java
Integer first = new Integer(1000);
Integer second = new Integer(1000);

IO.println(first == second);
```

Este ejemplo ilustra la comparación de referencias, aunque no debemos utilizar los constructores de `Integer` en nuestros programas habituales.

Las dos variables hacen referencia a objetos diferentes, por lo que el resultado es `false`.

### 7.2. El método equals()

Para comparar el contenido de dos objetos envoltorio debemos utilizar el método `equals()`.

```java
Integer first = 1000;
Integer second = 1000;

IO.println(first.equals(second));
```

El resultado será `true`, porque ambos objetos representan el mismo valor.

Por tanto:

- `==` compara referencias cuando se utiliza con objetos.
- `equals()` permite comparar el contenido de los objetos envoltorio.

### 7.3. Cuidado con el caché de Integer

Java mantiene un conjunto de objetos `Integer` reutilizables para determinados valores, normalmente entre -128 y 127.

Esto significa que algunas conversiones automáticas pueden utilizar referencias al mismo objeto.

Por ejemplo:

```java
Integer first = 100;
Integer second = 100;

IO.println(first == second);
```

En este caso, el resultado habitual y garantizado por la especificación para este rango es `true`.

Sin embargo:

```java
Integer first = 1000;
Integer second = 1000;

IO.println(first == second);
```

No debemos asumir que el resultado será `true`.

La comparación correcta del contenido debe realizarse mediante `equals()`.

**Regla práctica:** cuando queramos comparar el valor representado por dos objetos envoltorio, utilizaremos `equals()` y no `==`.

---

## 8. Conversión entre tipos numéricos

Las clases envoltorio permiten convertir valores entre diferentes tipos numéricos.

Podemos utilizar los métodos heredados de `Number` para obtener el valor de un objeto en otro tipo primitivo.

Por ejemplo:

```java
Integer number = 25;

double decimal = number.doubleValue();
float floating = number.floatValue();
long longValue = number.longValue();

IO.println(decimal);
IO.println(floating);
IO.println(longValue);
```

También podemos utilizar los métodos estáticos `valueOf()` para obtener objetos de diferentes clases envoltorio.

```java
Integer number = 25;

Double decimal = Double.valueOf(number.doubleValue());

IO.println(decimal);
```

Debemos recordar que algunas conversiones pueden provocar pérdida de información.

Por ejemplo:

```java
Double decimal = 12.75;

int number = decimal.intValue();

IO.println(number);
```

El resultado será `12`, ya que se descarta la parte decimal.

---

## 9. Resumen

Las clases envoltorio permiten representar mediante objetos los valores de los tipos primitivos.

| Concepto | Descripción |
|---|---|
| Wrapper Class | Clase que representa un tipo primitivo mediante un objeto. |
| `Number` | Superclase abstracta de las clases envoltorio numéricas. |
| `valueOf()` | Método estático que permite obtener un objeto envoltorio. |
| `parseXxx()` | Método estático que convierte una cadena en un valor primitivo. |
| Autoboxing | Conversión automática de un primitivo a su envoltorio. |
| Unboxing | Conversión automática de un envoltorio a su primitivo. |
| `equals()` | Método utilizado para comparar el contenido de objetos. |
| `==` | Compara valores primitivos o referencias a objetos. |

### Métodos y campos que debemos recordar

| Clase | Ejemplos |
|---|---|
| `Integer` | `parseInt()`, `valueOf()`, `MAX_VALUE`, `MIN_VALUE` |
| `Long` | `parseLong()`, `valueOf()`, `MAX_VALUE` |
| `Double` | `parseDouble()`, `valueOf()`, `MAX_VALUE`, `NaN`, `isFinite()` |
| `Float` | `parseFloat()`, `valueOf()`, `MAX_VALUE` |
| `Character` | `isLetter()`, `isDigit()`, `toUpperCase()` |
| `Boolean` | `parseBoolean()`, `valueOf()` |
| `Number` | `intValue()`, `longValue()`, `floatValue()`, `doubleValue()` |

### Ideas fundamentales

1. Cada tipo primitivo tiene una clase envoltorio correspondiente.
2. Las seis clases envoltorio numéricas heredan de `Number`.
3. `Character` y `Boolean` no heredan de `Number`.
4. Las clases envoltorio permiten utilizar métodos y campos estáticos.
5. Los métodos `parseXxx()` permiten convertir cadenas en valores primitivos.
6. Los métodos `valueOf()` permiten obtener objetos envoltorio.
7. El autoboxing y el unboxing realizan conversiones automáticas.
8. Las referencias envoltorio pueden contener `null`.
9. Para comparar el contenido de dos objetos envoltorio debemos utilizar `equals()`.

---

## 10. Ejemplo integrador

El siguiente programa combina varios de los conceptos estudiados:

```java
// Conversión de una cadena a un entero
String text = "125";

int number = Integer.parseInt(text);

// Autoboxing
Integer object = number;

// Utilización de constantes
IO.println("Valor máximo de Integer: " + Integer.MAX_VALUE);

// Utilización de métodos de Number
double decimal = object.doubleValue();

// Conversión a otra clase envoltorio
Double result = Double.valueOf(decimal / 2);

// Unboxing
double value = result;

IO.println("Valor original: " + number);
IO.println("Valor decimal: " + value);

// Comparación de objetos
Integer first = 1000;
Integer second = 1000;

IO.println("¿Son el mismo objeto? " + (first == second));
IO.println("¿Tienen el mismo valor? " + first.equals(second));
```

En este ejemplo podemos observar cómo las clases envoltorio permiten trabajar con valores primitivos y objetos, realizar conversiones, utilizar métodos heredados y acceder a constantes de clase.