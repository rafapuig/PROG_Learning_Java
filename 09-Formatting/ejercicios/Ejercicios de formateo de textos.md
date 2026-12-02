# Ejercicios: formateo de cadenas y StringBuilder en Java

Los siguientes ejercicios permiten practicar la construcción de cadenas mediante `String.format()`, el uso de especificadores de formato, la indexación de argumentos y la modificación de cadenas mediante `StringBuilder`.

Todos los ejercicios deben resolverse utilizando Java 26 y las instrucciones de entrada y salida `IO.readln()`, `IO.print()` e `IO.println()`.

---

# 1. Ejercicios de String.format()

## Ejercicio 1. Ficha de un alumno

Pide al usuario los siguientes datos:

- Nombre.
- Edad.
- Nota media.

Muestra los datos utilizando `String.format()` con el siguiente formato:

```text
================================
          FICHA DEL ALUMNO
================================
Nombre: Ana
Edad:   20 años
Media:  8,75
================================
```

La nota media debe mostrarse con exactamente dos decimales.

**Solución:**

```java
String name = IO.readln("Introduce el nombre: ");
int age = Integer.parseInt(IO.readln("Introduce la edad: "));
double average = Double.parseDouble(IO.readln("Introduce la nota media: "));

String result = String.format(
    "================================%n" +
    "          FICHA DEL ALUMNO%n" +
    "================================%n" +
    "Nombre: %s%n" +
    "Edad:   %d años%n" +
    "Media:  %.2f%n" +
    "================================",
    name, age, average
);

IO.println(result);
```

## Ejercicio 2. Tabla de precios

Pide al usuario el nombre de tres productos y sus respectivos precios.

Muestra los productos en una tabla con las siguientes características:

- La columna del nombre debe ocupar 20 caracteres.
- La columna del precio debe ocupar 10 caracteres.
- Los precios deben mostrar dos decimales.
- Los nombres deben alinearse a la izquierda.
- Los precios deben alinearse a la derecha.

Ejemplo:

```text
PRODUCTO                 PRECIO
--------------------------------
Teclado                   29,95
Ratón                     15,50
Monitor                  189,99
--------------------------------
```

**Solución:**

```java
String product1 = IO.readln("Introduce el primer producto: ");
double price1 = Double.parseDouble(IO.readln("Introduce su precio: "));

String product2 = IO.readln("Introduce el segundo producto: ");
double price2 = Double.parseDouble(IO.readln("Introduce su precio: "));

String product3 = IO.readln("Introduce el tercer producto: ");
double price3 = Double.parseDouble(IO.readln("Introduce su precio: "));

IO.println(String.format("%-20s %10s", "PRODUCTO", "PRECIO"));
IO.println("--------------------------------");

IO.println(String.format("%-20s %10.2f", product1, price1));
IO.println(String.format("%-20s %10.2f", product2, price2));
IO.println(String.format("%-20s %10.2f", product3, price3));

IO.println("--------------------------------");
```

## Ejercicio 3. Conversor de temperaturas

Pide una temperatura en grados Celsius y muestra su equivalencia en Fahrenheit y Kelvin.

Utiliza las siguientes fórmulas:

$$F = C \cdot \frac{9}{5} + 32$$

$$K = C + 273.15$$

Los resultados deben mostrarse con dos decimales y alineados en una tabla.

Ejemplo:

```text
TEMPERATURA ORIGINAL: 25,00 ºC

ESCALA              TEMPERATURA
--------------------------------
Celsius                  25,00 ºC
Fahrenheit               77,00 ºF
Kelvin                  298,15 K
--------------------------------
```

**Solución:**

```java
double celsius = Double.parseDouble(
    IO.readln("Introduce la temperatura en Celsius: ")
);

double fahrenheit = celsius * 9 / 5 + 32;
double kelvin = celsius + 273.15;

IO.println(String.format(
    "%nTEMPERATURA ORIGINAL: %.2f ºC%n",
    celsius
));

IO.println(String.format("%-15s %15s", "ESCALA", "TEMPERATURA"));
IO.println("--------------------------------");

IO.println(String.format("%-15s %12.2f ºC", "Celsius", celsius));
IO.println(String.format("%-15s %12.2f ºF", "Fahrenheit", fahrenheit));
IO.println(String.format("%-15s %12.2f K", "Kelvin", kelvin));

IO.println("--------------------------------");
```

## Ejercicio 4. Factura con descuento

Pide al usuario el precio de un producto y el porcentaje de descuento que se va a aplicar.

Calcula:

- El importe del descuento.
- El precio final.

