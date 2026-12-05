# Ejercicios: Fundamentos de programación orientada a objetos

## Ejercicio 1. Generación de números aleatorios

Crea un objeto de la clase `Random` y utilízalo para generar un número entero aleatorio entre 1 y 100, ambos incluidos.

Muestra el número obtenido por pantalla.

**Solución:**

```java
import java.util.Random;

Random random = new Random();

int number = random.nextInt(100) + 1;

IO.println("Número generado: " + number);
```

**Explicación:**

- `new Random()` crea un objeto de la clase `Random`.
- La variable `random` almacena una referencia a ese objeto.
- `nextInt(100)` es un método de instancia que devuelve un entero comprendido entre 0 y 99.
- Al sumar 1, obtenemos un número entre 1 y 100.

---

## Ejercicio 2. Generadores independientes

Crea dos objetos de la clase `Random`, utilizando la misma semilla para ambos.

Genera cinco números enteros entre 1 y 100 con cada objeto y muestra los resultados.

Comprueba si las dos secuencias son iguales.

**Solución:**

```java
import java.util.Random;

Random first = new Random(12345);
Random second = new Random(12345);

IO.println("Primer generador:");

IO.println(first.nextInt(100) + 1);
IO.println(first.nextInt(100) + 1);
IO.println(first.nextInt(100) + 1);
IO.println(first.nextInt(100) + 1);
IO.println(first.nextInt(100) + 1);

IO.println("Segundo generador:");

IO.println(second.nextInt(100) + 1);
IO.println(second.nextInt(100) + 1);
IO.println(second.nextInt(100) + 1);
IO.println(second.nextInt(100) + 1);
IO.println(second.nextInt(100) + 1);
```

**Explicación:**

Los dos objetos son instancias independientes de `Random`, pero utilizan la misma semilla.

Cuando dos generadores utilizan la misma semilla y se realizan las mismas llamadas en el mismo orden, producen la misma secuencia de números.

La semilla permite reproducir una secuencia, algo especialmente útil para realizar pruebas.

---

## Ejercicio 3. Dos referencias al mismo objeto

Observa el siguiente código:

```java
import java.util.Random;

Random first = new Random(12345);

Random second = first;

IO.println(first.nextInt(100));
IO.println(second.nextInt(100));
IO.println(first.nextInt(100));
```

Responde a las siguientes preguntas:

1. ¿Cuántos objetos `Random` se han creado?
2. ¿Cuántas variables de referencia existen?
3. ¿Las variables `first` y `second` hacen referencia al mismo objeto?
4. ¿Por qué las tres llamadas a `nextInt()` no devuelven el mismo número?
5. ¿Qué sucedería si se creara un segundo objeto utilizando `new Random(12345)` en lugar de asignar `first` a `second`?

**Solución:**

1. Se ha creado un único objeto `Random`.
2. Existen dos variables de referencia: `first` y `second`.
3. Sí. Ambas variables hacen referencia al mismo objeto.
4. Cada llamada a `nextInt()` avanza el estado interno del generador. Por tanto, las llamadas sucesivas producen valores de la secuencia en posiciones diferentes.
5. Se crearían dos objetos independientes. Al utilizar la misma semilla, ambos producirían la misma secuencia si se realizaran las mismas llamadas en el mismo orden.

**Idea importante:**

La asignación:

```java
Random second = first;
```

no crea un objeto nuevo. Copia el valor de la referencia almacenada en `first`.

---

## Ejercicio 4. Trabajando con puntos

La clase `Point`, del paquete `java.awt`, permite representar puntos mediante dos coordenadas: `x` e `y`.

Crea un objeto `Point` con coordenadas (10, 20).

A continuación:

1. Muestra sus coordenadas.
2. Modifica la coordenada `x` para que valga 30.
3. Modifica la coordenada `y` para que valga 50.
4. Vuelve a mostrar las coordenadas.

**Solución:**

