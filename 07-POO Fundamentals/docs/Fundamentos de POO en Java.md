# Tema 7. Fundamentos de programación orientada a objetos en Java

## 1. Introducción

Hasta ahora hemos escrito programas utilizando variables, expresiones y estructuras de control. También hemos utilizado métodos de algunas clases de Java, como los métodos de la clase `Math`.

Por ejemplo:

```java
double result = Math.sqrt(25);
double randomValue = Math.random();
```

En estos casos hemos invocado métodos escribiendo el nombre de la clase seguido de un punto y del nombre del método.

Sin embargo, Java permite trabajar también con objetos: elementos que se crean a partir de una clase y que disponen de sus propios datos y operaciones.

Para comprender esta forma de trabajar, vamos a introducir los conceptos fundamentales de la programación orientada a objetos (POO).

No vamos a estudiar todavía cómo diseñar nuestras propias clases, sino cómo utilizar objetos de clases que ya existen en Java.

Utilizaremos principalmente las clases `Random` y `LocalDate` como ejemplos.

## 2. Clases y objetos

### 2.1. ¿Qué es una clase?

Una clase es una definición que describe un tipo de objeto.

Podemos entenderla como una descripción de las características y operaciones que tendrán los objetos creados a partir de ella.

Por ejemplo, Java dispone de una clase llamada `Random`, que representa un generador de números pseudoaleatorios.

La clase `Random` define distintas operaciones para obtener números de diferentes tipos y rangos.

También dispone de una clase llamada `LocalDate`, que representa una fecha sin información de hora ni zona horaria.

### 2.2. ¿Qué es un objeto?

Un objeto es una instancia o ejemplar concreto de una clase.

Es decir, cuando creamos un objeto a partir de una clase, obtenemos un elemento concreto con el que podemos trabajar.

Por ejemplo:

```java
Random random = new Random();
```

En esta instrucción:

- `Random` es el nombre de la clase.
- `new Random()` crea un objeto de esa clase.
- `random` es una variable que almacena una referencia al objeto creado.

Podemos crear varios objetos de una misma clase:

```java
Random firstRandom = new Random();
Random secondRandom = new Random();
```

Hemos creado dos objetos diferentes, ambos pertenecientes a la clase `Random`.

Cada objeto mantiene su propio estado interno. En este caso, cada generador mantiene su propio estado para producir su secuencia de números.

También podemos crear objetos de tipo `LocalDate`:

```java
LocalDate today = LocalDate.now();
LocalDate birthday = LocalDate.of(2000, 5, 15);
```

En este caso hemos creado dos objetos que representan fechas diferentes.

### 2.3. Tipos primitivos y tipos de referencia

Hasta ahora hemos trabajado principalmente con tipos primitivos:

```java
int age = 25;
double height = 1.75;
boolean active = true;
```

Una variable de tipo primitivo almacena directamente un valor.

Sin embargo, las variables cuyo tipo es una clase almacenan una referencia a un objeto.

```java
Random random = new Random();
```

La variable `random` no contiene el objeto completo, sino una referencia que permite acceder a él.

Por tanto, podemos distinguir dos grandes categorías:

- **Tipos primitivos:** sus variables almacenan valores.
- **Tipos de referencia:** sus variables almacenan referencias a objetos.

Algunos ejemplos de tipos de referencia que encontraremos en Java son `Random`, `LocalDate`, `String` y los tipos array.

## 3. Campos y métodos

Las clases pueden definir campos y métodos.

- **Campos:** representan datos o características de los objetos o de la propia clase.
- **Métodos:** representan operaciones que podemos realizar utilizando esos datos.

Es importante distinguir entre los campos de instancia y los campos estáticos.

### 3.1. Campos de instancia

Los campos de instancia representan datos propios de cada objeto.

Cada objeto dispone de sus propios valores para estos campos.

Por ejemplo, la clase `Point` de Java representa un punto mediante sus coordenadas `x` e `y`.

```java
import java.awt.Point;

Point firstPoint = new Point(10, 20);
Point secondPoint = new Point(50, 80);
```

Cada objeto tiene sus propias coordenadas.

Podemos acceder a sus campos utilizando el operador punto:

```java
IO.println(firstPoint.x);
IO.println(firstPoint.y);

IO.println(secondPoint.x);
IO.println(secondPoint.y);
```

También podemos modificar estos campos:

```java
firstPoint.x = 100;
firstPoint.y = 200;
```

Al modificar las coordenadas de `firstPoint`, no estamos modificando las de `secondPoint`, porque cada objeto tiene sus propios campos de instancia.

La sintaxis general para acceder a un campo de instancia es:

```java
reference.fieldName;
```

### 3.2. Campos estáticos

Los campos estáticos pertenecen a la clase, no a cada uno de sus objetos.

Se accede a ellos mediante el nombre de la clase.

Por ejemplo, la clase `Math` dispone del campo estático `PI`:

```java
double circumference = 2 * Math.PI * 5;
```

No necesitamos crear ningún objeto de tipo `Math` para acceder a él.

Otro ejemplo es el campo `MAX_VALUE` de la clase `Integer`:

```java
int maximum = Integer.MAX_VALUE;
```

Este campo representa el mayor valor que puede almacenar una variable de tipo `int`.

La sintaxis general para acceder a un campo estático es:

```java
ClassName.fieldName;
```

### 3.3. Diferencias entre campos de instancia y estáticos

| Campos de instancia | Campos estáticos |
|---|---|
| Pertenecen a cada objeto. | Pertenecen a la clase. |
| Cada objeto tiene sus propios valores. | Existe un único campo compartido por la clase. |
| Se accede a ellos mediante una referencia. | Se accede a ellos mediante el nombre de la clase. |
| Ejemplo: `firstPoint.x` | Ejemplo: `Math.PI` |

### 3.4. Métodos de instancia

Los métodos de instancia son métodos definidos en una clase que se invocan sobre un objeto de esa clase (el receptor).

Al ejecutarse, pueden acceder a los campos de ese objeto y operar sobre ellos.

Por ejemplo, un objeto de tipo `Random` dispone de métodos que permiten generar números.

```java
Random random = new Random();

int number = random.nextInt(100);
double decimal = random.nextDouble();
boolean decision = random.nextBoolean();
```

En este ejemplo:

- `random` es una variable que contiene la referencia al objeto.
- `nextInt()`, `nextDouble()` y `nextBoolean()` son métodos de instancia de la clase `Random`.
- Los métodos se invocan utilizando la referencia al objeto, seguida de un punto y del nombre del método.

Para invocar un método de instancia utilizamos esta sintaxis:

```java
reference.methodName(arguments);
```

Por ejemplo:

```java
int number = random.nextInt(100);
```

Estamos invocando el método `nextInt()` del objeto al que hace referencia la variable `random`.

El método recibe un argumento: `100`.

Este argumento indica el límite superior exclusivo del intervalo de valores que puede generar el método.

Por tanto, el resultado será un entero comprendido entre 0 (incluido) y 100 (excluido).

### 3.5. Métodos con parámetros y valores de retorno

Los métodos pueden recibir información mediante parámetros y devolver un resultado.

Por ejemplo:

```java
int number = random.nextInt(100);
```

En esta llamada:

- `100` es el argumento que proporcionamos al método.
- El método utiliza ese argumento para determinar el rango de valores.
- El método devuelve un valor de tipo `int`.
- El resultado se almacena en la variable `number`.

También podemos utilizar métodos que no necesitan argumentos:

```java
double value = random.nextDouble();
boolean decision = random.nextBoolean();
```

El método `nextDouble()` devuelve un número decimal comprendido entre 0.0 (incluido) y 1.0 (excluido).

El método `nextBoolean()` devuelve un valor `true` o `false`.

## 4. Métodos estáticos y métodos de instancia

En Java encontramos dos formas de invocar métodos: mediante la propia clase o mediante un objeto.

### 4.1. Métodos estáticos

Un método estático pertenece a la clase y puede invocarse directamente utilizando su nombre.

Por ejemplo, ya conocemos el método `random()` de la clase `Math`:

```java
double value = Math.random();
```

No necesitamos crear ningún objeto de tipo `Math` para utilizarlo.

La sintaxis general es:

```java
ClassName.methodName(arguments);
```

Otros ejemplos que ya conocemos son:

```java
double result = Math.sqrt(25);

IO.println("Hola");
```

Tanto `Math.sqrt()` como `IO.println()` se invocan directamente sobre sus respectivas clases.

### 4.2. Métodos de instancia

Los métodos de instancia son métodos definidos en una clase que se invocan sobre un objeto de esa clase.

