# 2. Formateo de texto

Java permite construir cadenas de texto aplicando un formato determinado. Esto resulta especialmente útil cuando queremos combinar textos, números y otros valores, controlar el número de decimales o alinear la información en columnas.

Para ello podemos utilizar `String.format()`.

## 2.1. String.format()

`String.format()` recibe una cadena de formato y los valores que queremos insertar en ella. Devuelve una nueva cadena con el resultado.

```java
String name = "Laura";
int age = 25;
double height = 1.68;

String text = String.format(
    "Name: %s, age: %d, height: %.2f",
    name, age, height
);

IO.println(text);
```

Resultado:

```text
Name: Laura, age: 25, height: 1.68
```

La cadena de formato contiene especificadores que indican dónde y cómo debe insertarse cada valor.

## 2.2. Especificadores de formato

Los especificadores comienzan con el carácter `%` y determinan el tipo de dato que se va a insertar.

| Especificador | Descripción | Ejemplo |
|---|---|---|
| `%s` | Cadena de texto | `"Hello"` |
| `%d` | Número entero | `25` |
| `%f` | Número decimal | `3.141593` |
| `%c` | Carácter | `'A'` |
| `%b` | Valor booleano | `true` |
| `%n` | Salto de línea | |
| `%%` | Carácter `%` | `50%` |

Ejemplo:

```java
String product = "Laptop";
int quantity = 3;
double price = 799.99;
char category = 'A';
boolean available = true;

String text = String.format(
    "Product: %s%nQuantity: %d%nPrice: %f%nCategory: %c%nAvailable: %b",
    product, quantity, price, category, available
);

IO.println(text);
```

Resultado:

```text
Product: Laptop
Quantity: 3
Price: 799.990000
Category: A
Available: true
```

Observa que `%n` introduce un salto de línea. Es preferible utilizarlo en lugar de escribir directamente `\n` cuando se trabaja con formatos independientes del sistema operativo.

## 2.3. Controlar los decimales

El especificador `%f` muestra por defecto seis cifras decimales.

Podemos indicar cuántos decimales queremos mostrar mediante una precisión:

- `%.1f`: un decimal.
- `%.2f`: dos decimales.
- `%.3f`: tres decimales.

Ejemplo:

```java
double price = 19.98765;

IO.println(String.format("%.1f", price));
IO.println(String.format("%.2f", price));
IO.println(String.format("%.3f", price));
```

Resultado:

```text
20.0
19.99
19.988
```

Java redondea el valor para ajustarlo al número de decimales indicado.

**Importante:** el formato no modifica el valor original de la variable. Solamente controla cómo se representa cuando se convierte en texto.

## 2.4. Controlar la anchura y la alineación

También podemos indicar el espacio mínimo que debe ocupar un valor.

Por ejemplo:

- `%10s`: reserva un mínimo de 10 caracteres y alinea el texto a la derecha.
- `%-10s`: reserva un mínimo de 10 caracteres y alinea el texto a la izquierda.

Ejemplo:

```java
String name = "Laura";
int age = 25;

IO.println(String.format("|%10s|", name));
IO.println(String.format("|%-10s|", name));
IO.println(String.format("|%10d|", age));
```

Resultado:

```text
|     Laura|
|Laura     |
|        25|
```

Esto permite construir tablas de texto con columnas alineadas.

## 2.5. Combinar anchura y precisión

Podemos combinar la anchura mínima con el número de decimales.

La estructura es:

```text
%anchura.precisionf
```

Por ejemplo, `%8.2f` indica que el número ocupará al menos ocho caracteres, incluyendo dos decimales.

```java
double price = 19.9;

IO.println(String.format("|%8.2f|", price));
```

Resultado:

```text
|   19.90|
```

También podemos utilizar el signo `-` para alinear a la izquierda:

```java
IO.println(String.format("|%-8.2f|", price));
```

Resultado:

```text
|19.90   |
```

## 2.6. Construir tablas de texto

Combinando los especificadores podemos presentar información de forma ordenada.

```java
String product1 = "Keyboard";
String product2 = "Mouse";

double price1 = 29.99;
double price2 = 15.5;

IO.println(String.format("%-15s %10s", "Product", "Price"));
IO.println("----------------------------------");
IO.println(String.format("%-15s %10.2f", product1, price1));
IO.println(String.format("%-15s %10.2f", product2, price2));
```

Resultado:

```text
Product              Price
----------------------------------
Keyboard             29.99
Mouse                15.50
```

En este ejemplo:

- `%-15s` reserva 15 caracteres para el nombre del producto y lo alinea a la izquierda.
- `%10.2f` reserva 10 caracteres para el precio y muestra dos decimales, alineándolo a la derecha.

## 2.7. El método formatted()

Desde Java 15, la clase `String` dispone del método `formatted()`, que permite aplicar un formato directamente sobre una cadena.

Su funcionamiento es equivalente al de `String.format()`.

```java
String name = "Laura";
int age = 25;

String text = "Name: %s, age: %d".formatted(name, age);

IO.println(text);
```

Es una alternativa más cómoda cuando la cadena de formato ya está almacenada en una variable o se escribe directamente como literal.

## 2.8. Resumen

| Elemento | Función |
|---|---|
| `String.format()` | Construye una cadena aplicando un formato. |
| `%s` | Inserta una cadena. |
| `%d` | Inserta un número entero. |
| `%f` | Inserta un número decimal. |
| `%.2f` | Muestra dos decimales. |
| `%10s` | Reserva 10 caracteres y alinea a la derecha. |
| `%-10s` | Reserva 10 caracteres y alinea a la izquierda. |
| `%8.2f` | Reserva 8 caracteres y muestra dos decimales. |
| `%n` | Introduce un salto de línea. |
| `%%` | Inserta el carácter `%`. |
| `formatted()` | Aplica un formato directamente sobre una cadena. |

**Ideas fundamentales:**

- El formateo permite controlar cómo se representan los valores dentro de una cadena.
- Los especificadores deben corresponderse con los valores que queremos insertar.
- Podemos controlar los decimales, la anchura y la alineación.
- `String.format()` y `formatted()` devuelven una cadena nueva; no modifican las variables originales.
- Para mostrar una cadena formateada podemos utilizar `IO.println()`.