# Generación de números aleatorios con Math.random()

## 1. Introducción

Java permite generar números aleatorios utilizando el método `Math.random()`.

Este método pertenece a la clase `Math`, por lo que no necesitamos importar ninguna clase para utilizarlo.

```java
double number = Math.random();

IO.println("Número aleatorio: " + number);
```

Cada vez que ejecutamos el programa, obtenemos un número diferente.

El método devuelve un número decimal de tipo `double` que cumple siempre esta condición:

$$
0.0 \leq number < 1.0
$$

Es decir:
- Puede devolver `0.0`.
- Puede devolver cualquier número decimal comprendido entre 0 y 1.
- Nunca devuelve `1.0`.

Por ejemplo, algunos resultados posibles son:

```text
0.735821
0.128493
0.999124
0.000532
```

## 2. Generar números enteros

Aunque `Math.random()` devuelve un número decimal, podemos utilizarlo para generar números enteros.

Para ello combinamos dos operaciones:

1. Multiplicar el número aleatorio por una cantidad.
2. Convertir el resultado a entero mediante un casting.

Por ejemplo, para generar un número entero entre 0 y 9:

```java
int number = (int) (Math.random() * 10);

IO.println("Número generado: " + number);
```

¿Por qué funciona?

`Math.random()` devuelve un número comprendido entre 0.0 y un valor inferior a 1.0.

Al multiplicarlo por 10, obtenemos un número comprendido entre 0.0 y un valor inferior a 10.0.

$$
0.0 \leq Math.random() \times 10 < 10.0
$$

Al convertirlo a `int`, se eliminan los decimales:

| Resultado decimal | Conversión a int |
|---:|---:|
| 0.35 | 0 |
| 1.82 | 1 |
| 4.99 | 4 |
| 7.12 | 7 |
| 9.99 | 9 |

Por tanto, el resultado siempre será un entero entre 0 y 9.

### 2.1. Generar un entero entre 1 y 10

Si queremos generar un número entre 1 y 10, basta con sumar 1 al resultado anterior:

```java
int number = (int) (Math.random() * 10) + 1;

IO.println("Número generado: " + number);
```

Ahora el resultado puede ser cualquiera de estos números:

```text
1, 2, 3, 4, 5, 6, 7, 8, 9, 10
```

## 3. Generar enteros entre dos límites

Podemos generar números enteros dentro de cualquier intervalo.

Para ello utilizamos la siguiente fórmula:

$$
number = (int)(Math.random() \times (max-min+1))+min
$$

Donde:
- `min` es el límite inferior.
- `max` es el límite superior.
- Ambos límites están incluidos en el resultado.

Por ejemplo, para generar un número entre 5 y 15:

```java
int min = 5;
int max = 15;

int number = (int) (Math.random() * (max - min + 1)) + min;

IO.println("Número generado: " + number);
```

Vamos a entender cómo funciona la fórmula:

**Paso 1.** Calculamos la cantidad de números posibles:

$$
15-5+1=11
$$

**Paso 2.** Multiplicamos el número aleatorio por 11:

$$
0.0 \leq Math.random() \times 11 < 11.0
$$

**Paso 3.** Convertimos el resultado a entero:

Se obtiene un número entre 0 y 10.

**Paso 4.** Sumamos el límite inferior:

$$
0+5=5
$$

$$
10+5=15
$$

El resultado estará comprendido entre 5 y 15, ambos incluidos.

### 3.1. Ejemplo: simular un dado

Un dado tiene seis caras numeradas del 1 al 6.

```java
int dice = (int) (Math.random() * 6) + 1;

IO.println("Resultado del dado: " + dice);
```

Podemos utilizar exactamente la misma fórmula para generar números dentro de cualquier intervalo.

## 4. Generar números decimales entre dos límites

También podemos generar números decimales dentro de un intervalo.

En este caso no necesitamos realizar ningún casting a `int`.

La fórmula es:

$$
number = Math.random() \times (max-min)+min
$$

Por ejemplo, para generar un número decimal entre 5.0 y 10.0:

```java
double min = 5.0;
double max = 10.0;

double number = Math.random() * (max - min) + min;

IO.println("Número generado: " + number);
```

El resultado siempre será:

