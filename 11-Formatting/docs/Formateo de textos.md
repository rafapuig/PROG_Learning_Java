# Tema 11. Tratamiento de textos II: Formateo de textos en Java

## 1. Introducción

Java proporciona diferentes mecanismos para construir y dar formato a cadenas de texto.

Los más importantes son:

- Concatenación mediante el operador `+`.
- Formateo mediante `String.format()`.
- Formateo mediante `Formatter`.
- Construcción y modificación de cadenas mediante `StringBuilder`.

Cada mecanismo tiene una finalidad diferente:

- `String.format()` permite crear cadenas aplicando especificadores de formato.
- `Formatter` permite escribir texto formateado en distintos destinos.
- `StringBuilder` permite construir y modificar cadenas de manera eficiente.

---

## 2. El método String.format()

El método estático `String.format()` permite construir una cadena a partir de una plantilla y una serie de argumentos.

Su sintaxis básica es:

```java
String result = String.format(format, arguments);
```

El primer argumento es una cadena de formato que contiene texto normal y especificadores de formato.

Los argumentos siguientes proporcionan los valores que se insertarán en esos especificadores.

### Ejemplo

```java
String name = "Ana";
int age = 20;
double average = 8.75;

String message = String.format(
    "Me llamo %s, tengo %d años y mi nota media es %.2f",
    name, age, average
);

IO.println(message);
```

Salida:

```text
Me llamo Ana, tengo 20 años y mi nota media es 8,75
```

El resultado depende de la configuración regional utilizada. Más adelante veremos cómo controlarla.

### 2.1. El método formatted()

Desde Java 15, la clase `String` dispone del método `formatted()`, que permite aplicar un formato directamente sobre una cadena.

Su funcionamiento es equivalente al de `String.format()`, pero cambia la forma de escribir la llamada.

Con `String.format()`, la cadena que contiene los especificadores de formato se pasa como primer argumento:

```java
String name = "Ana";
int age = 20;
double average = 8.75;

String message = String.format(
    "Me llamo %s, tengo %d años y mi nota media es %.2f",
    name, age, average
);

IO.println(message);
```

Con `formatted()`, escribimos los especificadores directamente en la cadena y llamamos al método pasando los valores como argumentos:

```java
String name = "Ana";
int age = 20;
double average = 8.75;

String message = "Me llamo %s, tengo %d años y mi nota media es %.2f"
    .formatted(name, age, average);

IO.println(message);
```

En ambos casos, la salida es:

```text
Me llamo Ana, tengo 20 años y mi nota media es 8,75
```

La principal diferencia está en la sintaxis:

| `String.format()` | `String.formatted()` |
|---|---|
| `String.format("%s tiene %d años", name, age)` | `"%s tiene %d años".formatted(name, age)` |
| Método estático de `String`. | Método de instancia de `String`. |
| La cadena de formato es el primer argumento. | La propia cadena contiene el formato. |

**Importante:** `formatted()` utiliza los mismos especificadores, indicadores, anchuras, precisiones e índices de argumentos que `String.format()`.

Por tanto, todo lo que veremos en los siguientes apartados sobre especificadores de formato también se aplica a este método.

Podemos utilizarlo cuando queramos construir una cadena formateada de una manera más directa y legible.

---

## 3. Especificadores de formato

Un especificador de formato comienza con el carácter `%` y determina cómo se representa un argumento.

Su estructura general es:

```text
%[argument_index$][flags][width][.precision]conversion
```

No todos los elementos son obligatorios.

| Elemento | Significado |
|---|---|
| `argument_index$` | Índice del argumento que se utilizará. |
| `flags` | Opciones adicionales de presentación. |
| `width` | Anchura mínima del campo. |
| `.precision` | Precisión, normalmente número de decimales. |
| `conversion` | Tipo de conversión que se realizará. |

### 3.1. Conversiones habituales