Muestra una factura con los siguientes datos:

```text
================================
             FACTURA
================================
Precio original:       120,00 €
Descuento aplicado:     15,0%
Importe descuento:      18,00 €
--------------------------------
TOTAL:                 102,00 €
================================
```

Utiliza `String.format()` para mostrar el porcentaje directamente a partir de un valor entre 0 y 1.

**Solución:**

```java
double price = Double.parseDouble(
    IO.readln("Introduce el precio del producto: ")
);

double discount = Double.parseDouble(
    IO.readln("Introduce el descuento (por ejemplo, 0.15): ")
);

double discountAmount = price * discount;
double finalPrice = price - discountAmount;

String invoice = String.format(
    "================================%n" +
    "             FACTURA%n" +
    "================================%n" +
    "Precio original:       %10.2f €%n" +
    "Descuento aplicado:    %10.1%%%n" +
    "Importe descuento:     %10.2f €%n" +
    "--------------------------------%n" +
    "TOTAL:                 %10.2f €%n" +
    "================================",
    price, discount, discountAmount, finalPrice
);

IO.println(invoice);
```

## Ejercicio 5. Tabla de multiplicar formateada

Pide un número entero y muestra su tabla de multiplicar desde el 1 hasta el 10.

Cada línea debe mostrar:

- El número original.
- El operador de multiplicación.
- El multiplicador.
- El resultado.

Alinea los valores para que todas las columnas queden ordenadas.

Ejemplo para el número 7:

```text
TABLA DEL 7
--------------------
  7 x  1 =   7
  7 x  2 =  14
  7 x  3 =  21
  7 x  4 =  28
  7 x  5 =  35
  7 x  6 =  42
  7 x  7 =  49
  7 x  8 =  56
  7 x  9 =  63
  7 x 10 =  70
--------------------
```

**Solución:**

```java
int number = Integer.parseInt(
    IO.readln("Introduce un número: ")
);

IO.println(String.format("%nTABLA DEL %d", number));
IO.println("--------------------");

for (int i = 1; i <= 10; i++) {
    IO.println(String.format(
        "%2d x %2d = %3d",
        number, i, number * i
    ));
}

IO.println("--------------------");
```

---

# 2. Ejercicios de indexación de argumentos

## Ejercicio 6. Reordenar argumentos

Disponemos de las siguientes variables:

```java
String name = "Carlos";
String surname = "García";
int age = 25;
```

Utiliza exclusivamente un único `String.format()` con indexación explícita para obtener el siguiente resultado:

```text
García, Carlos (25 años)
Carlos García tiene 25 años
GARCÍA, CARLOS
```

No puedes repetir los argumentos al llamar a `String.format()`.

**Solución:**

```java
String name = "Carlos";
String surname = "García";
int age = 25;

String result = String.format(
    "%2$s, %1$s (%3$d años)%n" +
    "%1$s %2$s tiene %3$d años%n" +
    "%2$S, %1$S",
    name, surname, age
);

IO.println(result);
```

## Ejercicio 7. Reutilizar argumentos

Pide al usuario su nombre y su edad.

Utiliza indexación relativa para mostrar el siguiente mensaje:

```text
Nombre: ANA
Edad: 20
Tienes 20 años, ANA. ¡Felicidades!
```

Condiciones:

- Debes utilizar `%S` para mostrar el nombre en mayúsculas.
- Debes reutilizar el argumento de la edad mediante `%<d`.
- Debes reutilizar el argumento del nombre mediante `%<s`.

**Solución:**

```java
String name = IO.readln("Introduce tu nombre: ");
int age = Integer.parseInt(IO.readln("Introduce tu edad: "));

String result = String.format(
    "Nombre: %S%n" +
    "Edad: %d%n" +
    "Tienes %d años, %s. ¡Felicidades!",
    name, age, age, name
);

IO.println(result);
```

Una posible alternativa es utilizar indexación relativa para reutilizar los argumentos sin volver a escribirlos:

```java
String name = IO.readln("Introduce tu nombre: ");
int age = Integer.parseInt(IO.readln("Introduce tu edad: "));

String result = String.format(
    "Nombre: %S%n" +
    "Edad: %d%n" +
    "Tienes %<d años, %s. ¡Felicidades!",
    name, age, name
);

IO.println(result);
```

---

# 3. Ejercicios de StringBuilder

## Ejercicio 8. Construir un mensaje

Pide al usuario su nombre, ciudad y profesión.

Construye un mensaje utilizando exclusivamente `StringBuilder` y su método `append()`.

El resultado debe tener este formato:

```text
Hola, me llamo Ana.
Vivo en Valencia.
Mi profesión es programadora.
¡Encantada de conocerte!
```

No utilices concatenaciones con el operador `+` para construir el mensaje.

**Solución:**

```java
String name = IO.readln("Introduce tu nombre: ");
String city = IO.readln("Introduce tu ciudad: ");
String profession = IO.readln("Introduce tu profesión: ");

StringBuilder builder = new StringBuilder();

builder.append("Hola, me llamo ");
builder.append(name);
builder.append(".\n");

builder.append("Vivo en ");
builder.append(city);
builder.append(".\n");

builder.append("Mi profesión es ");
builder.append(profession);
builder.append(".\n");

builder.append("¡Encantada de conocerte!");

IO.println(builder);
```

## Ejercicio 9. Modificar una cadena

Crea un objeto `StringBuilder` con el siguiente contenido:

```text
Java es complicado
```

Realiza las siguientes operaciones:

1. Inserta la palabra `muy` antes de `complicado`.
2. Sustituye `complicado` por `interesante`.
3. Añade tres signos de exclamación al final.
4. Invierte la cadena.
5. Muestra el resultado después de cada operación.

**Solución:**

```java
StringBuilder builder = new StringBuilder("Java es complicado");

IO.println(builder);

builder.insert(8, "muy ");
IO.println(builder);

builder.replace(12, 21, "interesante");
IO.println(builder);

builder.append("!!!");
IO.println(builder);

builder.reverse();
IO.println(builder);
```

Salida:

```text
Java es complicado
Java es muy complicado
Java es muy interesante
Java es muy interesante!!!
!!!etnaseretni yum se avaJ
```

## Ejercicio 10. Eliminar caracteres

Pide al usuario una palabra.

Crea un `StringBuilder` a partir de ella y realiza las siguientes operaciones:

1. Elimina el primer carácter.
2. Elimina el último carácter.
3. Elimina todos los caracteres que se encuentren entre las posiciones 2 y 4, ambas incluidas.

Muestra la cadena después de cada operación.

**Solución:**

```java
String word = IO.readln("Introduce una palabra de al menos 6 caracteres: ");

StringBuilder builder = new StringBuilder(word);

builder.deleteCharAt(0);
IO.println("Después de eliminar el primero: " + builder);

builder.deleteCharAt(builder.length() - 1);
IO.println("Después de eliminar el último: " + builder);

builder.delete(2, 5);
IO.println("Después de eliminar las posiciones 2, 3 y 4: " + builder);
```

## Ejercicio 11. Construir una cadena con números

Pide al usuario un número entero positivo.

Construye una cadena que contenga todos los números desde 1 hasta el número introducido, separados por comas.

Debes utilizar `StringBuilder`.

Ejemplo:

```text
Introduce un número: 8

1, 2, 3, 4, 5, 6, 7, 8
```

No debe aparecer una coma después del último número.

**Solución:**

```java
int number = Integer.parseInt(
    IO.readln("Introduce un número: ")
);

StringBuilder builder = new StringBuilder();

for (int i = 1; i <= number; i++) {
    if (i > 1) {
        builder.append(", ");
    }

    builder.append(i);
}

IO.println(builder);
```

---

# 4. Ejercicios combinados: String.format() y StringBuilder

## Ejercicio 12. Generador de una factura

Pide al usuario los datos de tres productos:

- Nombre.
- Precio unitario.
- Cantidad.

Construye una factura utilizando `StringBuilder` y `Formatter`.

La factura debe incluir:

- Nombre del producto.
- Precio unitario.
- Cantidad.
- Importe de cada línea.
- Total de la factura.

Los importes deben mostrarse con dos decimales y las columnas deben estar alineadas.

Ejemplo:

```text
=================================================
                    FACTURA
=================================================
PRODUCTO              PRECIO    CANTIDAD    IMPORTE
-------------------------------------------------
Teclado                29,95           2      59,90
Ratón                  15,50           1      15,50
Monitor               189,99           2     379,98
-------------------------------------------------
TOTAL:                                      455,38 €
=================================================
```

**Solución:**

