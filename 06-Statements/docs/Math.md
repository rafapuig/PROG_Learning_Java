# Utilización de la clase Math en Java

Java proporciona la clase `Math`, que contiene constantes y operaciones matemáticas que podemos utilizar directamente en nuestras expresiones.

Permite realizar operaciones como calcular potencias, raíces cuadradas, valores absolutos, redondeos y operaciones trigonométricas.

La clase `Math` pertenece al paquete `java.lang`, por lo que no es necesario importarla.

## 1. Valor absoluto: abs()

El valor absoluto de un número es su distancia al cero, sin tener en cuenta el signo.

Se obtiene mediante `Math.abs()`.

```java
int number = -15;

int result = Math.abs(number);

IO.println(result);
```

Resultado:

```text
15
```

También podemos utilizarlo con números decimales:

```java
double number = -12.75;

double result = Math.abs(number);

IO.println(result);
```

Resultado:

```text
12.75
```

Podemos utilizarlo, por ejemplo, para calcular la diferencia entre dos números sin obtener un resultado negativo:

```java
int number1 = 25;
int number2 = 40;

int difference = Math.abs(number1 - number2);

IO.println("Diferencia: " + difference);
```

## 2. Valor máximo y mínimo: max() y min()

Los métodos `Math.max()` y `Math.min()` permiten obtener, respectivamente, el mayor y el menor de dos valores.

### 2.1. Math.max()

Devuelve el mayor de los dos valores:

```java
int number1 = 15;
int number2 = 28;

int maximum = Math.max(number1, number2);

IO.println(maximum);
```

Resultado:

```text
28
```

### 2.2. Math.min()

Devuelve el menor de los dos valores:

```java
int number1 = 15;
int number2 = 28;

int minimum = Math.min(number1, number2);

IO.println(minimum);
```

Resultado:

```text
15
```

Ambos métodos también pueden utilizarse con valores `double`.

```java
double number1 = 12.5;
double number2 = 8.75;

IO.println(Math.max(number1, number2));
IO.println(Math.min(number1, number2));
```

## 3. Potencias: pow()

El método `Math.pow()` permite elevar un número a una potencia.

Su sintaxis es:

```java
Math.pow(base, exponent)
```

Por ejemplo, para calcular 2 elevado a 3:

```java
double result = Math.pow(2, 3);

IO.println(result);
```

Resultado:

```text
8.0
```

Aunque los argumentos sean enteros, el resultado es de tipo `double`.

También podemos utilizar exponentes negativos o decimales:

```java
IO.println(Math.pow(2, -2));
IO.println(Math.pow(9, 0.5));
```

Resultados:

```text
0.25
3.0
```

## 4. Raíces cuadradas: sqrt()

El método `Math.sqrt()` calcula la raíz cuadrada de un número.

```java
double number = 25;

double result = Math.sqrt(number);

IO.println(result);
```

Resultado:

```text
5.0
```

También podemos calcular raíces cuadradas de números decimales:

```java
double result = Math.sqrt(2);

IO.println(result);
```

Resultado aproximado:

```text
1.4142135623730951
```

Si intentamos calcular la raíz cuadrada de un número negativo, el resultado será `NaN` (Not a Number).

```java
double result = Math.sqrt(-9);

IO.println(result);
```

Resultado:

```text
NaN
```

## 5. Redondeos

Java proporciona varios métodos para redondear números decimales.

### 5.1. Math.round()

Redondea un número al entero más próximo.

```java
IO.println(Math.round(4.2));
IO.println(Math.round(4.7));
IO.println(Math.round(4.5));
```

Resultado:

```text
4
5
5
```

El resultado de `Math.round()` depende del tipo de argumento:

- Si recibe un `float`, devuelve un `int`.
- Si recibe un `double`, devuelve un `long`.

### 5.2. Math.floor()

Devuelve el mayor número entero menor o igual que el valor indicado, representado como `double`.

```java
IO.println(Math.floor(4.9));
IO.println(Math.floor(4.2));
IO.println(Math.floor(-4.2));
```

Resultado:

```text
4.0
4.0
-5.0
```

### 5.3. Math.ceil()

Devuelve el menor número entero mayor o igual que el valor indicado, representado como `double`.

```java
IO.println(Math.ceil(4.2));
IO.println(Math.ceil(4.9));
IO.println(Math.ceil(-4.2));
```

Resultado:

```text
5.0
5.0
-4.0
```

### 5.4. Diferencias entre los métodos