| Conversión | Significado | Ejemplo |
|---|---|---|
| `%s` | Cadena de texto | `"Ana"` |
| `%S` | Cadena en mayúsculas | `"ANA"` |
| `%d` | Número entero decimal | `125` |
| `%f` | Número decimal | `12.500000` |
| `%e` | Notación científica | `1.25e+01` |
| `%g` | Formato general para números decimales | `12.5` |
| `%c` | Carácter | `'A'` |
| `%b` | Valor booleano | `true` |
| `%h` | Código hash en hexadecimal | `4a` |
| `%x` | Entero en hexadecimal | `7d` |
| `%o` | Entero en octal | `175` |
| `%a` | Número decimal en hexadecimal | `0x1.9p3` |
| `%n` | Separador de línea | |
| `%%` | Carácter `%` literal | `%` |

### Ejemplos

```java
String name = "María";
int age = 21;
double price = 19.95;

IO.println(String.format("Nombre: %s", name));
IO.println(String.format("Nombre: %S", name));
IO.println(String.format("Edad: %d", age));
IO.println(String.format("Precio: %f", price));
IO.println(String.format("Precio: %.2f", price));
IO.println(String.format("Precio: %e", price));
```

Salida aproximada:

```text
Nombre: María
Nombre: MARÍA
Edad: 21
Precio: 19,950000
Precio: 19,95
Precio: 1,995000e+01
```

### 3.2. Anchura del campo

Podemos indicar la anchura mínima que ocupará un valor.

Por ejemplo:

```java
IO.println(String.format("|%10s|", "Java"));
IO.println(String.format("|%-10s|", "Java"));
```

Salida:

```text
|      Java|
|Java      |
```

- `%10s`: reserva al menos 10 caracteres y alinea a la derecha.
- `%-10s`: reserva al menos 10 caracteres y alinea a la izquierda.

La anchura es mínima: si el contenido supera ese número de caracteres, no se recorta.

También podemos utilizar anchura con números:

```java
IO.println(String.format("|%6d|", 125));
IO.println(String.format("|%-6d|", 125));
```

Salida:

```text
|   125|
|125   |
```

### 3.3. Precisión

En los números decimales, la precisión permite indicar cuántas cifras aparecerán después del separador decimal.

```java
double value = 12.345678;

IO.println(String.format("%.2f", value));
IO.println(String.format("%.4f", value));
IO.println(String.format("%.0f", value));
```

Salida:

```text
12,35
12,3457
12
```

La precisión también puede utilizarse con cadenas para limitar el número máximo de caracteres:

```java
IO.println(String.format("%.3s", "Programación"));
```

Salida:

```text
Pro
```

### 3.4. Anchura y precisión combinadas

Podemos combinar ambos elementos:

```java
double price = 123.456;

IO.println(String.format("%10.2f", price));
IO.println(String.format("%-10.2f", price));
```

Salida:

```text
     123,46
123,46    
```

El campo ocupa al menos 10 caracteres y el número se representa con dos decimales.

---

## 4. Indicadores o flags

Los flags permiten modificar la presentación de los valores.

| Flag | Significado |
|---|---|
| `-` | Alineación a la izquierda. |
| `+` | Muestra siempre el signo de los números. |
| `0` | Completa con ceros por la izquierda. |
| `,` | Utiliza separadores de agrupación. |
| `(` | Representa los números negativos entre paréntesis. |
| `#` | Forma alternativa para determinadas conversiones. |

### Ejemplos

```java
int number = 125;
double value = -1234.5;

IO.println(String.format("%+d", number));
IO.println(String.format("%08d", number));
IO.println(String.format("%,d", 1234567));
IO.println(String.format("%(,.2f", value));
```

Salida aproximada:

```text
+125
00000125
1.234.567
(1.234,50)
```

La representación de los separadores depende de la configuración regional.

---

## 5. Los diferentes tipos de indexación de argumentos

Cuando utilizamos varios especificadores de formato, Java necesita saber qué argumento corresponde a cada uno.

Existen tres formas de seleccionar los argumentos:

- Indexación implícita.
- Indexación explícita.
- Indexación relativa.