Para invocarlos necesitamos disponer de una referencia al objeto:

```java
Random random = new Random();

double value = random.nextDouble();
```

La sintaxis general es:

```java
reference.methodName(arguments);
```

### 4.3. Comparación entre Math.random() y Random

La generación de números aleatorios nos permite comparar muy bien ambos tipos de métodos.

**Primera alternativa: Math.random()**

```java
double value = Math.random();

IO.println(value);
```

El método `random()` de la clase `Math`:

- Es un método estático.
- Se invoca directamente sobre la clase.
- No necesitamos crear ningún objeto.
- Devuelve un `double` comprendido entre 0.0 (incluido) y 1.0 (excluido).

**Segunda alternativa: la clase Random**

```java
Random random = new Random();

double value = random.nextDouble();

IO.println(value);
```

En este caso:

- `Random` es una clase.
- `new Random()` crea un objeto.
- `random` almacena una referencia a ese objeto.
- `nextDouble()` es un método de instancia.
- Devuelve un `double` comprendido entre 0.0 (incluido) y 1.0 (excluido).

**Comparación:**

| Característica | Math.random() | Random |
|---|---|---|
| Elemento utilizado | Método de Math | Objeto de Random |
| Tipo de método | Estático | De instancia |
| ¿Necesita crear un objeto? | No | Sí |
| Invocación | Math.random() | random.nextDouble() |
| Resultado | double | Distintos tipos posibles |

Una ventaja de `Random` es que proporciona métodos para generar diferentes tipos de valores:

```java
Random random = new Random();

int number = random.nextInt(100);
double decimal = random.nextDouble();
boolean decision = random.nextBoolean();
```

En cambio, `Math.random()` siempre devuelve un `double`.

**Idea fundamental:**

- Un método estático se invoca utilizando el nombre de la clase.
- Un método de instancia se invoca utilizando una referencia a un objeto.

## 5. Constructores y creación de objetos

Para crear un objeto utilizamos el operador `new`, seguido de una llamada a un constructor.

Un constructor es un elemento especial de una clase que se utiliza para crear e inicializar sus objetos.

Por ejemplo:

```java
Random random = new Random();
```

En esta instrucción:

- `new` solicita la creación de un objeto.
- `Random()` es una llamada al constructor de la clase.
- La referencia al objeto creado se almacena en `random`.

### 5.1. Constructores con argumentos

Algunas clases disponen de varios constructores que permiten inicializar sus objetos de diferentes maneras.

La clase `Random`, por ejemplo, permite indicar una semilla:

```java
Random random = new Random(12345);
```

La semilla es un valor inicial utilizado para determinar la secuencia de números pseudoaleatorios que generará el objeto.

Si creamos otro objeto utilizando la misma semilla, obtendremos la misma secuencia de valores, siempre que se realicen las mismas llamadas en el mismo orden.

Esto resulta útil cuando queremos reproducir una secuencia durante las pruebas de un programa.

También podemos crear objetos `LocalDate` utilizando su método estático `of()`:

```java
LocalDate birthday = LocalDate.of(2000, 5, 15);
```

En este caso, `of()` recibe tres argumentos: el año, el mes y el día.

Es importante observar que `of()` no es un constructor. Es un método estático que devuelve un objeto `LocalDate`.

### 5.2. Constructor frente a método

Es importante no confundir un constructor con un método.

| Constructor | Método |
|---|---|
| Se utiliza para crear e inicializar objetos. | Se utiliza para realizar una operación. |
| Se invoca mediante `new`. | Se invoca mediante una referencia o una clase, según sea de instancia o estático. |
| Tiene el mismo nombre que la clase. | Tiene su propio nombre. |
| No declara tipo de retorno. | Declara un tipo de retorno o `void`. |

Por ejemplo:

```java
Random random = new Random();       // Constructor

int number = random.nextInt(100);   // Método de instancia

LocalDate date = LocalDate.of(2026, 12, 5); // Método estático
```

El constructor crea el objeto y los métodos permiten realizar operaciones o solicitar información.

## 6. La clase LocalDate: trabajar con fechas

La clase `LocalDate` pertenece al paquete `java.time` y permite representar fechas sin información de hora.

Es un buen ejemplo para conocer otras posibilidades de los objetos y de sus métodos.

### 6.1. Obtener la fecha actual