| Método | Función | Ejemplo | Resultado |
|---|---|---|---|
| `round()` | Redondea al entero más próximo | `Math.round(4.7)` | `5` |
| `floor()` | Redondea hacia menos infinito | `Math.floor(4.7)` | `4.0` |
| `ceil()` | Redondea hacia más infinito | `Math.ceil(4.2)` | `5.0` |

## 6. Constantes matemáticas

La clase `Math` proporciona algunas constantes matemáticas.

### 6.1. Math.PI

Representa el número pi (π), utilizado en cálculos relacionados con circunferencias y círculos.

```java
double pi = Math.PI;

IO.println(pi);
```

Su valor aproximado es:

```text
3.141592653589793
```

Por ejemplo, podemos calcular el área de un círculo:

```java
double radius = 5;

double area = Math.PI * Math.pow(radius, 2);

IO.println("Área: " + area);
```

La fórmula utilizada es:

$$A = \pi r^2$$

### 6.2. Math.E

Representa el número de Euler (e), otra constante matemática.

```java
double e = Math.E;

IO.println(e);
```

Su valor aproximado es:

```text
2.718281828459045
```

## 7. Funciones trigonométricas

La clase `Math` también permite realizar operaciones trigonométricas.

Los métodos principales son:

| Método | Operación |
|---|---|
| `Math.sin(x)` | Seno |
| `Math.cos(x)` | Coseno |
| `Math.tan(x)` | Tangente |
| `Math.asin(x)` | Arcoseno |
| `Math.acos(x)` | Arcocoseno |
| `Math.atan(x)` | Arcotangente |

**Importante:** los ángulos se expresan en radianes, no en grados.

Por ejemplo:

```java
double angle = Math.PI / 2;

IO.println(Math.sin(angle));
IO.println(Math.cos(angle));
```

Resultado aproximado:

```text
1.0
0.0
```

### 7.1. Convertir grados a radianes

Podemos convertir grados a radianes utilizando esta fórmula:

$$radianes = grados \times \frac{\pi}{180}$$

Java proporciona dos métodos para realizar esta conversión:

- `Math.toRadians(grados)`: convierte grados a radianes.
- `Math.toDegrees(radianes)`: convierte radianes a grados.

Ejemplo:

```java
double degrees = 90;

double radians = Math.toRadians(degrees);

IO.println(radians);
IO.println(Math.sin(radians));
```

Resultado:

```text
1.5707963267948966
1.0
```

## 8. Comparar números decimales

Los números de tipo `float` y `double` pueden presentar pequeños errores de precisión debido a su representación interna.

Por eso, cuando queremos comprobar si dos resultados decimales son prácticamente iguales, podemos utilizar una tolerancia.

Por ejemplo:

```java
double number1 = 0.1 + 0.2;
double number2 = 0.3;

double difference = Math.abs(number1 - number2);

if (difference < 0.000001) {
    IO.println("Los números son prácticamente iguales.");
} else {
    IO.println("Los números son diferentes.");
}
```

No siempre es recomendable comparar directamente dos números decimales mediante `==`.

## 9. Resumen de métodos y constantes

| Elemento | Función |
|---|---|
| `Math.abs(x)` | Valor absoluto |
| `Math.max(a, b)` | Mayor de dos valores |
| `Math.min(a, b)` | Menor de dos valores |
| `Math.pow(a, b)` | Potencia |
| `Math.sqrt(x)` | Raíz cuadrada |
| `Math.round(x)` | Redondeo al entero más próximo |
| `Math.floor(x)` | Redondeo hacia menos infinito |
| `Math.ceil(x)` | Redondeo hacia más infinito |
| `Math.sin(x)` | Seno |
| `Math.cos(x)` | Coseno |
| `Math.tan(x)` | Tangente |
| `Math.asin(x)` | Arcoseno |
| `Math.acos(x)` | Arcocoseno |
| `Math.atan(x)` | Arcotangente |
| `Math.toRadians(x)` | Conversión de grados a radianes |
| `Math.toDegrees(x)` | Conversión de radianes a grados |
| `Math.PI` | Constante pi |
| `Math.E` | Constante de Euler |

## 10. Ideas fundamentales

- `Math` proporciona operaciones matemáticas que podemos utilizar directamente.
- No necesitamos importar la clase porque pertenece a `java.lang`.
- Sus operaciones se utilizan escribiendo `Math.` seguido del nombre del método o constante.
- Muchos de sus métodos reciben y devuelven valores `double`.
- `Math.round()`, `Math.floor()` y `Math.ceil()` realizan distintos tipos de redondeo.
- Las funciones trigonométricas trabajan con radianes.
- Podemos combinar sus operaciones con variables, expresiones, condicionales y bucles.