```java
import java.util.Formatter;

String product1 = IO.readln("Nombre del primer producto: ");
double price1 = Double.parseDouble(IO.readln("Precio unitario: "));
int quantity1 = Integer.parseInt(IO.readln("Cantidad: "));

String product2 = IO.readln("Nombre del segundo producto: ");
double price2 = Double.parseDouble(IO.readln("Precio unitario: "));
int quantity2 = Integer.parseInt(IO.readln("Cantidad: "));

String product3 = IO.readln("Nombre del tercer producto: ");
double price3 = Double.parseDouble(IO.readln("Precio unitario: "));
int quantity3 = Integer.parseInt(IO.readln("Cantidad: "));

double amount1 = price1 * quantity1;
double amount2 = price2 * quantity2;
double amount3 = price3 * quantity3;

double total = amount1 + amount2 + amount3;

StringBuilder builder = new StringBuilder();
Formatter formatter = new Formatter(builder);

formatter.format("=================================================%n");
formatter.format("                    FACTURA%n");
formatter.format("=================================================%n");

formatter.format(
    "%-20s %9s %11s %11s%n",
    "PRODUCTO", "PRECIO", "CANTIDAD", "IMPORTE"
);

formatter.format("-------------------------------------------------%n");

formatter.format(
    "%-20s %9.2f %11d %11.2f%n",
    product1, price1, quantity1, amount1
);

formatter.format(
    "%-20s %9.2f %11d %11.2f%n",
    product2, price2, quantity2, amount2
);

formatter.format(
    "%-20s %9.2f %11d %11.2f%n",
    product3, price3, quantity3, amount3
);

formatter.format("-------------------------------------------------%n");
formatter.format("%-42s %8.2f €%n", "TOTAL:", total);
formatter.format("=================================================%n");

IO.println(builder);

formatter.close();
```

## Ejercicio 13. Generador de un informe de notas

Pide al usuario el nombre de tres alumnos y sus respectivas notas.

Construye un informe que incluya:

- Una tabla con los nombres y las notas.
- La nota media de los tres alumnos.
- La nota más alta.
- La nota más baja.
- El número de alumnos aprobados.

Considera que se aprueba con una nota igual o superior a 5.

Utiliza `StringBuilder` y `Formatter` para construir el informe.

Ejemplo:

```text
========================================
             INFORME DE NOTAS
========================================
ALUMNO                         NOTA
----------------------------------------
Ana                             8,50
Luis                            4,75
Marta                           9,25
----------------------------------------
Nota media:                     7,50
Nota más alta:                  9,25
Nota más baja:                  4,75
Alumnos aprobados:                 2
========================================
```

**Solución:**

```java
import java.util.Formatter;

String name1 = IO.readln("Nombre del primer alumno: ");
double grade1 = Double.parseDouble(IO.readln("Nota: "));

String name2 = IO.readln("Nombre del segundo alumno: ");
double grade2 = Double.parseDouble(IO.readln("Nota: "));

String name3 = IO.readln("Nombre del tercer alumno: ");
double grade3 = Double.parseDouble(IO.readln("Nota: "));

double average = (grade1 + grade2 + grade3) / 3;

double highest = Math.max(grade1, Math.max(grade2, grade3));
double lowest = Math.min(grade1, Math.min(grade2, grade3));

int passed = 0;

if (grade1 >= 5) {
    passed++;
}

if (grade2 >= 5) {
    passed++;
}

if (grade3 >= 5) {
    passed++;
}

StringBuilder builder = new StringBuilder();
Formatter formatter = new Formatter(builder);

formatter.format("========================================%n");
formatter.format("             INFORME DE NOTAS%n");
formatter.format("========================================%n");

formatter.format("%-25s %10s%n", "ALUMNO", "NOTA");
formatter.format("----------------------------------------%n");

formatter.format("%-25s %10.2f%n", name1, grade1);
formatter.format("%-25s %10.2f%n", name2, grade2);
formatter.format("%-25s %10.2f%n", name3, grade3);

formatter.format("----------------------------------------%n");
formatter.format("%-25s %10.2f%n", "Nota media:", average);
formatter.format("%-25s %10.2f%n", "Nota más alta:", highest);
formatter.format("%-25s %10.2f%n", "Nota más baja:", lowest);
formatter.format("%-25s %10d%n", "Alumnos aprobados:", passed);
formatter.format("========================================%n");

IO.println(builder);

formatter.close();
```

## Ejercicio 14. Generador de una contraseña visual

Pide al usuario una palabra y construye una representación modificada utilizando `StringBuilder`.

Realiza las siguientes operaciones:

1. Convierte la palabra en mayúsculas.
2. Inserta el carácter `*` entre cada pareja de caracteres.
3. Añade al principio el texto `CLAVE-`.
4. Añade al final el texto `-FIN`.
5. Muestra el resultado.

Ejemplo:

```text
Introduce una palabra: java

CLAVE-J*A*V*A-FIN
```

**Solución:**