Podemos obtener la fecha actual mediante el método estático `now()`:

```java
LocalDate today = LocalDate.now();
```

En esta instrucción:

- `LocalDate` es la clase.
- `now()` es un método estático.
- El método devuelve un objeto de tipo `LocalDate`.
- `today` almacena una referencia a ese objeto.

### 6.2. Obtener información de una fecha

Los objetos `LocalDate` proporcionan métodos de instancia para consultar sus componentes:

```java
LocalDate today = LocalDate.now();

int year = today.getYear();
int month = today.getMonthValue();
int day = today.getDayOfMonth();

IO.println("Año: " + year);
IO.println("Mes: " + month);
IO.println("Día: " + day);
```

En este ejemplo:

- `getYear()` devuelve el año.
- `getMonthValue()` devuelve el mes como un número del 1 al 12.
- `getDayOfMonth()` devuelve el día del mes.

Observa que los métodos se invocan sobre el objeto `today` y devuelven valores de tipo `int`.

### 6.3. Métodos que devuelven objetos

Un método no tiene por qué devolver un valor primitivo. También puede devolver una referencia a otro objeto.

Por ejemplo, `LocalDate` dispone de métodos para calcular otras fechas:

```java
LocalDate today = LocalDate.now();

LocalDate tomorrow = today.plusDays(1);
LocalDate nextWeek = today.plusWeeks(1);
LocalDate nextMonth = today.plusMonths(1);
```

En estos casos:

- `plusDays()` devuelve un objeto `LocalDate` que representa una fecha posterior.
- `plusWeeks()` devuelve un objeto `LocalDate` desplazado un determinado número de semanas.
- `plusMonths()` devuelve un objeto `LocalDate` desplazado un determinado número de meses.

Esto permite observar que un método puede devolver objetos que posteriormente podemos utilizar para realizar nuevas operaciones.

### 6.4. Objetos inmutables

La clase `LocalDate` es inmutable.

Esto significa que una vez creado un objeto `LocalDate`, su fecha no puede modificarse.

Por ejemplo:

```java
LocalDate today = LocalDate.now();

LocalDate tomorrow = today.plusDays(1);
```

La llamada a `plusDays(1)` no modifica el objeto `today`.

En su lugar, devuelve otro objeto que representa el día siguiente.

Por tanto, `today` sigue representando la fecha original y `tomorrow` hace referencia a un objeto diferente.

Esta característica de `LocalDate` será especialmente interesante cuando estudiemos la clase `String`, cuyos objetos también son inmutables.

## 7. Referencias y objetos

Como hemos visto, una variable de tipo referencia no almacena directamente el objeto, sino una referencia que permite acceder a él.

Esto tiene algunas consecuencias importantes.

### 7.1. Dos variables pueden referirse al mismo objeto

Podemos asignar una referencia a otra variable:

```java
Random first = new Random();

Random second = first;
```

En este caso no hemos creado dos objetos.

Las dos variables contienen una referencia al mismo objeto.

Por tanto, si utilizamos cualquiera de ellas, estaremos trabajando con el mismo generador:

```java
int firstNumber = first.nextInt(100);
int secondNumber = second.nextInt(100);
```

Las dos llamadas avanzan el estado interno del mismo generador.

La asignación:

```java
Random second = first;
```

no duplica el objeto. Simplemente copia la referencia.

### 7.2. La referencia null

Una variable de tipo referencia también puede contener el valor especial `null`.

Este valor indica que la variable no está haciendo referencia a ningún objeto.

Por ejemplo:

```java
Random random = null;
```

Si intentamos invocar un método utilizando esa referencia:

```java
random.nextInt(100);
```

El programa producirá una excepción de tipo `NullPointerException`.

Por tanto, antes de utilizar una referencia debemos asegurarnos de que apunta a un objeto.

Podemos comprobarlo así:

```java
if (random != null) {
    int number = random.nextInt(100);
}
```

## 8. Clases y biblioteca estándar de Java

Java proporciona una gran cantidad de clases que podemos utilizar directamente en nuestros programas.

Estas clases forman parte de la biblioteca estándar de Java.

Algunas de las que hemos utilizado o conocido son:

| Clase | Utilidad |
|---|---|
| `Math` | Operaciones matemáticas. |
| `Random` | Generación de números pseudoaleatorios. |
| `LocalDate` | Representación y operaciones con fechas. |
| `String` | Representación de cadenas de caracteres. |
| `IO` | Operaciones de entrada y salida. |