### 5.1. Indexación implícita

Es el comportamiento predeterminado.

Los especificadores consumen los argumentos en el mismo orden en el que aparecen.

```java
String name = "Ana";
int age = 20;
double average = 8.5;

String result = String.format(
    "%s tiene %d años y su nota media es %.1f",
    name, age, average
);

IO.println(result);
```

Cada especificador utiliza el siguiente argumento disponible:

| Especificador | Argumento |
|---|---|
| `%s` | `name` |
| `%d` | `age` |
| `%.1f` | `average` |

### 5.2. Indexación explícita

Podemos indicar expresamente el argumento que queremos utilizar mediante un índice seguido del símbolo `$`.

La numeración comienza en 1, no en 0.

```java
String name = "Ana";
int age = 20;

String result = String.format(
    "%2$d años tiene %1$s",
    name, age
);

IO.println(result);
```

Salida:

```text
20 años tiene Ana
```

En este ejemplo:

- `%1$s` utiliza el primer argumento.
- `%2$d` utiliza el segundo argumento.

La indexación explícita permite cambiar el orden de los argumentos y reutilizarlos.

```java
String name = "Ana";
int age = 20;

String result = String.format(
    "%1$s tiene %2$d años. ¡Felicidades, %1$S!",
    name, age
);

IO.println(result);
```

Salida:

```text
Ana tiene 20 años. ¡Felicidades, ANA!
```

### 5.3. Indexación relativa

Podemos reutilizar el último argumento utilizado mediante el flag `<`.

```java
String name = "Ana";
int age = 20;

String result = String.format(
    "%s tiene %d años. ¡Felicidades, %<d!",
    name, age
);

IO.println(result);
```

Salida:

```text
Ana tiene 20 años. ¡Felicidades, 20!
```

El especificador `%<d` vuelve a utilizar el último argumento utilizado, que en este caso es `age`.

Es especialmente útil cuando queremos aplicar diferentes formatos al mismo argumento.

```java
String name = "Ana";

String result = String.format(
    "%s - %<S",
    name
);

IO.println(result);
```

Salida:

```text
Ana - ANA
```

### 5.4. Combinación de indexación implícita, explícita y relativa

Los tres mecanismos pueden aparecer en una misma plantilla, aunque conviene utilizarlos con cuidado.

```java
String name = "Ana";
int age = 20;

String result = String.format(
    "%s - %2$d - %<d - %d",
    name, age
);

IO.println(result);
```

Salida:

```text
Ana - 20 - 20 - 20
```

Observa que:

- `%s` consume implícitamente el primer argumento.
- `%2$d` utiliza explícitamente el segundo.
- `%<d` reutiliza el argumento anterior.
- `%d` vuelve a utilizar el siguiente argumento de la secuencia implícita.

La indexación explícita y la relativa no modifican la posición de la secuencia implícita.

---

## 6. Formateo de porcentajes

Java dispone de dos formas diferentes de representar porcentajes.

### 6.1. Añadir el símbolo de porcentaje

Podemos utilizar `%%` para insertar un símbolo `%` literal.

En este caso, debemos multiplicar previamente el valor por 100.

```java
double discount = 0.15;

String result = String.format(
    "Descuento: %.1f%%",
    discount * 100
);

IO.println(result);
```

Salida:

```text
Descuento: 15,0%
```

### 6.2. Utilizar la conversión de porcentaje

También podemos utilizar la conversión `%`, que multiplica automáticamente el valor por 100 y añade el símbolo de porcentaje.

```java
double discount = 0.15;

String result = String.format(
    "Descuento: %.1%",
    discount
);

IO.println(result);
```

Salida:

```text
Descuento: 15,0%
```

Esta segunda alternativa resulta especialmente cómoda cuando el valor original ya está expresado como una proporción entre 0 y 1.

---

## 7. Configuración regional: Locale

La configuración regional determina algunos aspectos de la representación de los números, como:

- El separador decimal.
- El separador de agrupación de miles.

