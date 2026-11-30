# Soluciones: ejercicios de formateo de cadenas y StringBuilder en Java

## Ejercicio 1. Ficha de un alumno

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

## Ejercicio 6. Reordenar argumentos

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

## Ejercicio 8. Construir un mensaje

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

## Ejercicio 12. Generador de una factura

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

## Ejercicio 15. Generador de un horario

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

# 7. Soluciones de los retos adicionales

## Reto 1. Tabla de números

```java
IO.println(String.format(
    "%5s %8s %8s %12s",
    "NÚMERO", "CUADRADO", "CUBO", "RAÍZ"
));

IO.println("------------------------------------------");

for (int i = 1; i <= 20; i++) {
    int square = i * i;
    int cube = square * i;
    double root = Math.sqrt(i);

    IO.println(String.format(
        "%5d %8d %8d %12.2f",
        i, square, cube, root
    ));
}
```

## Reto 2. Cifrado de una palabra

```java
String word = IO.readln("Introduce una palabra: ");

StringBuilder builder = new StringBuilder(word);

builder.reverse();

for (int i = builder.length() - 1; i > 0; i--) {
    builder.insert(i, '-');
}

builder.insert(0, "CODIFICADO: ");

IO.println(builder);
```

## Reto 3. Generador de un ticket

```java
import java.util.Formatter;

StringBuilder builder = new StringBuilder();
Formatter formatter = new Formatter(builder);

double subtotal = 0;

formatter.format("==============================================%n");
formatter.format("                TICKET DE COMPRA%n");
formatter.format("==============================================%n");
formatter.format("%-20s %8s %8s %10s%n",
    "PRODUCTO", "PRECIO", "UNIDADES", "IMPORTE");
formatter.format("----------------------------------------------%n");

for (int i = 1; i <= 4; i++) {
    String name = IO.readln("Nombre del producto: ");
    double price = Double.parseDouble(IO.readln("Precio: "));
    int quantity = Integer.parseInt(IO.readln("Cantidad: "));

    double amount = price * quantity;
    subtotal += amount;

    formatter.format(
        "%-20s %8.2f %8d %10.2f%n",
        name, price, quantity, amount
    );
}

double vat = subtotal * 0.21;
double total = subtotal + vat;

formatter.format("----------------------------------------------%n");
formatter.format("%-36s %10.2f €%n", "SUBTOTAL:", subtotal);
formatter.format("%-36s %10.2f €%n", "IVA (21%):", vat);
formatter.format("%-36s %10.2f €%n", "TOTAL:", total);
formatter.format("==============================================%n");

IO.println(builder);

formatter.close();
```

## Reto 4. Reorganizar una frase

```java
String sentence = IO.readln("Introduce una frase de tres palabras: ");

StringBuilder builder = new StringBuilder(sentence);

int firstSpace = builder.indexOf(" ");
int secondSpace = builder.indexOf(" ", firstSpace + 1);

String firstWord = builder.substring(0, firstSpace);
String secondWord = builder.substring(firstSpace + 1, secondSpace);
String thirdWord = builder.substring(secondSpace + 1);

builder.setLength(0);

builder.append(thirdWord);
builder.append(" ");
builder.append(secondWord);
builder.append(" ");
builder.append(firstWord);

IO.println(builder);
```

## Reto 5. Generador de un calendario sencillo

Para este ejercicio se considera que el usuario introduce el día de la semana en el que comienza el mes:

- 0: lunes.
- 1: martes.
- 2: miércoles.
- 3: jueves.
- 4: viernes.
- 5: sábado.
- 6: domingo.

```java
import java.util.Formatter;

int days = Integer.parseInt(
    IO.readln("Número de días del mes: ")
);

int firstDay = Integer.parseInt(
    IO.readln("Día de comienzo (0 lunes, 6 domingo): ")
);

StringBuilder builder = new StringBuilder();
Formatter formatter = new Formatter(builder);

formatter.format("====================================%n");
formatter.format("             CALENDARIO%n");
formatter.format("====================================%n");

formatter.format(
    "%5s %5s %5s %5s %5s %5s %5s%n",
    "LUN", "MAR", "MIÉ", "JUE", "VIE", "SÁB", "DOM"
);

int position = 0;

for (int i = 0; i < firstDay; i++) {
    formatter.format("%5s", "");
    position++;
}

for (int day = 1; day <= days; day++) {
    formatter.format("%5d", day);
    position++;

    if (position == 7) {
        formatter.format("%n");
        position = 0;
    }
}

if (position != 0) {
    formatter.format("%n");
}

formatter.format("====================================%n");

IO.println(builder);

formatter.close();
```