$$
5.0 \leq number < 10.0
$$

A diferencia de la generación de enteros, el límite superior no está incluido.

Podemos utilizar esta técnica para generar, por ejemplo:
- Una temperatura entre 15 y 25 grados.
- Una velocidad entre 0 y 120 km/h.
- Un precio entre 10 y 50 euros.
- Una posición decimal dentro de un intervalo.

## 5. Generar números decimales con un número determinado de decimales

En ocasiones nos interesa obtener un número decimal con una cantidad concreta de cifras decimales.

Podemos conseguirlo multiplicando por una potencia de 10, redondeando y dividiendo nuevamente.

Por ejemplo, para obtener un número entre 0 y 100 con dos decimales:

```java
double number = Math.round(Math.random() * 10000) / 100.0;

IO.println("Número generado: " + number);
```

La operación funciona de la siguiente manera:

1. Multiplicamos por 10000 para desplazar dos posiciones decimales adicionales respecto al intervalo deseado.
2. Utilizamos `Math.round()` para redondear a un entero.
3. Dividimos entre 100.0 para recuperar dos posiciones decimales.

Hay que tener en cuenta que el resultado puede ser exactamente 100.0.

## 6. Repetir la generación de números aleatorios

Podemos utilizar los bucles para generar tantos números aleatorios como necesitemos.

Por ejemplo, para simular diez lanzamientos de un dado:

```java
int count = 0;

while (count < 10) {
    int dice = (int) (Math.random() * 6) + 1;

    IO.println("Lanzamiento " + (count + 1) + ": " + dice);

    count++;
}
```

También podemos utilizar un bucle `for`:

```java
for (int count = 1; count <= 10; count++) {
    int dice = (int) (Math.random() * 6) + 1;

    IO.println("Lanzamiento " + count + ": " + dice);
}
```

## 7. Simular decisiones aleatorias

Los números aleatorios también permiten simular situaciones en las que hay varias posibilidades.

Por ejemplo, para simular el lanzamiento de una moneda:

```java
int result = (int) (Math.random() * 2);

if (result == 0) {
    IO.println("Ha salido cara");
} else {
    IO.println("Ha salido cruz");
}
```

También podemos simular situaciones con más posibilidades.

Por ejemplo, para elegir aleatoriamente una de cuatro opciones:

```java
int option = (int) (Math.random() * 4) + 1;

IO.println("Opción seleccionada: " + option);
```

## 8. Probabilidad y frecuencia de los resultados

Si generamos muchos números aleatorios, podemos observar cómo se distribuyen los resultados.

Por ejemplo, si lanzamos una moneda 1000 veces, esperamos obtener aproximadamente:
- 500 caras.
- 500 cruces.

Sin embargo, no tenemos garantizado que aparezcan exactamente 500 resultados de cada tipo.

Los números generados por `Math.random()` son pseudoaleatorios: se obtienen mediante un algoritmo matemático que produce secuencias con apariencia de aleatoriedad.

Para los ejercicios habituales de programación y simulaciones sencillas es suficiente.

No debe utilizarse para generar contraseñas seguras, claves criptográficas o información sensible.

## 9. Resumen de fórmulas

| Objetivo | Fórmula |
|---|---|
| Decimal entre 0 y 1 | `Math.random()` |
| Entero entre 0 y 9 | `(int) (Math.random() * 10)` |
| Entero entre 1 y 10 | `(int) (Math.random() * 10) + 1` |
| Entero entre 1 y 6 | `(int) (Math.random() * 6) + 1` |
| Entero entre min y max | `(int) (Math.random() * (max - min + 1)) + min` |
| Decimal entre min y max | `Math.random() * (max - min) + min` |

## 10. Ideas fundamentales

- `Math.random()` devuelve un número decimal de tipo `double`.
- Su resultado siempre es mayor o igual que 0.0 y menor que 1.0.
- Multiplicando por una cantidad podemos ampliar el intervalo de resultados.
- Mediante un casting a `int` podemos obtener números enteros.
- Sumando un desplazamiento podemos cambiar el límite inferior.
- Para generar enteros entre dos límites incluidos debemos utilizar `max - min + 1`.
- Podemos combinar `Math.random()` con condicionales y bucles para realizar simulaciones.