# La clase LocalDate

Java proporciona clases que permiten trabajar con información y realizar operaciones habituales sin tener que implementarlas desde cero.

Un ejemplo es la clase `LocalDate`, que permite representar y trabajar con fechas del calendario.

Pertenece al paquete `java.time`, por lo que debemos importarla para poder utilizarla:

```java
import java.time.LocalDate;
```

## 1. Crear una fecha

Podemos obtener la fecha actual utilizando el método estático `now()`:

```java
LocalDate fechaActual = LocalDate.now();

IO.println(fechaActual);
```

También podemos crear una fecha concreta mediante el método estático `of()`, indicando el año, el mes y el día:

```java
LocalDate fecha = LocalDate.of(2026, 12, 7);

IO.println(fecha);
```

Observa que ambos métodos se invocan directamente sobre el nombre de la clase `LocalDate`, sin necesidad de crear previamente un objeto.

Son, por tanto, **métodos estáticos**.

## 2. Consultar los componentes de una fecha

Una vez que tenemos un objeto `LocalDate`, podemos consultar sus componentes mediante métodos de instancia:

```java
LocalDate fecha = LocalDate.of(2026, 12, 7);

int dia = fecha.getDayOfMonth();
int mes = fecha.getMonthValue();
int anio = fecha.getYear();

IO.println("Día: " + dia);
IO.println("Mes: " + mes);
IO.println("Año: " + anio);
```

Estos métodos se invocan sobre un objeto concreto, porque necesitamos indicar de qué fecha queremos obtener la información.

Son **métodos de instancia**.

## 3. Realizar operaciones con fechas

La clase `LocalDate` también proporciona métodos para realizar operaciones habituales.

Por ejemplo, podemos obtener una nueva fecha sumando o restando días:

```java
LocalDate fecha = LocalDate.of(2026, 12, 7);

LocalDate fechaFutura = fecha.plusDays(10);
LocalDate fechaAnterior = fecha.minusDays(5);

IO.println("Fecha original: " + fecha);
IO.println("Dentro de 10 días: " + fechaFutura);
IO.println("Hace 5 días: " + fechaAnterior);
```

Observa que estos métodos no modifican el objeto original. Devuelven un nuevo objeto `LocalDate` con el resultado de la operación.

Esto se debe a que los objetos `LocalDate` son **inmutables**: una vez creados, su fecha no puede modificarse.

## 4. Resumen

La clase `LocalDate` nos permite observar varios conceptos importantes de la programación orientada a objetos:

- Es una clase predefinida que pertenece al paquete `java.time`.
- Podemos crear objetos de esta clase utilizando sus métodos estáticos.
- Cada objeto representa una fecha concreta.
- Podemos consultar información del objeto mediante sus métodos de instancia.
- También podemos invocar métodos de instancia que realizan operaciones y devuelven nuevos objetos.
- Sus objetos son inmutables.

Así, sin necesidad de crear nuestras propias clases, podemos empezar a utilizar objetos proporcionados por las bibliotecas de Java y comprender cómo se trabaja con ellos.