```java
import java.awt.Point;

Point point = new Point(10, 20);

IO.println("Coordenadas iniciales:");
IO.println("x = " + point.x);
IO.println("y = " + point.y);

point.x = 30;
point.y = 50;

IO.println("Coordenadas finales:");
IO.println("x = " + point.x);
IO.println("y = " + point.y);
```

**Explicación:**

`Point` es una clase cuyos objetos tienen dos campos de instancia públicos:

- `x`: coordenada horizontal.
- `y`: coordenada vertical.

Podemos consultar y modificar estos campos directamente utilizando el operador punto.

Cada objeto `Point` mantiene sus propias coordenadas.

---

## Ejercicio 5. Dos puntos diferentes

Crea dos objetos `Point`:

- El primero tendrá las coordenadas (5, 10).
- El segundo tendrá las coordenadas (20, 30).

Modifica las coordenadas del primer punto para que sean (15, 25).

Muestra las coordenadas de ambos puntos y comprueba que la modificación del primero no afecta al segundo.

**Solución:**

```java
import java.awt.Point;

Point first = new Point(5, 10);
Point second = new Point(20, 30);

first.x = 15;
first.y = 25;

IO.println("Primer punto:");
IO.println("x = " + first.x);
IO.println("y = " + first.y);

IO.println("Segundo punto:");
IO.println("x = " + second.x);
IO.println("y = " + second.y);
```

**Explicación:**

Se han creado dos objetos diferentes.

Cada objeto tiene sus propios campos `x` e `y`. Por tanto, modificar los campos de uno no modifica los del otro.

---

## Ejercicio 6. Utilizando Math.PI

La clase `Math` proporciona la constante `PI`, que contiene una aproximación del número π.

Escribe un programa que:

1. Declare una variable `radius` con el radio de una circunferencia.
2. Calcule su longitud.
3. Calcule su área.
4. Muestre ambos resultados.

Recuerda que:

- Longitud: $L = 2 \cdot \pi \cdot r$
- Área: $A = \pi \cdot r^2$

**Solución:**

```java
double radius = 5;

double length = 2 * Math.PI * radius;
double area = Math.PI * radius * radius;

IO.println("Radio: " + radius);
IO.println("Longitud: " + length);
IO.println("Área: " + area);
```

**Explicación:**

`PI` es un campo estático de la clase `Math`.

Se accede directamente mediante el nombre de la clase:

```java
Math.PI
```

No necesitamos crear ningún objeto `Math`.

---

## Ejercicio 7. Consultando una fecha

Utiliza la clase `LocalDate` para obtener la fecha actual.

Muestra por separado:

1. El año.
2. El mes.
3. El día del mes.

**Solución:**

```java
import java.time.LocalDate;

LocalDate today = LocalDate.now();

IO.println("Año: " + today.getYear());
IO.println("Mes: " + today.getMonthValue());
IO.println("Día: " + today.getDayOfMonth());
```

**Explicación:**

`LocalDate.now()` es un método estático que devuelve un objeto `LocalDate` con la fecha actual.

Los métodos `getYear()`, `getMonthValue()` y `getDayOfMonth()` son métodos de instancia. Se invocan sobre el objeto al que hace referencia la variable `today`.

---

## Ejercicio 8. Creando fechas

Crea un objeto `LocalDate` que represente el 15 de mayo de 2000.

Muestra el año, el mes y el día de esa fecha.

**Solución:**

```java
import java.time.LocalDate;

LocalDate date = LocalDate.of(2000, 5, 15);

IO.println("Año: " + date.getYear());
IO.println("Mes: " + date.getMonthValue());
IO.println("Día: " + date.getDayOfMonth());
```

**Explicación:**

En este caso no utilizamos `new` para crear el objeto.

`LocalDate.of()` es un método estático que devuelve un objeto `LocalDate` correspondiente a la fecha indicada.

Es importante distinguirlo de un constructor: `of()` es un método de clase, no un constructor.

---