Las clases están organizadas en paquetes.

Por ejemplo:

- `Math` pertenece al paquete `java.lang`.
- `String` pertenece al paquete `java.lang`.
- `Random` pertenece al paquete `java.util`.
- `LocalDate` pertenece al paquete `java.time`.

### 8.1. La sentencia import

Para utilizar una clase que pertenece a otro paquete podemos importar su nombre mediante `import`.

Por ejemplo:

```java
import java.util.Random;
import java.time.LocalDate;
```

Una vez importadas, podemos utilizar sus nombres sencillos:

```java
Random random = new Random();

LocalDate today = LocalDate.now();
```

También podríamos utilizar sus nombres completos sin necesidad de importarlas:

```java
java.util.Random random = new java.util.Random();

java.time.LocalDate today = java.time.LocalDate.now();
```

Las clases del paquete `java.lang`, como `Math` y `String`, se encuentran disponibles automáticamente. No necesitamos importarlas.

## 9. Consulta de la documentación de Java

La biblioteca estándar de Java contiene muchas clases y métodos. No es necesario memorizar todos ellos.

Es importante aprender a consultar su documentación para descubrir qué operaciones ofrece cada clase y cómo utilizarlas.

La documentación oficial de Java se encuentra en:

https://docs.oracle.com/en/java/javase/26/docs/api/

Por ejemplo, si consultamos la documentación de `Random` o `LocalDate`, podemos encontrar:

- Los constructores disponibles.
- Los métodos que proporciona.
- Los campos que define.
- Los parámetros que recibe cada método.
- El tipo de dato que devuelve.
- Una descripción de su funcionamiento.

También podemos utilizar las herramientas de navegación y documentación de nuestro IDE para consultar esta información directamente desde el código.

Aprender a localizar y comprender la documentación de una clase es una habilidad fundamental para trabajar con las bibliotecas de Java.

---

# Resumen

Los conceptos fundamentales que debemos recordar son:

1. Una **clase** define un tipo de objeto.
2. Un **objeto** es una instancia de una clase.
3. Una variable de tipo referencia almacena una referencia a un objeto.
4. Los **campos de instancia** contienen datos propios de cada objeto.
5. Los **campos estáticos** pertenecen a la clase y son compartidos por sus instancias.
6. Los **métodos de instancia** se invocan sobre un objeto y pueden acceder a los campos de esa instancia.
7. Los **métodos estáticos** se invocan directamente utilizando el nombre de la clase.
8. Un **constructor** permite crear e inicializar un objeto.
9. El operador `new` se utiliza para crear objetos.
10. Un método puede devolver un valor primitivo o una referencia a otro objeto.
11. El valor `null` representa una referencia que no apunta a ningún objeto.
12. Java proporciona una biblioteca estándar organizada en paquetes.
13. La documentación oficial permite consultar las clases, sus campos, sus constructores y sus métodos.

## Ejemplo final

El siguiente programa reúne varios de los conceptos estudiados:

```java
import java.util.Random;
import java.time.LocalDate;

Random random = new Random();

int number = random.nextInt(100);

double result = Math.sqrt(number);

LocalDate today = LocalDate.now();
LocalDate tomorrow = today.plusDays(1);

IO.println("Número generado: " + number);
IO.println("Raíz cuadrada: " + result);

IO.println("Hoy: " + today);
IO.println("Mañana: " + tomorrow);

IO.println("Valor de PI: " + Math.PI);
```

En este programa:

- Utilizamos `Random` y `LocalDate`, clases de la biblioteca estándar.
- Creamos un objeto `Random` mediante `new Random()`.
- Obtenemos la fecha actual mediante el método estático `LocalDate.now()`.
- Almacenamos referencias a los objetos en las variables `random`, `today` y `tomorrow`.
- Invocamos el método de instancia `nextInt(100)`.
- Invocamos el método estático `sqrt()` de la clase `Math`.
- Invocamos el método de instancia `plusDays(1)`, que devuelve otro objeto `LocalDate`.
- Accedemos al campo estático `PI` de la clase `Math`.
- Mostramos los resultados mediante `IO.println()`.

Observa que en un mismo programa podemos utilizar campos y métodos, tanto estáticos como de instancia, además de crear objetos y utilizar las referencias que los identifican.