Podemos indicar una configuración regional al llamar a `String.format()`.

```java
import java.util.Locale;

double price = 1234.56;

IO.println(String.format(Locale.US, "%.2f", price));
IO.println(String.format(Locale.forLanguageTag("es-ES"), "%.2f", price));
```

Salida:

```text
1234.56
1234,56
```

También podemos utilizar `Locale.ROOT` cuando queremos una representación independiente de la configuración regional del sistema:

```java
String result = String.format(Locale.ROOT, "%.2f", 12.5);
```

Resultado:

```text
12.50
```

Si no indicamos una configuración regional, `String.format()` utiliza la configuración regional predeterminada del sistema.

---

## 8. El método String.format() y Formatter

La clase `Formatter` permite realizar el mismo tipo de formateo que `String.format()`, pero ofrece mayor flexibilidad porque permite escribir el resultado en distintos destinos.

Entre los destinos posibles encontramos:

- Un `StringBuilder`.
- Un archivo.
- Un objeto que implemente `Appendable`.
- Otros destinos compatibles.

### Ejemplo con Formatter

```java
import java.util.Formatter;

Formatter formatter = new Formatter();

formatter.format(
    "Me llamo %s y tengo %d años",
    "Ana", 20
);

String result = formatter.toString();

IO.println(result);

formatter.close();
```

Salida:

```text
Me llamo Ana y tengo 20 años
```

La llamada a `format()` añade el texto formateado al destino asociado al objeto `Formatter`.

### Diferencias entre String.format() y Formatter

| String.format() | Formatter |
|---|---|
| Es un método estático. | Es una clase. |
| Devuelve directamente un String. | Escribe el resultado en un destino. |
| Resulta cómodo para operaciones puntuales. | Permite acumular texto formateado. |

Internamente, `String.format()` utiliza la funcionalidad de `Formatter`.

---

## 9. StringBuilder

Hasta ahora hemos trabajado con cadenas de tipo `String`.

Los objetos `String` son inmutables: una vez creados, su contenido no puede modificarse.

Por ejemplo:

```java
String text = "Hola";
text = text + " mundo";
```

La operación no modifica el objeto original. Crea una nueva cadena y asigna su referencia a la variable `text`.

Cuando necesitamos construir o modificar una cadena mediante muchas operaciones, podemos utilizar `StringBuilder`.

`StringBuilder` representa una secuencia de caracteres mutable, es decir, su contenido puede modificarse.

### 9.1. Crear un StringBuilder

```java
StringBuilder builder = new StringBuilder();

builder.append("Hola");
builder.append(" ");
builder.append("mundo");

IO.println(builder);
```

Salida:

```text
Hola mundo
```

También podemos inicializarlo con una cadena:

```java
StringBuilder builder = new StringBuilder("Hola");
```

### 9.2. El método append()

Añade contenido al final de la secuencia.

```java
StringBuilder builder = new StringBuilder("Hola");

builder.append(" ");
builder.append("mundo");
builder.append("!");
builder.append(2026);

IO.println(builder);
```

Salida:

```text
Hola mundo!2026
```

`append()` dispone de distintas versiones para añadir cadenas, caracteres, números, valores booleanos y otros tipos de datos.

También podemos encadenar llamadas:

```java
StringBuilder builder = new StringBuilder();

builder.append("Nombre: ")
       .append("Ana")
       .append(", edad: ")
       .append(20);

IO.println(builder);
```

### 9.3. El método insert()

Inserta contenido en una posición determinada.

```java
StringBuilder builder = new StringBuilder("Hola mundo");

builder.insert(5, "bonito ");

IO.println(builder);
```

Salida:

```text
Hola bonito mundo
```

El primer argumento indica la posición en la que se insertará el contenido.

### 9.4. El método delete()

Elimina una parte de la secuencia.

```java
StringBuilder builder = new StringBuilder("Hola bonito mundo");

builder.delete(5, 12);

IO.println(builder);
```

Salida:

```text
Hola mundo
```

Los índices siguen el mismo criterio que en `String`:

- El índice inicial está incluido.
- El índice final está excluido.

### 9.5. El método deleteCharAt()

Elimina el carácter situado en una posición determinada.

```java
StringBuilder builder = new StringBuilder("Java!");

builder.deleteCharAt(4);

IO.println(builder);
```

Salida:

```text
Java
```

### 9.6. El método replace()

Sustituye una parte de la secuencia por otra cadena.

```java
StringBuilder builder = new StringBuilder("Hola mundo");

builder.replace(5, 10, "Java");

IO.println(builder);
```

Salida:

```text
Hola Java
```

### 9.7. El método reverse()

Invierte el orden de los caracteres.

```java
StringBuilder builder = new StringBuilder("Java");

builder.reverse();

IO.println(builder);
```

Salida:

```text
avaJ
```

### 9.8. Obtener la cadena mediante toString()

Cuando necesitamos obtener un objeto `String` a partir de un `StringBuilder`, utilizamos `toString()`.

```java
StringBuilder builder = new StringBuilder("Hola mundo");

String text = builder.toString();

IO.println(text);
```

El método devuelve una cadena independiente del objeto `StringBuilder`.

---

## 10. Utilizar Formatter con StringBuilder

Una de las posibilidades más interesantes es combinar `Formatter` con `StringBuilder`.

Como `StringBuilder` implementa `Appendable`, podemos utilizarlo como destino de un objeto `Formatter`.

```java
import java.util.Formatter;

StringBuilder builder = new StringBuilder();

Formatter formatter = new Formatter(builder);

formatter.format("Nombre: %s%n", "Ana");
formatter.format("Edad: %d%n", 20);
formatter.format("Nota media: %.2f%n", 8.75);

String result = builder.toString();

IO.println(result);

formatter.close();
```

Salida aproximada:

```text
Nombre: Ana
Edad: 20
Nota media: 8,75
```

Observa que:

- `StringBuilder` almacena el contenido.
- `Formatter` se encarga de aplicar los formatos.
- `format()` añade el resultado al `StringBuilder`.
- `toString()` permite recuperar el resultado final.

También podemos utilizar `String.format()` directamente con `append()`:

```java
StringBuilder builder = new StringBuilder();

builder.append(String.format("Nombre: %s%n", "Ana"));
builder.append(String.format("Edad: %d%n", 20));
builder.append(String.format("Nota: %.2f%n", 8.75));

IO.println(builder);
```

Sin embargo, utilizar un único objeto `Formatter` asociado al `StringBuilder` permite realizar todas las operaciones de formateo sobre el mismo destino.

---

## 11. Resumen

| Herramienta | Finalidad |
|---|---|
| `String` | Representar cadenas inmutables. |
| `String.format()` | Crear cadenas aplicando formatos. |
| `String.formatted()` | Aplicar un formato directamente sobre una cadena. |
| `Formatter` | Formatear texto y escribirlo en un destino. |
| `StringBuilder` | Construir y modificar cadenas. |

### Métodos importantes de StringBuilder

| Método | Función |
|---|---|
| `append(value)` | Añade contenido al final. |
| `insert(index, value)` | Inserta contenido en una posición. |
| `delete(start, end)` | Elimina una parte de la secuencia. |
| `deleteCharAt(index)` | Elimina un carácter. |
| `replace(start, end, value)` | Sustituye una parte de la secuencia. |
| `reverse()` | Invierte la secuencia. |
| `toString()` | Devuelve un objeto String. |

### Recomendaciones de uso

- Utiliza `String` cuando necesites almacenar una cadena cuyo contenido no vas a modificar.
- Utiliza `String.format()` o `String.formatted()` cuando quieras construir una cadena con un formato determinado.
- Utiliza `Formatter` cuando necesites controlar el destino del texto formateado.
- Utiliza `StringBuilder` cuando necesites construir o modificar cadenas mediante varias operaciones.
- Combina `Formatter` y `StringBuilder` cuando quieras construir texto mediante múltiples operaciones de formateo.