## Ejercicio 9. Operaciones con fechas e inmutabilidad

Obtén la fecha actual mediante `LocalDate.now()`.

A continuación:

1. Calcula qué fecha será dentro de 30 días.
2. Calcula qué fecha fue hace 30 días.
3. Muestra las tres fechas.
4. Comprueba si la fecha original ha cambiado después de realizar las operaciones.

**Solución:**

```java
import java.time.LocalDate;

LocalDate today = LocalDate.now();

LocalDate future = today.plusDays(30);
LocalDate past = today.minusDays(30);

IO.println("Fecha actual: " + today);
IO.println("Dentro de 30 días: " + future);
IO.println("Hace 30 días: " + past);

IO.println("Fecha original después de las operaciones: " + today);
```

**Explicación:**

`plusDays()` y `minusDays()` son métodos de instancia que devuelven nuevos objetos `LocalDate`.

La clase `LocalDate` es inmutable: sus objetos no modifican su estado después de ser creados.

Por tanto, las llamadas a estos métodos no modifican el objeto al que hace referencia `today`.

---

## Ejercicio 10. Simulador de dados

Desarrolla un programa que simule el lanzamiento de dos dados de seis caras.

El programa debe:

1. Crear un objeto `Random`.
2. Generar un número aleatorio entre 1 y 6 para cada dado.
3. Mostrar el resultado de cada dado.
4. Calcular y mostrar la suma de ambos resultados.
5. Indicar si se ha obtenido una pareja de valores iguales.

**Solución:**

```java
import java.util.Random;

Random random = new Random();

int firstDie = random.nextInt(6) + 1;
int secondDie = random.nextInt(6) + 1;

int sum = firstDie + secondDie;

IO.println("Primer dado: " + firstDie);
IO.println("Segundo dado: " + secondDie);
IO.println("Suma: " + sum);

if (firstDie == secondDie) {
    IO.println("¡Has obtenido una pareja!");
} else {
    IO.println("Los dados son diferentes.");
}
```

**Explicación:**

Este ejercicio combina varios conceptos:

- Creación de objetos mediante `new`.
- Variables que almacenan referencias.
- Invocación de métodos de instancia.
- Utilización de argumentos en las llamadas a métodos.
- Valores devueltos por métodos.
- Uso de variables y estructuras de control.

---

# Preguntas de comprensión

Responde a las siguientes preguntas sin ejecutar los programas.

### 1. Creación de objetos

¿Cuántos objetos se crean en el siguiente fragmento?

```java
Random first = new Random();
Random second = new Random();
Random third = first;
```

**Solución:** Se crean dos objetos. `third` contiene una copia de la referencia almacenada en `first`.

### 2. Métodos estáticos

¿Cuál de las siguientes instrucciones utiliza un método estático?

```java
random.nextInt(10);
Math.random();
today.getYear();
LocalDate.now();
```

**Solución:** `Math.random()` y `LocalDate.now()` son métodos estáticos. Los otros dos son métodos de instancia.

### 3. Campos

¿Cuál de las siguientes instrucciones accede a un campo estático?

```java
point.x;
point.y;
Math.PI;
```

**Solución:** `Math.PI` accede a un campo estático. `point.x` y `point.y` acceden a campos de instancia.

### 4. Constructores

¿Qué diferencia existe entre estas dos instrucciones?

```java
Random random = new Random();
LocalDate date = LocalDate.now();
```

**Solución:** En la primera se utiliza `new` para crear una instancia e invocar su constructor. En la segunda se invoca un método estático que devuelve un objeto `LocalDate`.

### 5. Referencias

¿Qué sucede al ejecutar el siguiente código?

```java
Point first = new Point(10, 20);
Point second = first;

second.x = 50;

IO.println(first.x);
```

**Solución:** Se muestra `50`, porque las dos variables hacen referencia al mismo objeto. La modificación realizada mediante `second` también se observa al acceder al objeto mediante `first`.