```java
String word = IO.readln("Introduce una palabra: ");

StringBuilder builder = new StringBuilder(word.toUpperCase());

for (int i = builder.length() - 1; i > 0; i--) {
    builder.insert(i, '*');
}

builder.insert(0, "CLAVE-");
builder.append("-FIN");

IO.println(builder);
```

---

# 5. Ejercicio de ampliación

## Ejercicio 15. Generador de un horario

Desarrolla un programa que permita introducir los datos de cinco asignaturas:

- Nombre de la asignatura.
- Día de la semana.
- Hora de comienzo.
- Duración en horas.

El programa debe generar un horario con una tabla que muestre:

- Asignatura.
- Día.
- Hora de comienzo.
- Hora de finalización.

La hora de finalización se calculará sumando la duración a la hora de comienzo.

Para simplificar, considera que todas las asignaturas comienzan y terminan dentro del mismo día.

Ejemplo:

```text
========================================================
                    HORARIO DE CLASES
========================================================
ASIGNATURA          DÍA          INICIO       FIN
--------------------------------------------------------
Programación        Lunes        08:00        10:00
Bases de datos      Martes       10:00        12:00
Sistemas            Miércoles    08:00        11:00
Entornos            Jueves       12:00        14:00
Lenguajes           Viernes      10:00        12:00
========================================================
```

Utiliza `StringBuilder` y `Formatter` para construir la tabla.

**Solución:**

```java
import java.util.Formatter;

StringBuilder builder = new StringBuilder();
Formatter formatter = new Formatter(builder);

formatter.format("========================================================%n");
formatter.format("                    HORARIO DE CLASES%n");
formatter.format("========================================================%n");

formatter.format(
    "%-20s %-12s %-12s %-12s%n",
    "ASIGNATURA", "DÍA", "INICIO", "FIN"
);

formatter.format("--------------------------------------------------------%n");

for (int i = 1; i <= 5; i++) {
    String subject = IO.readln("Asignatura: ");
    String day = IO.readln("Día: ");

    int startHour = Integer.parseInt(
        IO.readln("Hora de comienzo (0-23): ")
    );

    int startMinute = Integer.parseInt(
        IO.readln("Minuto de comienzo (0-59): ")
    );

    int duration = Integer.parseInt(
        IO.readln("Duración en horas: ")
    );

    int endHour = startHour + duration;

    String start = String.format(
        "%02d:%02d",
        startHour, startMinute
    );

    String end = String.format(
        "%02d:%02d",
        endHour, startMinute
    );

    formatter.format(
        "%-20s %-12s %-12s %-12s%n",
        subject, day, start, end
    );
}

formatter.format("========================================================%n");

IO.println(builder);

formatter.close();
```

---

# 6. Retos adicionales

Estos ejercicios no incluyen solución. Están pensados para practicar de forma autónoma y combinar los distintos métodos estudiados.

## Reto 1. Tabla de números

Genera una tabla de los números del 1 al 20.

Cada fila debe mostrar:

- El número.
- Su cuadrado.
- Su cubo.
- Su raíz cuadrada con dos decimales.

Utiliza `String.format()` para alinear las columnas.

## Reto 2. Cifrado de una palabra

Pide una palabra y realiza las siguientes operaciones utilizando `StringBuilder`:

1. Invierte la palabra.
2. Inserta un guion entre cada dos caracteres.
3. Añade el texto `CODIFICADO:` al principio.
4. Muestra el resultado.

Ejemplo:

```text
Introduce una palabra: JAVA

CODIFICADO: A-V-A-J
```

## Reto 3. Generador de un ticket

Pide al usuario los datos de cuatro productos y genera un ticket de compra.

Cada producto tendrá un nombre, un precio y una cantidad.

El ticket debe incluir:

- El importe de cada producto.
- El subtotal.
- El IVA del 21 %.
- El importe total.

Utiliza `Formatter` asociado a un `StringBuilder`.

## Reto 4. Reorganizar una frase

Pide al usuario una frase de tres palabras.

Utiliza `StringBuilder` para modificarla y mostrar las palabras en orden inverso.

Ejemplo:

```text
Introduce una frase: Java es genial

genial es Java
```

No utilices `split()` ni arrays. Resuelve el ejercicio mediante operaciones de búsqueda y modificación de cadenas.

## Reto 5. Generador de un calendario sencillo

Pide un mes y el número de días que tiene.

Muestra los días del mes en una tabla de siete columnas, representando los días de la semana.

El primer día del mes debe comenzar en la columna correspondiente al día de la semana que indique el usuario.

Utiliza `StringBuilder` y `Formatter` para generar el calendario.